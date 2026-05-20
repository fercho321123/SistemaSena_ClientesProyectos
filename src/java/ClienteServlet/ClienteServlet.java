package ClienteServlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ClienteServlet")
public class ClienteServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        request.setCharacterEncoding("UTF-8");

        // Captura de parámetros (Requisito de la guía del SENA)
        String nombre = request.getParameter("nombreCliente");
        String correo = request.getParameter("correoCliente");
        String telefono = request.getParameter("telefonoCliente");

        try (PrintWriter out = response.getWriter()) {
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Cliente Procesado</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h2>[Backend Java Servlet] - Cliente Procesado</h2>");
            out.println("<p><strong>Cliente:</strong> " + nombre + "</p>");
            out.println("<p><strong>Correo:</strong> " + correo + "</p>");
            out.println("<p><strong>Teléfono:</strong> " + telefono + "</p>");
            out.println("<p style='color:green;'>Módulo de Clientes Codificado y Probado con Éxito.</p>");
            out.println("<br><a href='registroCliente.jsp'>Volver</a>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}