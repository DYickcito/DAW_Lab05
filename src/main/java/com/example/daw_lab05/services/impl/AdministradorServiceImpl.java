package com.example.daw_lab05.services.impl;

import com.example.daw_lab05.model.daos.AdministradorDao;
import com.example.daw_lab05.model.daos.impl.DaoFactory;
import com.example.daw_lab05.model.entities.Administrador;
import com.example.daw_lab05.services.AdministradorService;
import com.example.daw_lab05.util.Util;

public class AdministradorServiceImpl implements AdministradorService {
    private AdministradorDao dao;

    public AdministradorServiceImpl() {
        dao = DaoFactory.getAdministradorDao(Util.opc);
    }

    @Override
    public Administrador validar(String u, String p) {
        return dao.Validar(u, p);
    }
}
