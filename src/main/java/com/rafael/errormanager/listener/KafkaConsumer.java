package com.rafael.errormanager.listener;

import com.rafael.errormanager.model.documents.ItemCliente;
import com.rafael.errormanager.model.documents.ItemProducto;
import com.rafael.errormanager.model.repository.ItemClienteRepository;
import com.rafael.errormanager.model.repository.ItemProductoRepository;
import com.rafael.pedido.model.cliente.ErrorEventoCliente;
import com.rafael.pedido.model.eventos.ErrorEvento;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

@Slf4j
@RequiredArgsConstructor
@Component
public class KafkaConsumer {

    private final ItemProductoRepository itemProductoRepository;
    private final ItemClienteRepository itemClienteRepository;

    @KafkaListener(topics = "${kafka.topicos.clientes}", groupId = "elasticsearch-group")
    public void consumeClientes(ErrorEventoCliente errorCliente, @Header(KafkaHeaders.RECEIVED_TOPIC) String topic) {
        // Lógica específica para errores de clientes
        log.info("Error de Cliente recibido del topic '{}': {}", topic, errorCliente);

        ItemCliente itemCliente = ItemCliente.builder()
                .codigo(errorCliente.getCodigo())
                .message(errorCliente.getMensaje())
                .fechaCreacion(java.time.LocalDateTime.now())
                .build();
        itemClienteRepository.save(itemCliente);
    }

    @KafkaListener(topics = "${kafka.topicos.producto}", groupId = "elasticsearch-group")
    public void consumeProductos(ErrorEvento errorEvento, @Header(KafkaHeaders.RECEIVED_TOPIC) String topic) {
        // Lógica específica para errores de producto
        log.info("Error de Producto recibido del topic '{}': {}", topic, errorEvento);
        ItemProducto itemProducto = ItemProducto.builder()
                .codigo(errorEvento.getCodigo())
                .message(errorEvento.getMensaje())
                .stock(errorEvento.getStock())
                .fechaCreacion(java.time.LocalDateTime.now())
                .build();

        itemProductoRepository.save(itemProducto);
    }
}
