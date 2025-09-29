package com.example.daw_lab05.model.daos.impl;

import com.example.daw_lab05.model.daos.AdministradorDao;
import com.example.daw_lab05.model.daos.CursoDao;
import com.example.daw_lab05.util.Tipo;

public class DaoFactory {
    public static AdministradorDao getAdministradorDao(Tipo tipo) {
        switch (tipo) {
            case CST:
                return new AdministradorDaoCallableStatement();
            default:
                return null;
        }
    }

    public static CursoDao getCursoDao(Tipo tipo) {
        switch (tipo) {
            case CST:
                return new CursoDaoCallableStatement();
            default:
                return null;
        }
    }

}
