package com.example.daw_lab05.model.daos;

import com.example.daw_lab05.model.entities.Administrador;

public interface AdministradorDao {
    public Administrador Validar(String user, String password);
}
