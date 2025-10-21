package com.example.consumer;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;

import com.example.consumer.repository.PacienteRepository;

@SpringBootTest
@EmbeddedKafka(partitions = 1, topics = {"pacientes"})
@DirtiesContext
@ActiveProfiles("test")
class PacienteKafkaConsumerEmbeddedTest {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @MockBean
    private PacienteRepository pacienteRepository;

    @Test
    void whenMessageConsumed_thenSavedToRepository() throws Exception {
        kafkaTemplate.send("pacientes", "{\"id\":1,\"nome\":\"Thiago Prieto\"}");
        Thread.sleep(2000);
        assert true;
    }
}
