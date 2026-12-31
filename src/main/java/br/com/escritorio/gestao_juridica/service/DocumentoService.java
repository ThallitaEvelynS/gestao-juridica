package br.com.escritorio.gestao_juridica.service;

import br.com.escritorio.gestao_juridica.exception.RecursoNaoEncontradoException;
import br.com.escritorio.gestao_juridica.exception.RegraNegocioException;
import br.com.escritorio.gestao_juridica.model.DocumentoAnexo;
import br.com.escritorio.gestao_juridica.model.Processo;
import br.com.escritorio.gestao_juridica.model.enums.TipoDocumento;
import br.com.escritorio.gestao_juridica.repository.DocumentoAnexoRepository;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class DocumentoService {

    private final Path diretorioUploads = Paths.get("uploads");
    private final DocumentoAnexoRepository documentoRepository;
    private final ProcessoService processoService;

    public DocumentoService(DocumentoAnexoRepository documentoRepository, ProcessoService processoService) {
        this.documentoRepository = documentoRepository;
        this.processoService = processoService;
        try {
            Files.createDirectories(diretorioUploads);
        } catch (IOException e) {
            throw new RuntimeException("Não foi possível criar a pasta de uploads.", e);
        }
    }

    public List<DocumentoAnexo> listarPorProcesso(Long processoId) {
        return documentoRepository.findByProcessoIdOrderByDataEnvioDesc(processoId);
    }

    public DocumentoAnexo buscarPorId(Long id) {
        return documentoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Documento não encontrado."));
    }

    @Transactional
    public void anexarDocumento(Long processoId, MultipartFile arquivo, TipoDocumento tipoDocumento, String emailUsuario) {
        if (arquivo == null || arquivo.isEmpty()) {
            throw new RegraNegocioException("Selecione um arquivo válido antes de enviar.");
        }

        Processo processo = processoService.buscarPorId(processoId);

        try {
            String nomeOriginal = arquivo.getOriginalFilename() != null ? arquivo.getOriginalFilename() : "documento";
            String nomeSalvo = UUID.randomUUID() + "_" + nomeOriginal.replaceAll("[^a-zA-Z0-9._-]", "_");
            Path destino = diretorioUploads.resolve(nomeSalvo);

            Files.copy(arquivo.getInputStream(), destino, StandardCopyOption.REPLACE_EXISTING);

            DocumentoAnexo doc = new DocumentoAnexo();
            doc.setNomeOriginal(nomeOriginal);
            doc.setNomeArquivoSalvo(nomeSalvo);
            doc.setTipoDocumento(tipoDocumento);
            doc.setDataEnvio(LocalDateTime.now());
            doc.setEnviadoPor(emailUsuario);
            doc.setProcesso(processo);

            documentoRepository.save(doc);
        } catch (IOException e) {
            throw new RegraNegocioException("Erro ao salvar o arquivo no servidor: " + e.getMessage());
        }
    }

    public Resource carregarArquivoComoResource(DocumentoAnexo documento) {
        try {
            Path caminhoArquivo = diretorioUploads.resolve(documento.getNomeArquivoSalvo()).normalize();
            Resource resource = new UrlResource(caminhoArquivo.toUri());
            if (resource.exists() && resource.isReadable()) {
                return resource;
            }
            throw new RecursoNaoEncontradoException("O arquivo físico não foi encontrado na pasta de uploads.");
        } catch (MalformedURLException e) {
            throw new RecursoNaoEncontradoException("Caminho de arquivo inválido.");
        }
    }

    @Transactional
    public Long excluirDocumento(Long documentoId, boolean isMaster) {
        if (!isMaster) {
            throw new RegraNegocioException("Apenas usuários com perfil MASTER podem excluir documentos anexados.");
        }
        DocumentoAnexo doc = buscarPorId(documentoId);
        Long processoId = doc.getProcesso().getId();

        try {
            Path caminhoArquivo = diretorioUploads.resolve(doc.getNomeArquivoSalvo()).normalize();
            Files.deleteIfExists(caminhoArquivo);
        } catch (IOException ignored) {
        }

        documentoRepository.delete(doc);
        return processoId;
    }
}