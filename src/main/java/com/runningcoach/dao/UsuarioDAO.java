package com.runningcoach.dao;

import com.runningcoach.modelo.Usuario;
import com.runningcoach.util.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UsuarioDAO {

    public boolean registrarUsuario(Usuario u) {

        String sql = "INSERT INTO usuario (numero_documento, tipo_documento, nombre, contrasena, edad, tipo_sangre, telefono, direccion, rol) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getNumeroDocumento());
            ps.setString(2, u.getTipoDocumento());
            ps.setString(3, u.getNombre());
            ps.setString(4, u.getContrasena());
            ps.setInt(5, u.getEdad());
            ps.setString(6, u.getTipoSangre());
            ps.setString(7, u.getTelefono());
            ps.setString(8, u.getDireccion());
            ps.setString(9, u.getRol());

            ps.executeUpdate();

            System.out.println("✅ Usuario registrado correctamente");
            return true;

        } catch (Exception e) {
             e.printStackTrace();   // 👈 IMPORTANTE
            return false;
        }
    }
}
