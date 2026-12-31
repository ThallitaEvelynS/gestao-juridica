package br.com.escritorio.gestao_juridica.controller;

import br.com.escritorio.gestao_juridica.service.ProcessoService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/master")
public class MasterController {

    private final ProcessoService processoService;

    public MasterController(ProcessoService processoService) {
        this.processoService = processoService;
    }

    @PostMapping("/popular-teste")
    public String popularDadosTeste(Authentication auth, RedirectAttributes redirectAttributes) {
        processoService.popularDadosTeste(auth.getName());
        redirectAttributes.addFlashAttribute("mensagemSucesso",
                "[MODO MASTER] 2 processos fictícios de teste foram gerados!");
        return "redirect:/processos";
    }

    @PostMapping("/limpar-tudo")
    public String limparTudo(RedirectAttributes redirectAttributes) {
        processoService.limparTodosProcessos();
        redirectAttributes.addFlashAttribute("mensagemSucesso",
                "[MODO MASTER] Todos os processos de teste foram removidos.");
        return "redirect:/processos";
    }

    @PostMapping("/processos/{id}/excluir")
    public String excluirProcesso(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        processoService.excluirProcesso(id, true);
        redirectAttributes.addFlashAttribute("mensagemSucesso",
                "[MODO MASTER] Processo excluído permanentemente.");
        return "redirect:/processos";
    }
}