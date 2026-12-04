package com.notas.backend.controllers.dto;

public class NotaResponse {

    private int notaId;
    private String titulo;
    private String descripcion;
    private String categoria;

    public int getNotaId() {
        return notaId;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getCategoria() {
        return categoria;
    }

}
