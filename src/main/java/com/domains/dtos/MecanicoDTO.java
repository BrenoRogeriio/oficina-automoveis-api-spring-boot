package com.domains.dtos;


import com.domains.Mecanico;
import jakarta.validation.constraints.NotBlank;

public class MecanicoDTO {

    private Long id;

    @NotBlank(message = "O nome do mecânico é obrigatório!")
    private String nome;

    @NotBlank(message = "A especialidade é obrigatória!")
    private String especialidade;

    public MecanicoDTO() {}

    public MecanicoDTO(Mecanico obj) {
        this.id = obj.getId();
        this.nome = obj.getNome();
        this.especialidade = obj.getEspecialidade();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
}