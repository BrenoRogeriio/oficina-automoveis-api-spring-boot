package com.services;

import com.domains.Cliente;
import com.domains.dtos.ClienteDTO;
import com.repositories.ClienteRepository;
import com.exceptions.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository repository;

    public Cliente buscarPorId(Long id) {
        Optional<Cliente> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException(
                "Objeto não encontrado! Id: " + id + ", Tipo: " + Cliente.class.getName()));
    }

    public List<Cliente> listarTodos() {
        return repository.findAll();
    }

    public Cliente insert(Cliente obj) {
        obj.setId(null);
        return repository.save(obj);
    }

    public Cliente update(Long id, Cliente obj) {
        Cliente entity = buscarPorId(id);
        entity.setNome(obj.getNome());
        entity.setCpf(obj.getCpf());
        entity.setTelefone(obj.getTelefone());
        return repository.save(entity);
    }

    public void delete(Long id) {
        buscarPorId(id);
        repository.deleteById(id);
    }

    public Cliente fromDTO(ClienteDTO objDto) {
        return new Cliente(objDto.getId(), objDto.getNome(), objDto.getCpf(), objDto.getTelefone());
    }
}