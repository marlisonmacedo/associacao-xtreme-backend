package com.xtreme.controller;

import com.xtreme.model.Membro;
import com.xtreme.service.MembroService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/membros")
public class MembroController {

    @Autowired
    private MembroService membroService;

    @GetMapping
    public ResponseEntity<List<Membro>> listarTodos() {
        return ResponseEntity.ok(membroService.listarTodos());
    }

    @GetMapping("/ativos")
    public ResponseEntity<List<Membro>> listarAtivos() {
        return ResponseEntity.ok(membroService.listarAtivos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Membro> buscarPorId(@PathVariable Long id) {
        return membroService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Membro> criar(@Valid @RequestBody Membro membro) {
        Membro novoMembro = membroService.salvar(membro);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoMembro);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Membro> atualizar(@PathVariable Long id, @Valid @RequestBody Membro membro) {
        try {
            Membro membroAtualizado = membroService.atualizar(id, membro);
            return ResponseEntity.ok(membroAtualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        membroService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/desativar")
    public ResponseEntity<Void> desativar(@PathVariable Long id) {
        membroService.desativar(id);
        return ResponseEntity.noContent().build();
    }
}
