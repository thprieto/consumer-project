package com.example.consumer.consumer;

import com.example.consumer.model.Paciente;
import com.example.consumer.service.PacienteService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.LocalDate;
import java.util.Map;

@Component
public class PacienteKafkaConsumer {

    private final PacienteService service;
    private final ObjectMapper mapper = new ObjectMapper();

    @Autowired
    public PacienteKafkaConsumer(PacienteService service) {
        this.service = service;
    }

    @KafkaListener(topics = "${KAFKA_TOPIC:pacientes}", groupId = "${KAFKA_GROUP:consumer-group}")
    public void listen(String message) {
        try {
            // Payload JSON: codigo, nome, cpf, data_nascimento (yyyy-MM-dd)
            Map<String, Object> m = mapper.readValue(message, Map.class);
            Long codigo = Long.valueOf(String.valueOf(m.get("codigo")));
            String nome = (String) m.get("nome");
            String cpf = (String) m.get("cpf");
            String data = (String) m.get("data_nascimento");
            LocalDate nascimento = data != null ? LocalDate.parse(data) : null;

            Paciente p = new Paciente(codigo, nome, cpf, nascimento);
            service.save(p);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
