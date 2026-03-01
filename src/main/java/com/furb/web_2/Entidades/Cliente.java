package com.furb.web_2.Entidades;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data // -> GETTERS E SETTERS
@AllArgsConstructor // -> Construtor com argumentos
@NoArgsConstructor // -> Construtor sem argumentos

@Entity
@Table(name = "clientes")
@Schema(description = "Representa um cliente do sistema")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID do cliente", example = "10")
    private Long id;

    @NotBlank(message = "Cliente não pode ter nome vazio")
    @Schema(description = "Nome do cliente", example = "Geremias")
    private String nome;


    @NotBlank(message = "telefone não pode ser vazio")
    @Schema(description = "Telefone do cliente", example = "478888888")
    @Pattern(regexp = "\\d{9}", message = "O telefone deve conter apenas números e ter 9 dígitos")
    private String telefone;
}
