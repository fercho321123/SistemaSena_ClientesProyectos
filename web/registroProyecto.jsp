<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>SENA - Gestión de Proyectos</title>
</head>
<body>
    <h2>Módulo de Proyectos: Crear Proyecto</h2>
    <form action="ProyectoServlet" method="POST">
        <label>Nombre del Proyecto:</label><br>
        <input type="text" name="nombreProyecto" required><br><br>

        <label>Presupuesto Estimado (COP):</label><br>
        <input type="number" name="presupuesto" required><br><br>

        <label>Tecnología Principal:</label><br>
        <select name="tecnologia">
            <option value="Java Web">Java Web (Servlets/JSP)</option>
            <option value="NodeJS">NodeJS / Express</option>
            <option value="Python">Python / Django</option>
        </select><br><br>

        <button type="submit">Asignar y Crear Proyecto</button>
    </form>
</body>
</html>