package com.rafael.errormanager.controller;

import com.rafael.errormanager.service.KafkaProducerService;
import com.rafael.pedido.model.cliente.ErrorEventoCliente;
import com.rafael.pedido.model.eventos.ErrorEvento;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/v1/eventos")
@RequiredArgsConstructor
public class ProducerController {

    private final KafkaProducerService producerService;

    /**
     * POST /api/v1/eventos/cliente
     * Envía un evento de error de cliente a Kafka.
     */
    @PostMapping("/cliente")
    public ResponseEntity<String> publicarErrorCliente(@RequestBody ErrorEventoCliente errorEvento) {
        log.info("Recibido evento de error de cliente: {}", errorEvento);
        // Asignamos un ID si no viene, para que el productor tenga un identificador
        producerService.sendClienteError(errorEvento);
        return ResponseEntity.ok("Evento de Cliente enviado con ID: " + errorEvento.getCodigo());
    }

    /**
     * POST /api/v1/eventos/producto
     * Envía un evento de error de producto a Kafka.
     */
    @PostMapping("/producto")
    public ResponseEntity<String> publicarErrorProducto(@RequestBody ErrorEvento errorEvento) {
        log.info("Recibido evento de error de producto: {}", errorEvento);
        producerService.sendProductoError(errorEvento);
        return ResponseEntity.ok("Evento de Producto enviado con ID: " + errorEvento.getCodigo());
    }

}
