package com.furb.web_2.Entidades;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data // -> GETTERS E SETTERS
@AllArgsConstructor // -> Construtor com argumentos
@NoArgsConstructor // -> Construtor sem argumentos

@Entity
@Table(name = "produtos")
@Schema(description = "Representa um produto")
public class Produto {

    @Id
    @Schema(description = "ID do produto", example = "10")
    private Long id;

    @NotBlank
    @Size(min = 3, max = 100, message = "Nome do produto deve ter entre 3 e 100 caracteres")
    @Schema(description = "Nome do produto", example = "Processador 8086")
    private String nome;

    @Positive
    @Schema(description = "Preço do produto", example = "25.50")
    private BigDecimal preco;

    @ManyToOne
    @JoinColumn(name = "comanda_id")
    @Schema(description = "Comanda dos produtos")
    private Comanda comanda;
}
