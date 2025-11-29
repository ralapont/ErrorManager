package com.rafael.errormanager.model.documents;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

import java.time.LocalDateTime;

@Data  @NoArgsConstructor @AllArgsConstructor @Builder
@Document(indexName = "producto_error_index") // Mapea la clase al índice 'items_index' en Elasticsearch
public class ItemProducto {

    // 1. ID (Identificador Único)
    @Id
    private String id;

    // 2. CODIGO (String, exact match)
    // FieldType.Keyword: Ideal para campos que no se dividen en palabras y se usan para filtrar/agrupar (facetas).
    @Field(type = FieldType.Keyword)
    private String codigo;

    // 3. STOCK (Integer)
    // FieldType.Integer: Para números enteros.
    @Field(type = FieldType.Integer)
    private Integer stock;

    // 4. MESSAGE (String, full-text search)
    // FieldType.Text: Ideal para contenido de texto libre donde se quiere hacer búsqueda por palabras.
    @Field(type = FieldType.Text)
    private String message;

    // 5. FECHA DE CREACIÓN (Timestamp)
    // FieldType.Date: Para almacenar fechas y horas, útil para consultas de rango (rangos de tiempo).
    @Field(type = FieldType.Date, format = {}, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime fechaCreacion;

}
