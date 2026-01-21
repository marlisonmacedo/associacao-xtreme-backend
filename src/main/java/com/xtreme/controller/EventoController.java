package com.xtreme.controller;

import com.xtreme.model.Evento;
import com.xtreme.service.EventoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/eventos")
public class EventoController {

    @Autowired
    private EventoService eventoService;

    @GetMapping
    public ResponseEntity<List<Evento>> listarTodos() {
        return ResponseEntity.ok(eventoService.listarTodos());
    }

    @GetMapping("/ativos")
    public ResponseEntity<List<Evento>> listarAtivos() {
        return ResponseEntity.ok(eventoService.listarAtivos());
    }

    @GetMapping("/proximos")
    public ResponseEntity<List<Evento>> listarProximos() {
        return ResponseEntity.ok(eventoService.listarProximos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Evento> buscarPorId(@PathVariable Long id) {
        return eventoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/tipo/{tipoEvento}")
    public ResponseEntity<List<Evento>> buscarPorTipo(@PathVariable Evento.TipoEvento tipoEvento) {
        return ResponseEntity.ok(eventoService.buscarPorTipo(tipoEvento));
    }

    @PostMapping
    public ResponseEntity<Evento> criar(@Valid @RequestBody Evento evento) {
        Evento novoEvento = eventoService.salvar(evento);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoEvento);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Evento> atualizar(@PathVariable Long id, @Valid @RequestBody Evento evento) {
        try {
            Evento eventoAtualizado = eventoService.atualizar(id, evento);
            return ResponseEntity.ok(eventoAtualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        eventoService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/desativar")
    public ResponseEntity<Void> desativar(@PathVariable Long id) {
        eventoService.desativar(id);
        return ResponseEntity.noContent().build();
    }
}
