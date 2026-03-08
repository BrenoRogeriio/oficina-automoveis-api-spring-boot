package com.services;

import com.domains.Servico;

import com.domains.dtos.ServicoDTO;
import com.repositories.ServicoRepository;
import com.exceptions.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServicoService {

    @Autowired
    private ServicoRepository repository;

    public Servico buscarPorId(Long id) {
        Optional<Servico> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException(
                "Serviço não encontrado! Id: " + id));
    }

    public List<Servico> listarTodos() {
        return repository.findAll();
    }

    public Servico insert(Servico obj) {
        obj.setId(null);
        return repository.save(obj);
    }

    public Servico update(Long id, Servico obj) {
        Servico entity = buscarPorId(id);
        entity.setDescricao(obj.getDescricao());
        entity.setValor(obj.getValor());
        return repository.save(entity);
    }

    public void delete(Long id) {
        buscarPorId(id);
        repository.deleteById(id);
    }

    public Servico fromDTO(ServicoDTO objDto) {
        return new Servico(objDto.getId(), objDto.getDescricao(), objDto.getValor());
    }
}