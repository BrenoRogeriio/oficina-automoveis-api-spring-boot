package com.services;

import com.domains.Cliente;
import com.domains.Veiculo;

import com.domains.dtos.VeiculoDTO;
import com.repositories.VeiculoRepository;
import com.exceptions.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VeiculoService {

    @Autowired
    private VeiculoRepository repository;

    @Autowired
    private ClienteService clienteService;

    public Veiculo buscarPorId(Long id) {
        Optional<Veiculo> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException(
                "Veículo não encontrado! Id: " + id));
    }

    public List<Veiculo> listarTodos() {
        return repository.findAll();
    }

    public Veiculo insert(Veiculo obj) {
        obj.setId(null);
        return repository.save(obj);
    }

    public Veiculo update(Long id, Veiculo obj) {
        Veiculo entity = buscarPorId(id);
        entity.setPlaca(obj.getPlaca());
        entity.setModelo(obj.getModelo());
        entity.setAno(obj.getAno());
        return repository.save(entity);
    }

    public void delete(Long id) {
        buscarPorId(id);
        repository.deleteById(id);
    }

    public Veiculo fromDTO(VeiculoDTO objDto) {
        Cliente cli = clienteService.buscarPorId(objDto.getClienteId());
        return new Veiculo(objDto.getId(), objDto.getPlaca(), objDto.getModelo(), objDto.getAno(), cli);
    }
}