package com.resources;

import com.domains.Veiculo;

import com.domains.dtos.VeiculoDTO;
import com.services.VeiculoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/api/v1/veiculos")
public class VeiculoController {

    @Autowired
    private VeiculoService service;

    @GetMapping(value = "/{id}")
    public ResponseEntity<VeiculoDTO> buscarPorId(@PathVariable Long id) {
        Veiculo obj = service.buscarPorId(id);
        return obj != null ? ResponseEntity.ok().body(new VeiculoDTO(obj)) : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<VeiculoDTO>> listarTodos() {
        List<Veiculo> lista = service.listarTodos();
        List<VeiculoDTO> listaDto = lista.stream()
                .map(obj -> new VeiculoDTO(obj))
                .collect(Collectors.toList());
        return ResponseEntity.ok().body(listaDto);
    }

    @PostMapping
    public ResponseEntity<VeiculoDTO> insert(@Valid @RequestBody VeiculoDTO objDto) {
        Veiculo obj = service.fromDTO(objDto);
        obj = service.insert(obj);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(obj.getId()).toUri();
        return ResponseEntity.created(uri).body(new VeiculoDTO(obj));
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<VeiculoDTO> update(@PathVariable Long id, @Valid @RequestBody VeiculoDTO objDto) {
        Veiculo obj = service.fromDTO(objDto);
        obj = service.update(id, obj);
        return obj != null ? ResponseEntity.ok().body(new VeiculoDTO(obj)) : ResponseEntity.notFound().build();
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}