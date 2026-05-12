package com.example.controller;

import com.example.entity.Evento;
import com.example.enums.CategoriaEvento;
import com.example.service.EventoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/eventos")
public class EventoController {

    @Autowired
    private EventoService service;

    @PostMapping("/cadastrar")
    public ResponseEntity<Evento> cadastrar(
            @Valid @RequestBody Evento evento
    ) {

        return ResponseEntity.ok(service.cadastrar(evento));
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Evento>> listarTodos() {

        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/buscar/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {

        try {

            return ResponseEntity.ok(service.buscarPorId(id));

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<?> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody Evento evento
    ) {

        try {

            return ResponseEntity.ok(service.atualizar(id, evento));

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/remover/{id}")
    public ResponseEntity<?> remover(@PathVariable Long id) {

        try {

            service.remover(id);

            return ResponseEntity.ok("Evento removido com sucesso");

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PatchMapping("/encerrar/{id}")
    public ResponseEntity<?> encerrar(@PathVariable Long id) {

        try {

            return ResponseEntity.ok(service.encerrarEvento(id));

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/abertos")
    public ResponseEntity<List<Evento>> listarAbertos() {

        return ResponseEntity.ok(service.listarAbertos());
    }

    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<Evento>> buscarPorCategoria(
            @PathVariable CategoriaEvento categoria
    ) {

        return ResponseEntity.ok(service.buscarPorCategoria(categoria));
    }

    @GetMapping("/organizador/{organizador}")
    public ResponseEntity<List<Evento>> buscarPorOrganizador(
            @PathVariable String organizador
    ) {

        return ResponseEntity.ok(service.buscarPorOrganizador(organizador));
    }

    @GetMapping("/data")
    public ResponseEntity<List<Evento>> listarPorData() {

        return ResponseEntity.ok(service.listarAbertosPorData());
    }
}