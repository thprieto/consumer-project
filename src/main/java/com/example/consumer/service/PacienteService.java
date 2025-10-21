package com.example.consumer.service;

import com.example.consumer.model.Paciente;
import com.example.consumer.repository.PacienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class PacienteService {

    private final PacienteRepository repository;

    public PacienteService(PacienteRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Paciente save(Paciente p) {
        return repository.save(p);
    }

    public List<Paciente> findAll() {
        return repository.findAll();
    }

    public Optional<Paciente> findById(Long codigo) { return repository.findById(codigo); }
}
