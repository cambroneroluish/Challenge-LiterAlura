package com.alura.literalura.service;

public interface ConvierteDatos {
    <T> T obtenerDatos(String json, Class<T> clase);
}