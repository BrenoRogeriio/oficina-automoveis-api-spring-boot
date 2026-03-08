package com.resources;

import com.domains.OrdemServico;
import com.domains.dtos.OrdemServicoDTO;
import com.services.OrdemServicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/api/v1/ordens-servico")
public class OrdemServicoController {

    @Autowired
    private OrdemServicoService service;

    @GetMapping(value = "/{id}")
    public ResponseEntity<OrdemServicoDTO> buscarPorId(@PathVariable Long id) {
        OrdemServico obj = service.buscarPorId(id);
        return obj != null ? ResponseEntity.ok().body(new OrdemServicoDTO(obj)) : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<OrdemServicoDTO>> listarTodos() {
        List<OrdemServico> lista = service.listarTodos();
        List<OrdemServicoDTO> listaDto = lista.stream()
                .map(obj -> new OrdemServicoDTO(obj))
                .collect(Collectors.toList());
        return ResponseEntity.ok().body(listaDto);
    }

    @PostMapping
    public ResponseEntity<OrdemServicoDTO> insert(@Valid @RequestBody OrdemServicoDTO objDto) {
        OrdemServico obj = service.fromDTO(objDto);
        obj = service.insert(obj);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(obj.getId()).toUri();
        return ResponseEntity.created(uri).body(new OrdemServicoDTO(obj));
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<OrdemServicoDTO> update(@PathVariable Long id, @Valid @RequestBody OrdemServicoDTO objDto) {
        OrdemServico obj = service.fromDTO(objDto);
        obj = service.update(id, obj);
        return obj != null ? ResponseEntity.ok().body(new OrdemServicoDTO(obj)) : ResponseEntity.notFound().build();
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}