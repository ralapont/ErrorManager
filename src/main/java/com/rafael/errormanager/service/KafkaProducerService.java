package com.rafael.errormanager.service;

import com.rafael.pedido.model.cliente.ErrorEventoCliente;
import com.rafael.pedido.model.eventos.ErrorEvento;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class KafkaProducerService {

    @Value("${kafka.topicos.clientes}")
    private String clienteTopic;
    @Value("${kafka.topicos.producto}")
    private String productoTopic;

    private final KafkaTemplate<String, ErrorEvento> kafkaProductoTemplate;
    private final KafkaTemplate<String, ErrorEventoCliente> kafkaClienteTemplate;

    /**
     * Envía un evento al tópico de clientes.
     */
    public void sendClienteError(ErrorEventoCliente evento) {
        log.info("Enviando error de cliente al tópico: {}", clienteTopic);
        kafkaClienteTemplate.send(clienteTopic, String.valueOf(evento.getCodigo()), evento);
        // Usamos el 'codigo' como clave (key) para asegurar el orden/particionamiento
    }

    /**
     * Envía un evento al tópico de productos.
     */
    public void sendProductoError(ErrorEvento evento) {
        log.info("Enviando error de producto al tópico: {}", productoTopic);
        kafkaProductoTemplate.send(productoTopic, evento.getCodigo(), evento);
    }
}
