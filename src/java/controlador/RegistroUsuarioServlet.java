package controlador;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.annotation.WebServlet;
import dao.UsuarioDAO;
import modelo.Usuario;

@WebServlet("/RegistroUsuarioServlet")
public class RegistroUsuarioServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

         String nombre = request.getParameter("nombre");
         String correo = request.getParameter("correo");
         String contraseña = request.getParameter("contraseña");
 
         Usuario u = new Usuario(nombre, correo, contraseña);
         UsuarioDAO dao = new UsuarioDAO();
 
         boolean registrado = dao.registrarUsuario(u);

         response.setContentType("text/html;charset=UTF-8");

         if (registrado) {
         response.getWriter().println("<h2>Usuario registrado correctamente</h2>");
}        else {
         response.getWriter().println("<h2>Error al registrar usuario</h2>");
}
    }
}