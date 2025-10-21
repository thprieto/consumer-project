package com.example.consumer.controller;

import com.example.consumer.model.Paciente;
import com.example.consumer.service.PacienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {

    private final PacienteService service;

    public PacienteController(PacienteService service) { this.service = service; }

    @GetMapping
    public List<Paciente> all() { return service.findAll(); }

    @GetMapping("/{codigo}")
    public ResponseEntity<Paciente> byId(@PathVariable Long codigo) {
        return service.findById(codigo).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
