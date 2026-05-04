package com.gestion.dao;

import java.util.List;
import com.gestion.exception.GestionException;

// La <T> significa que funciona con cualquier clase.
public interface ICrud<T> {
    List<T> listar() throws GestionException;
    void crear(T t) throws GestionException;
    void actualizar(T t) throws GestionException;
    void eliminar(int id) throws GestionException;
}