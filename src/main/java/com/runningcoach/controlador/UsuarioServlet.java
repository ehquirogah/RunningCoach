/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.runningcoach.controlador;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.runningcoach.modelo.Usuario;
import com.runningcoach.dao.UsuarioDAO;

/**
 *
 * @author HP PAVILION
 */
@WebServlet("/UsuarioServlet")
public class UsuarioServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
        
        Usuario u = new Usuario();

        u.setNumeroDocumento(request.getParameter("numeroDocumento"));
        u.setTipoDocumento(request.getParameter("tipoDocumento"));
        u.setNombre(request.getParameter("nombre"));
        u.setContrasena(request.getParameter("contrasena"));

        String edadStr = request.getParameter("edad");
        u.setEdad(edadStr != null && !edadStr.isEmpty() ? Integer.parseInt(edadStr) : 0);

        u.setTipoSangre(request.getParameter("tipoSangre"));
        u.setTelefono(request.getParameter("telefono"));
        u.setDireccion(request.getParameter("direccion"));
        u.setRol(request.getParameter("rol"));

        UsuarioDAO dao = new UsuarioDAO();
        boolean resultado = dao.registrarUsuario(u);

        if (resultado) {
        response.sendRedirect("registro.jsp?exito=true");
        } else {
        response.sendRedirect("registro.jsp?error=true");
        }
    }
}
