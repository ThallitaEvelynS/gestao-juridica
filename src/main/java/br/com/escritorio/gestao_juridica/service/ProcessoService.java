package br.com.escritorio.gestao_juridica.service;

import br.com.escritorio.gestao_juridica.exception.RecursoNaoEncontradoException;
import br.com.escritorio.gestao_juridica.exception.RegraNegocioException;
import br.com.escritorio.gestao_juridica.model.Processo;
import br.com.escritorio.gestao_juridica.model.enums.StatusProcesso;
import br.com.escritorio.gestao_juridica.repository.ProcessoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.Year;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class ProcessoService {

    private final ProcessoRepository processoRepository;

    public ProcessoService(ProcessoRepository processoRepository) {
        this.processoRepository = processoRepository;
    }

    public List<Processo> listarTodos(StatusProcesso statusFiltro) {
        if (statusFiltro != null) {
            return processoRepository.findByStatusOrderByDataCapturaDesc(statusFiltro);
        }
        return processoRepository.findAllByOrderByDataCapturaDesc();
    }

    public Processo buscarPorId(Long id) {
        return processoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Processo não encontrado com ID: " + id));
    }

    @Transactional
    public Processo salvarNovo(Processo processo, String emailUsuarioLogado) {
        processo.setNumeroProtocolo(gerarProtocoloUnico());
        processo.setDataCaptura(LocalDateTime.now());
        processo.setCriadoPor(emailUsuarioLogado);
        processo.setStatus(StatusProcesso.TRIAGEM);
        return processoRepository.save(processo);
    }

    @Transactional
    public void alterarStatus(Long id, StatusProcesso novoStatus, boolean isMaster) {
        Processo processo = buscarPorId(id);

        if (novoStatus == StatusProcesso.CONCLUIDO && !isMaster) {
            throw new RegraNegocioException("Apenas usuários com perfil MASTER podem concluir um processo.");
        }

        processo.setStatus(novoStatus);
        processoRepository.save(processo);
    }

    @Transactional
    public void excluirProcesso(Long id, boolean isMaster) {
        if (!isMaster) {
            throw new RegraNegocioException("Apenas usuários com perfil MASTER podem excluir processos.");
        }
        Processo processo = buscarPorId(id);
        processoRepository.delete(processo);
    }

    @Transactional
    public void popularDadosTeste(String emailMaster) {
        Processo p1 = new Processo();
        p1.setNumeroProtocolo(gerarProtocoloUnico());
        p1.setNomeCliente("Carlos Eduardo Mendes");
        p1.setCpfCliente("123.456.789-00");
        p1.setTituloAcao("Ação de Cobrança Indevida");
        p1.setDescricao("Cliente contesta cobrança duplicada em fatura bancária.");
        p1.setCep("64000-010");
        p1.setLogradouro("Av. Frei Serafim, 1500");
        p1.setBairro("Centro");
        p1.setCidade("Teresina");
        p1.setUf("PI");
        p1.setComarca("1ª Vara Cível de Teresina");
        p1.setStatus(StatusProcesso.TRIAGEM);
        p1.setDataCaptura(LocalDateTime.now());
        p1.setCriadoPor(emailMaster);

        Processo p2 = new Processo();
        p2.setNumeroProtocolo(gerarProtocoloUnico());
        p2.setNomeCliente("Fernanda Lima Oliveira");
        p2.setCpfCliente("987.654.321-11");
        p2.setTituloAcao("Revisional de Contrato");
        p2.setDescricao("Aguardando envio de comprovante de residência atualizado pelo cliente.");
        p2.setCep("01310-100");
        p2.setLogradouro("Av. Paulista, 1000");
        p2.setBairro("Bela Vista");
        p2.setCidade("São Paulo");
        p2.setUf("SP");
        p2.setComarca("3ª Vara Cível Central");
        p2.setStatus(StatusProcesso.AGUARDANDO_DOCUMENTO);
        p2.setDataCaptura(LocalDateTime.now().minusHours(3));
        p2.setCriadoPor(emailMaster);

        processoRepository.saveAll(List.of(p1, p2));
    }

    @Transactional
    public void limparTodosProcessos() {
        processoRepository.deleteAll();
    }

    private String gerarProtocoloUnico() {
        String protocolo;
        do {
            int numeroAleatorio = ThreadLocalRandom.current().nextInt(1000, 9999);
            protocolo = "PROT-" + Year.now().getValue() + "-" + numeroAleatorio;
        } while (processoRepository.existsByNumeroProtocolo(protocolo));
        return protocolo;
    }
}