package com.resources;


import com.domains.Cliente;
import com.domains.dtos.ClienteDTO;
import com.services.ClienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/api/v1/clientes")
public class ClienteController {

    @Autowired
    private ClienteService service;

    // BUSCAR RECURSO POR ID

    @GetMapping(value = "/{id}")
    public ResponseEntity<ClienteDTO> buscarPorId(@PathVariable Long id) {
        Cliente obj = service.buscarPorId(id);
        if (obj != null) {

            return ResponseEntity.ok().body(new ClienteDTO(obj));
        }
        return ResponseEntity.notFound().build();
    }

    // LISTAGEM GERAL DE RECURSOS

    @GetMapping
    public ResponseEntity<List<ClienteDTO>> listarTodos() {
        List<Cliente> lista = service.listarTodos();

        List<ClienteDTO> listaDto = lista.stream()
                .map(obj -> new ClienteDTO(obj))
                .collect(Collectors.toList());
        return ResponseEntity.ok().body(listaDto);
    }

    // CRIAÇÃO DE NOVO RECURSO

    @PostMapping
    public ResponseEntity<ClienteDTO> insert(@Valid @RequestBody ClienteDTO objDto) {

        Cliente obj = service.fromDTO(objDto);
        obj = service.insert(obj);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(obj.getId()).toUri();


        return ResponseEntity.created(uri).body(new ClienteDTO(obj));
    }

    // ATUALIZAÇÃO DE RECURSO EXISTENTE

    @PutMapping(value = "/{id}")
    public ResponseEntity<ClienteDTO> update(@PathVariable Long id, @Valid @RequestBody ClienteDTO objDto) {
        Cliente obj = service.fromDTO(objDto);
        obj = service.update(id, obj);

        if (obj != null) {
            return ResponseEntity.ok().body(new ClienteDTO(obj));
        }
        return ResponseEntity.notFound().build();
    }


    // REMOÇÃO DE RECURSO

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}