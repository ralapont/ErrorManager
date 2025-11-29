package com.rafael.errormanager.model.repository;

import com.rafael.errormanager.model.documents.ItemCliente;
import com.rafael.errormanager.model.documents.ItemProducto;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import java.util.List;

public interface ItemClienteRepository extends ElasticsearchRepository<ItemCliente, String> {
    // Spring crea automáticamente la consulta de Elasticsearch por ti.
    List<ItemProducto> findByCodigo(Long codigo);
}
