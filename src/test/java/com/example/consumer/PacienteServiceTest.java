package com.example.consumer;

import com.example.consumer.model.Paciente;
import com.example.consumer.repository.PacienteRepository;
import com.example.consumer.service.PacienteService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class PacienteServiceTest {

    @Test
    void saveCallsRepository() {
        PacienteRepository repo = mock(PacienteRepository.class);
        PacienteService service = new PacienteService(repo);

        Paciente p = new Paciente(1L, "Teste", "12345678901", LocalDate.of(1990,1,1));
        when(repo.save(p)).thenReturn(p);

        Paciente saved = service.save(p);
        verify(repo, times(1)).save(p);
        assertEquals(p, saved);
    }
}
