package com.furb.web_2.Service;

import com.furb.web_2.Dto.Request.LoginRequest;
import com.furb.web_2.Dto.Request.UsuarioRequest;
import com.furb.web_2.Dto.Response.LoginResponse;
import com.furb.web_2.Dto.Response.UsuarioResponse;
import com.furb.web_2.Entidades.Usuario;
import com.furb.web_2.Repository.UsuarioDAO;
import com.furb.web_2.Security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioDAO usuarioDAO;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private  PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioDAO usuarioDAO, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.usuarioDAO = usuarioDAO;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public UsuarioResponse criarUsuario(UsuarioRequest request) {
        Usuario usuario = new Usuario();
        usuario.setSenha(passwordEncoder.encode(request.senha()));
        usuario.setNome(request.nome());
        usuario.setEmail(request.email());
        usuario.setLogin(request.login());

        Usuario salvo = usuarioDAO.save(usuario);
        return new UsuarioResponse(salvo.getLogin(), salvo.getSenha());
    }

    public UsuarioResponse buscarUsuario(Long id) {
        Usuario u = usuarioDAO.findById(id).orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        return new UsuarioResponse(u.getLogin(), u.getSenha());
    }

    public LoginResponse login( String login, String senha){
        Usuario usuario = usuarioDAO.findByLogin(login)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (!passwordEncoder.matches(senha, usuario.getSenha())) {
            throw new RuntimeException("Senha inválida");
        }

        String token = jwtUtil.gerarToken(login);

        Long expiresIn = jwtUtil.getEXPIRATION() / 1000;

        return new LoginResponse(token, "Bearer", expiresIn);

    }


}
