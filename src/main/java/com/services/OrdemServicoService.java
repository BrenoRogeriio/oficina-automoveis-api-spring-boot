package com.services;

import com.domains.Mecanico;
import com.domains.OrdemServico;
import com.domains.Servico;
import com.domains.Veiculo;

import com.domains.dtos.OrdemServicoDTO;
import com.repositories.OrdemServicoRepository;
import com.exceptions.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrdemServicoService {

    @Autowired
    private OrdemServicoRepository repository;

    @Autowired
    private VeiculoService veiculoService;

    @Autowired
    private MecanicoService mecanicoService;

    @Autowired
    private ServicoService servicoService;

    public OrdemServico buscarPorId(Long id) {
        Optional<OrdemServico> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException(
                "Ordem de Serviço não encontrada! Id: " + id));
    }

    public List<OrdemServico> listarTodos() {
        return repository.findAll();
    }

    public OrdemServico insert(OrdemServico obj) {
        obj.setId(null);
        obj = calcularValorTotal(obj);
        return repository.save(obj);
    }

    public OrdemServico update(Long id, OrdemServico obj) {
        OrdemServico entity = buscarPorId(id);
        entity.setDataEntrada(obj.getDataEntrada());
        entity.setDataSaida(obj.getDataSaida());
        entity.setStatus(obj.getStatus());
        entity.setVeiculo(obj.getVeiculo());
        entity.setMecanico(obj.getMecanico());
        entity.setServicos(obj.getServicos());

        entity = calcularValorTotal(entity);
        return repository.save(entity);
    }

    public void delete(Long id) {
        buscarPorId(id);
        repository.deleteById(id);
    }


    public OrdemServico fromDTO(OrdemServicoDTO objDto) {
        Veiculo vei = veiculoService.buscarPorId(objDto.getVeiculoId());
        Mecanico mec = mecanicoService.buscarPorId(objDto.getMecanicoId());

        OrdemServico obj = new OrdemServico();
        obj.setId(objDto.getId());
        obj.setDataEntrada(objDto.getDataEntrada());
        obj.setDataSaida(objDto.getDataSaida());
        obj.setStatus(objDto.getStatus());
        obj.setVeiculo(vei);
        obj.setMecanico(mec);


        if (objDto.getServicosIds() != null) {
            for (Long servId : objDto.getServicosIds()) {
                Servico s = servicoService.buscarPorId(servId);
                obj.getServicos().add(s);
            }
        }
        return obj;
    }


    private OrdemServico calcularValorTotal(OrdemServico obj) {
        double total = 0.0;
        if (obj.getServicos() != null) {
            for (Servico s : obj.getServicos()) {
                total += s.getValor();
            }
        }
        obj.setValorTotal(total);
        return obj;
    }
}