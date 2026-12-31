package br.com.escritorio.gestao_juridica.config;

import br.com.escritorio.gestao_juridica.model.Usuario;
import br.com.escritorio.gestao_juridica.model.enums.PerfilUsuario;
import br.com.escritorio.gestao_juridica.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class CargaInicialConfig {

    @Bean
    public CommandLineRunner carregarUsuariosIniciais(UsuarioRepository usuarioRepository,
                                                      PasswordEncoder passwordEncoder) {
        return args -> {
            if (usuarioRepository.findByEmail("usuariocomum@gmail.com").isEmpty()) {
                Usuario comum = new Usuario(
                        "Dra. Camila (Operador)",
                        "usuariocomum@gmail.com",
                        passwordEncoder.encode("1"),
                        PerfilUsuario.COMUM
                );
                usuarioRepository.save(comum);
            }

            if (usuarioRepository.findByEmail("master@gmail.com").isEmpty()) {
                Usuario master = new Usuario(
                        "Admin Master (Dev)",
                        "master@gmail.com",
                        passwordEncoder.encode("1"),
                        PerfilUsuario.MASTER
                );
                usuarioRepository.save(master);
            }
        };
    }
}
