package com.resources;

import com.domains.Mecanico;

import com.domains.dtos.MecanicoDTO;
import com.services.MecanicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/api/v1/mecanicos")
public class MecanicoController {

    @Autowired
    private MecanicoService service;

    @GetMapping(value = "/{id}")
    public ResponseEntity<MecanicoDTO> buscarPorId(@PathVariable Long id) {
        Mecanico obj = service.buscarPorId(id);
        return obj != null ? ResponseEntity.ok().body(new MecanicoDTO(obj)) : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<MecanicoDTO>> listarTodos() {
        List<Mecanico> lista = service.listarTodos();
        List<MecanicoDTO> listaDto = lista.stream().map(obj -> new MecanicoDTO(obj)).collect(Collectors.toList());
        return ResponseEntity.ok().body(listaDto);
    }

    @PostMapping
    public ResponseEntity<MecanicoDTO> insert(@Valid @RequestBody MecanicoDTO objDto) {
        Mecanico obj = service.fromDTO(objDto);
        obj = service.insert(obj);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(obj.getId()).toUri();
        return ResponseEntity.created(uri).body(new MecanicoDTO(obj));
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<MecanicoDTO> update(@PathVariable Long id, @Valid @RequestBody MecanicoDTO objDto) {
        Mecanico obj = service.fromDTO(objDto);
        obj = service.update(id, obj);
        return obj != null ? ResponseEntity.ok().body(new MecanicoDTO(obj)) : ResponseEntity.notFound().build();
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}