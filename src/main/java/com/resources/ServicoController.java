package com.resources;

import com.domains.Servico;
import com.domains.dtos.ServicoDTO;
import com.services.ServicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/api/v1/servicos")
public class ServicoController {

    @Autowired
    private ServicoService service;

    @GetMapping(value = "/{id}")
    public ResponseEntity<ServicoDTO> buscarPorId(@PathVariable Long id) {
        Servico obj = service.buscarPorId(id);
        return obj != null ? ResponseEntity.ok().body(new ServicoDTO(obj)) : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<ServicoDTO>> listarTodos() {
        List<Servico> lista = service.listarTodos();
        List<ServicoDTO> listaDto = lista.stream().map(obj -> new ServicoDTO(obj)).collect(Collectors.toList());
        return ResponseEntity.ok().body(listaDto);
    }

    @PostMapping
    public ResponseEntity<ServicoDTO> insert(@Valid @RequestBody ServicoDTO objDto) {
        Servico obj = service.fromDTO(objDto);
        obj = service.insert(obj);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(obj.getId()).toUri();
        return ResponseEntity.created(uri).body(new ServicoDTO(obj));
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<ServicoDTO> update(@PathVariable Long id, @Valid @RequestBody ServicoDTO objDto) {
        Servico obj = service.fromDTO(objDto);
        obj = service.update(id, obj);
        return obj != null ? ResponseEntity.ok().body(new ServicoDTO(obj)) : ResponseEntity.notFound().build();
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}