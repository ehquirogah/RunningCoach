package com.runningcoach.util;

import com.runningcoach.dao.UsuarioDAO;
import com.runningcoach.modelo.Usuario;

public class PruebaRegistro {

    public static void main(String[] args) {

        Usuario u = new Usuario();
        u.setNumeroDocumento("123456789");
        u.setTipoDocumento("CC");
        u.setNombre("Harrison Quiroga");
        u.setContrasena("1234");
        u.setEdad(30);
        u.setTipoSangre("O+");
        u.setTelefono("3001234567");
        u.setDireccion("Yopal, Casanare");
        u.setRol("Atleta");

        UsuarioDAO dao = new UsuarioDAO();
        dao.registrarUsuario(u);
    }
}
