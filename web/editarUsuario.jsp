<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Editar Usuario</title>
</head>
<body>

    <h2>Editar Usuario</h2>

    <form action="EditarUsuarioServlet" method="post">

        <input type="hidden" name="id" value="<%= request.getParameter("id") %>">

        Nombre: <input type="text" name="nombre"><br><br>
        Correo: <input type="text" name="correo"><br><br>
        Contraseña: <input type="password" name="contraseña"><br><br>

        <input type="submit" value="Actualizar">

    </form>

</body>
</html>