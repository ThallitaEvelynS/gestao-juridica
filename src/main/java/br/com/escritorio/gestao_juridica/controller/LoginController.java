package br.com.escritorio.gestao_juridica.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/")
    public String redirecionarRaiz() {
        return "redirect:/processos";
    }

    @GetMapping("/login")
    public String exibirLogin() {
        return "login";
    }
}