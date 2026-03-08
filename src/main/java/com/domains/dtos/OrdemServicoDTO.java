package com.domains.dtos;

import com.domains.OrdemServico;
import com.domains.enums.StatusOS;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class OrdemServicoDTO {

    private Long id;
    private LocalDate dataEntrada;
    private LocalDate dataSaida;
    private Double valorTotal;
    private StatusOS status;

    private Long veiculoId;
    private Long mecanicoId;
    private List<Long> servicosIds;

    private String mecanico; // Apenas o nome
    private VeiculoResumo veiculo;
    private List<ServicoResumo> servicos;

    public OrdemServicoDTO() {
    }

    public OrdemServicoDTO(OrdemServico obj) {
        this.id = obj.getId();
        this.dataEntrada = obj.getDataEntrada();
        this.dataSaida = obj.getDataSaida();
        this.valorTotal = obj.getValorTotal();
        this.status = obj.getStatus();

        this.mecanico = obj.getMecanico().getNome();

        this.veiculo = new VeiculoResumo(
                obj.getVeiculo().getModelo(),
                obj.getVeiculo().getPlaca(),
                obj.getVeiculo().getCliente().getNome()
        );


        this.servicos = obj.getServicos().stream()
                .map(s -> new ServicoResumo(s.getDescricao(), s.getValor()))
                .collect(Collectors.toList());


        this.veiculoId = obj.getVeiculo().getId();
        this.mecanicoId = obj.getMecanico().getId();
        this.servicosIds = obj.getServicos().stream()
                .map(s -> s.getId()).collect(Collectors.toList());
    }


    public static class VeiculoResumo {
        public String modelo;
        public String placa;
        public String dono;

        public VeiculoResumo(String modelo, String placa, String dono) {
            this.modelo = modelo;
            this.placa = placa;
            this.dono = dono;
        }
    }

    public static class ServicoResumo {
        public String descricao;
        public Double valor;

        public ServicoResumo(String descricao, Double valor) {
            this.descricao = descricao;
            this.valor = valor;
        }
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDataEntrada() {
        return dataEntrada;
    }

    public void setDataEntrada(LocalDate dataEntrada) {
        this.dataEntrada = dataEntrada;
    }

    public LocalDate getDataSaida() {
        return dataSaida;
    }

    public void setDataSaida(LocalDate dataSaida) {
        this.dataSaida = dataSaida;
    }

    public Double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public StatusOS getStatus() {
        return status;
    }

    public void setStatus(StatusOS status) {
        this.status = status;
    }

    public Long getVeiculoId() {
        return veiculoId;
    }

    public void setVeiculoId(Long veiculoId) {
        this.veiculoId = veiculoId;
    }

    public Long getMecanicoId() {
        return mecanicoId;
    }

    public void setMecanicoId(Long mecanicoId) {
        this.mecanicoId = mecanicoId;
    }

    public List<Long> getServicosIds() {
        return servicosIds;
    }

    public void setServicosIds(List<Long> servicosIds) {
        this.servicosIds = servicosIds;
    }

    public String getMecanico() {
        return mecanico;
    }

    public void setMecanico(String mecanico) {
        this.mecanico = mecanico;
    }

    public VeiculoResumo getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(VeiculoResumo veiculo) {
        this.veiculo = veiculo;
    }

    public List<ServicoResumo> getServicos() {
        return servicos;
    }

    public void setServicos(List<ServicoResumo> servicos) {
        this.servicos = servicos;
    }
}