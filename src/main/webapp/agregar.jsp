<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Agregar Producto</title>
</head>
<body>
    <h1>Agregar Producto</h1>
    <form action="ProductoServlet" method="post">
        <label>Nombre:</label>
        <input type="text" name="nombre" required/><br/><br/>
        <label>Precio:</label>
        <input type="number" step="0.01" name="precio" required/><br/><br/>
        <label>Descripción:</label>
        <input type="text" name="descripcion"/><br/><br/>
        <button type="submit">Agregar</button>
    </form>
    <p><a href="listarProductos">Ver lista de productos</a></p>

</body>
</html>