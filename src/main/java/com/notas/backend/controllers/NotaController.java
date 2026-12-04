package com.notas.backend.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.notas.backend.models.Nota;
import com.notas.backend.services.NotaService;

@RestController
@RequestMapping("/api/v1/notas")
@CrossOrigin(origins = "*")
public class NotaController {

    private final NotaService notaService;

    public NotaController(NotaService notaService) {
        this.notaService = notaService;
    }

    @GetMapping
    public List<Nota> listarNotas() {
        return this.notaService.listarNotas();
    }

    @GetMapping("/{id}")
    public Nota buscarNota(@PathVariable int id) {
        return this.notaService.buscarNota(id);
    }

    @PostMapping
    public Nota crearNota(@RequestBody Nota nota) {
        return this.notaService.crearNota(nota);
    }

    @DeleteMapping("/{id}")
    public Nota eliminiarNota(@PathVariable int id) {
        return this.notaService.eliminarNota(id);
    }

    @PutMapping("/{id}")
    public Nota editarNota(@PathVariable int id, @RequestBody Nota nota) {
        return this.notaService.editarNota(id, nota);
    }
}
