<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="modelo.Usuario"%>

<!DOCTYPE html>
<html>
<head>
    <title>Lista de Usuarios</title>
</head>
<body>

    <h2>Usuarios Registrados</h2>

    <table border="1">
        <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Correo</th>
            <th>Contraseña</th>
            <th>Acciones</th>
        </tr>

        <%
            List<Usuario> lista = (List<Usuario>) request.getAttribute("usuarios");

            if (lista != null) {
                for (Usuario u : lista) {
        %>

        <tr>
            <td><%= u.getId_usuario() %></td>
            <td><%= u.getNombre() %></td>
            <td><%= u.getCorreo() %></td>
            <td><%= u.getContraseña() %></td>
            <td>
                <a href="editarUsuario.jsp?id=<%= u.getId_usuario() %>">Editar</a>
                |
                <a href="EliminarUsuarioServlet?id=<%= u.getId_usuario() %>">Eliminar</a>
            </td>
        </tr>

        <%
                }
            }
        %>
    </table>

</body>
</html>