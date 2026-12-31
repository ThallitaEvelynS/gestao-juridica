package br.com.escritorio.gestao_juridica.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public String tratarRecursoNaoEncontrado(RecursoNaoEncontradoException ex, RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("mensagemErro", ex.getMessage());
        return "redirect:/processos";
    }

    @ExceptionHandler(RegraNegocioException.class)
    public String tratarRegraNegocio(RegraNegocioException ex, RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("mensagemErro", ex.getMessage());
        return "redirect:/processos";
    }

    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public String tratarArquivoMuitoGrande(MaxUploadSizeExceededException ex, RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("mensagemErro", "O arquivo ultrapassa o limite máximo permitido de 10 MB.");
        return "redirect:/processos";
    }
}
