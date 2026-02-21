<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Registro Usuario</title>
</head>
<body>

<h2>Registro de Usuario</h2>

<%
String exito = request.getParameter("exito");
String error = request.getParameter("error");

if ("true".equals(exito)) {
%>
    <h3 style="color:green;">✅ Usuario registrado correctamente</h3>
<%
}

if ("true".equals(error)) {
%>
    <h3 style="color:red;">❌ Error al registrar usuario</h3>
<%
}
%>

<form action="UsuarioServlet" method="post">

    Número Documento: <input type="text" name="numeroDocumento" required><br><br>

    Tipo Documento:
    <select name="tipoDocumento">
        <option value="CC">CC</option>
        <option value="TI">TI</option>
        <option value="CE">CE</option>
    </select><br><br>

    Nombre: <input type="text" name="nombre" required><br><br>

    Contraseña: <input type="password" name="contrasena" required><br><br>

    Edad: <input type="number" name="edad"><br><br>

    Tipo Sangre: <input type="text" name="tipoSangre"><br><br>

    Teléfono: <input type="text" name="telefono"><br><br>

    Dirección: <input type="text" name="direccion"><br><br>

    Rol:
    <select name="rol">
        <option value="Atleta">Atleta</option>
        <option value="Entrenador">Entrenador</option>
        <option value="Administrador">Administrador</option>
    </select><br><br>

    <input type="submit" value="Registrar">

</form>

</body>
</html>
