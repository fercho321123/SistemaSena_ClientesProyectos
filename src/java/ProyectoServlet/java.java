package ProyectoServlet; // Asegúrate de que coincida con el nombre de tu paquete a la izquierda

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ProyectoServlet")
public class java extends HttpServlet { // Si le dejas el nombre 'java' a la clase

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        request.setCharacterEncoding("UTF-8");

        // Captura de parámetros del Módulo de Proyectos
        String proyecto = request.getParameter("nombreProyecto");
        String presupuesto = request.getParameter("presupuesto");
        String tecnologia = request.getParameter("tecnologia");

        try (PrintWriter out = response.getWriter()) {
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Proyecto Registrado</title>");
            out.println("</head>");
            out.println("</body>");
            out.println("<h2>[Backend Java Servlet] - Proyecto Registrado</h2>");
            out.println("<p><strong>Nombre del Proyecto:</strong> " + proyecto + "</p>");
            out.println("<p><strong>Presupuesto:</strong> $" + presupuesto + "</p>");
            out.println("<p><strong>Stack Tecnológico:</strong> " + tecnologia + "</p>");
            out.println("<p style='color:blue;'>Módulo de Proyectos Codificado y Probado con Éxito.</p>");
            out.println("<br><a href='registroProyecto.jsp'>Volver</a>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}