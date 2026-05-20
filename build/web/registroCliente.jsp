<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>SENA - Gestión de Clientes</title>
</head>
<body>
    <h2>Módulo de Clientes: Registrar Nuevo Cliente</h2>
    <form action="ClienteServlet" method="POST">
        <label>Nombre de la Empresa / Cliente:</label><br>
        <input type="text" name="nombreCliente" required><br><br>

        <label>Correo de Contacto:</label><br>
        <input type="email" name="correoCliente" required><br><br>

        <label>Teléfono:</label><br>
        <input type="text" name="telefonoCliente" required><br><br>

        <button type="submit">Guardar Cliente</button>
    </form>
</body>
</html>