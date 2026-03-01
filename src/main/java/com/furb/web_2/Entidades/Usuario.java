package com.furb.web_2.Entidades;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;
import java.util.List;


@Data // -> GETTERS E SETTERS
@AllArgsConstructor // -> Construtor com argumentos
@NoArgsConstructor  // -> Construtor sem argumentos


@Entity
@Table(name = "usuarios")
@Schema(description = "Representa um usuário do sistema")
public class Usuario  implements UserDetails{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID do usuário", example = "1")
    private Long id;


    @NotBlank(message = "Login não pode ser em branco")
    @Size(min = 3, max = 50)
    @Schema(description = "Login do usuário", example = "joaologin")
    private String login;

    @NotBlank(message = "Senha não pode ser em branco")
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*[!@#$%¨&*().,;~^{}´`+_=-]).{8,}$",
            message = "A senha deve ter no mínimo 8 caracteres, com ao menos 1 maiúscula e 1 caractere especial"
    )
    @Size(min = 6)
    @Schema(description = "Senha criptografada do usuario", example = "cienciaFurb")
    private String senha;

    @Email(message = "O formato do e-mail é inválido")
    @NotBlank(message = "O e-mail não pode estar em branco")
    @Schema(description = "Email do usuário", example = "joao@email.com")
    private String email;

    @NotBlank(message = "Nome não pode ser em branco")
    @Schema(description = "Nome completo do usuário", example = "João da Silva")
    private String nome;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.emptyList();
    }

    @Override
    public @Nullable String getPassword() {
        return senha;
    }

    @Override
    public String getUsername() {
        return login;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
