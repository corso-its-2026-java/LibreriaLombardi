package com.its.librerialombardi.service;

import com.its.librerialombardi.entity.Libro;

import java.util.List;

public interface LibreriaService {
    List<Libro> getAll();

    String create(Libro libro);
}
