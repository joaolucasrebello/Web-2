package com.furb.web_2.Entidades;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Data // -> GETTERS E SETTERS
@AllArgsConstructor // -> Construtor com argumentos
@NoArgsConstructor // -> Construtor sem argumentos

@Entity
@Table(name = "comandas")
@Schema(description = "Representa uma comanda de um cliente")
public class Comanda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID da comanda", example = "1")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    @NotNull(message = "Comanda inválida, sem clientes")
    @Schema(description = "Cliente associado à comanda")
    private Cliente cliente;

    @OneToMany(mappedBy = "comanda", cascade = CascadeType.ALL)
    @Schema(description = "Produtos da comanda")
    private List<Produto> produtos;
}