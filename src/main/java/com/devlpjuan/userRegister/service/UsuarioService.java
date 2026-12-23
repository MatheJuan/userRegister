package com.devlpjuan.userRegister.service;

import com.devlpjuan.userRegister.entity.Usuario;
import com.devlpjuan.userRegister.exception.ConflictException;
import com.devlpjuan.userRegister.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public Usuario SalvarUsuario(Usuario usuario) {
        try {
            EmailExiste(usuario.getEmail());

            return usuarioRepository.save(usuario);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
        public void EmailExiste(String email){
        try {
            boolean existe = usuarioRepository.existsByEmail(email);
            if (!existe) {
                throw new ConflictException("Email com o email ja existe" + email);

            }
        }catch (ConflictException e) {
            throw new ConflictException("Email com o email ja existe" + e.getCause());
        }
}
}