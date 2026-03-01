package com.furb.web_2.Controller;

import com.furb.web_2.Dto.Request.LoginRequest;
import com.furb.web_2.Dto.Request.UsuarioRequest;
import com.furb.web_2.Dto.Response.LoginResponse;
import com.furb.web_2.Dto.Response.UsuarioResponse;
import com.furb.web_2.Security.TokenLogOut;
import com.furb.web_2.Service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Usuários", description = "Endpoints para gerenciamento e autenticação de usuários")
@RestController
@RequestMapping("/Furb/Web/v1/users")
public class UsuarioController {

    @Autowired
    private UsuarioService service;

    @Autowired
    private TokenLogOut tokenLogOut;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }


    @Operation(summary = "Criar usuário")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuário criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Erro de validação nos dados enviados")
    })
    @PostMapping("/create")
    public ResponseEntity<UsuarioResponse> criar(@Valid @RequestBody UsuarioRequest request) {
        return ResponseEntity.ok(service.criarUsuario(request));
    }

    @Operation(summary = "Login do usuário")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Login realizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Credenciais inválidas")
    })
    @PostMapping("/auth/login")
    public ResponseEntity<LoginResponse> logar
            (@Valid @RequestBody LoginRequest loginRequest) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.login(loginRequest.login(), loginRequest.senha()));
    }

    @Operation(summary = "Logout do usuário")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Logout realizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Token inválido")
    })
    @PostMapping("/auth/logout")
    public void logout(@RequestHeader("Authorization") String authHeader) {
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            tokenLogOut.add(token);
        }
    }

    @Operation(summary = "Buscar usuário por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuário encontrado"),
            @ApiResponse(responseCode = "400", description = "ID inválido")
    })
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponse> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarUsuario(id));
    }
}
