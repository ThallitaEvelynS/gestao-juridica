package br.com.escritorio.gestao_juridica.config;

import br.com.escritorio.gestao_juridica.model.Usuario;
import br.com.escritorio.gestao_juridica.repository.UsuarioRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado com o e-mail: " + email));

        SimpleGrantedAuthority autoridade = new SimpleGrantedAuthority("ROLE_" + usuario.getPerfil().name());

        return new User(
                usuario.getEmail(),
                usuario.getSenha(),
                List.of(autoridade)
        );
    }
}
