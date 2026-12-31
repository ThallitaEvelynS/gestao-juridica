package br.com.escritorio.gestao_juridica.controller;

import br.com.escritorio.gestao_juridica.model.DocumentoAnexo;
import br.com.escritorio.gestao_juridica.model.enums.TipoDocumento;
import br.com.escritorio.gestao_juridica.service.DocumentoService;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/documentos")
public class DocumentoController {

    private final DocumentoService documentoService;

    public DocumentoController(DocumentoService documentoService) {
        this.documentoService = documentoService;
    }

    @PostMapping("/anexar/{processoId}")
    public String anexar(@PathVariable Long processoId, @RequestParam("arquivo") MultipartFile arquivo, @RequestParam("tipoDocumento") TipoDocumento tipoDocumento, Authentication auth, RedirectAttributes redirectAttributes) {
        documentoService.anexarDocumento(processoId, arquivo, tipoDocumento, auth.getName());
        redirectAttributes.addFlashAttribute("mensagemSucesso", "Documento anexado com sucesso!");
        return "redirect:/processos/" + processoId;
    }

    @GetMapping("/baixar/{documentoId}")
    public ResponseEntity<Resource> baixar(@PathVariable Long documentoId) {
        DocumentoAnexo doc = documentoService.buscarPorId(documentoId);
        Resource resource = documentoService.carregarArquivoComoResource(doc);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + doc.getNomeOriginal() + "\"")
                .body(resource);
    }

    @PostMapping("/excluir/{documentoId}")
    public String excluir(@PathVariable Long documentoId, Authentication auth, RedirectAttributes redirectAttributes) {
        boolean isMaster = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_MASTER"));

        Long processoId = documentoService.excluirDocumento(documentoId, isMaster);
        redirectAttributes.addFlashAttribute("mensagemSucesso", "Documento removido com sucesso.");
        return "redirect:/processos/" + processoId;
    }
}