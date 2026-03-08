package com.domains.dtos;

import com.domains.Veiculo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class VeiculoDTO {

    private Long id;

    @NotBlank(message = "A placa é obrigatória!")
    private String placa;

    @NotBlank(message = "O modelo é obrigatório!")
    private String modelo;

    @NotNull(message = "O ano é obrigatório!")
    private Integer ano;

    // Campo de ENTRADA (POST/PUT): Você manda apenas o número
    private Long clienteId;

    // Campo de SAÍDA (GET): O Spring devolve o objeto com o nome do dono
    private ClienteDTO cliente;

    public VeiculoDTO() {
    }

    // Construtor que faz a mágica da conversão
    public VeiculoDTO(Veiculo obj) {
        this.id = obj.getId();
        this.placa = obj.getPlaca();
        this.modelo = obj.getModelo();
        this.ano = obj.getAno();

        if (obj.getCliente() != null) {
            this.clienteId = obj.getCliente().getId();
            this.cliente = new ClienteDTO(obj.getCliente());
        }
    }

    // GETTERS E SETTERS
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public Integer getAno() { return ano; }
    public void setAno(Integer ano) { this.ano = ano; }

    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }

    public ClienteDTO getCliente() { return cliente; }
    public void setCliente(ClienteDTO cliente) { this.cliente = cliente; }
}