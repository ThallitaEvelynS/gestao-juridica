package br.com.escritorio.gestao_juridica.controller;

import br.com.escritorio.gestao_juridica.model.Processo;
import br.com.escritorio.gestao_juridica.model.enums.StatusProcesso;
import br.com.escritorio.gestao_juridica.model.enums.TipoDocumento;
import br.com.escritorio.gestao_juridica.service.DocumentoService;
import br.com.escritorio.gestao_juridica.service.ProcessoService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/processos")
public class ProcessoController {

    private final ProcessoService processoService;
    private final DocumentoService documentoService;

    public ProcessoController(ProcessoService processoService, DocumentoService documentoService) {
        this.processoService = processoService;
        this.documentoService = documentoService;
    }

    @GetMapping
    public String listar(@RequestParam(required = false) StatusProcesso status, Authentication auth, Model model) {
        model.addAttribute("processos", processoService.listarTodos(status));
        model.addAttribute("todosStatus", StatusProcesso.values());
        model.addAttribute("statusSelecionado", status);
        model.addAttribute("usuarioEmail", auth.getName());
        model.addAttribute("isMaster", verificarSeEhMaster(auth));
        return "processos/lista";
    }

    @GetMapping("/novo")
    public String exibirFormularioNovo(Authentication auth, Model model) {
        model.addAttribute("processo", new Processo());
        model.addAttribute("usuarioEmail", auth.getName());
        model.addAttribute("isMaster", verificarSeEhMaster(auth));
        return "processos/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("processo") Processo processo, BindingResult result, Authentication auth, Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("usuarioEmail", auth.getName());
            model.addAttribute("isMaster", verificarSeEhMaster(auth));
            return "processos/formulario";
        }

        Processo salvo = processoService.salvarNovo(processo, auth.getName());
        redirectAttributes.addFlashAttribute("mensagemSucesso",
                "Processo cadastrado! Protocolo gerado: " + salvo.getNumeroProtocolo());
        return "redirect:/processos/" + salvo.getId();
    }

    @GetMapping("/{id}")
    public String detalhar(@PathVariable Long id, Authentication auth, Model model) {
        Processo processo = processoService.buscarPorId(id);
        model.addAttribute("processo", processo);
        model.addAttribute("documentos", documentoService.listarPorProcesso(id));
        model.addAttribute("tiposDocumento", TipoDocumento.values());
        model.addAttribute("todosStatus", StatusProcesso.values());
        model.addAttribute("usuarioEmail", auth.getName());
        model.addAttribute("isMaster", verificarSeEhMaster(auth));
        return "processos/detalhes";
    }

    @PostMapping("/{id}/status")
    public String atualizarStatus(@PathVariable Long id, @RequestParam StatusProcesso novoStatus, Authentication auth, RedirectAttributes redirectAttributes) {
        processoService.alterarStatus(id, novoStatus, verificarSeEhMaster(auth));
        redirectAttributes.addFlashAttribute("mensagemSucesso",
                "Status atualizado para: " + novoStatus.getDescricao());
        return "redirect:/processos/" + id;
    }

    private boolean verificarSeEhMaster(Authentication auth) {
        return auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_MASTER"));
    }
}