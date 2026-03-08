package com.services;

import com.domains.Mecanico;
import com.domains.dtos.MecanicoDTO;
import com.repositories.MecanicoRepository;
import com.exceptions.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MecanicoService {

    @Autowired
    private MecanicoRepository repository;

    public Mecanico buscarPorId(Long id) {
        Optional<Mecanico> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException(
                "Mecânico não encontrado! Id: " + id));
    }

    public List<Mecanico> listarTodos() {
        return repository.findAll();
    }

    public Mecanico insert(Mecanico obj) {
        obj.setId(null);
        return repository.save(obj);
    }

    public Mecanico update(Long id, Mecanico obj) {
        Mecanico entity = buscarPorId(id);
        entity.setNome(obj.getNome());
        entity.setEspecialidade(obj.getEspecialidade());
        return repository.save(entity);
    }

    public void delete(Long id) {
        buscarPorId(id);
        repository.deleteById(id);
    }

    public Mecanico fromDTO(MecanicoDTO objDto) {
        return new Mecanico(objDto.getId(), objDto.getNome(), objDto.getEspecialidade());
    }
}