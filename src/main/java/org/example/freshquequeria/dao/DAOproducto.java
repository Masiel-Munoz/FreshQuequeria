package org.example.freshquequeria.dao;

import org.example.freshquequeria.model.Producto;

import java.util.List;

public interface DAOproducto {

    List<Producto> obtenerTodos();

    void Insertar(Producto producto);

    void Actualizar(Producto producto);

    void Eliminar(String rut);
}
