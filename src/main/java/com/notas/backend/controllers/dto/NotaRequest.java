package com.notas.backend.controllers.dto;

import lombok.Data;

@Data
public class NotaRequest {

    private String titulo;
    private String descripcion;
    private String categoria;

    public NotaRequest(String titulo, String descripcion, String categoria) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
    }

}
