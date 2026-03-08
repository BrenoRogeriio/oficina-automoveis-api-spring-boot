package com.domains.dtos;

import com.domains.Servico;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class ServicoDTO {

    private Long id;

    @NotBlank(message = "A descrição do serviço é obrigatória!")
    private String descricao;

    @NotNull(message = "O valor do serviço é obrigatório!")
    @Positive(message = "O valor deve ser maior que zero!")
    private Double valor;

    public ServicoDTO() {}

    public ServicoDTO(Servico obj) {
        this.id = obj.getId();
        this.descricao = obj.getDescricao();
        this.valor = obj.getValor();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public Double getValor() { return valor; }
    public void setValor(Double valor) { this.valor = valor; }
}