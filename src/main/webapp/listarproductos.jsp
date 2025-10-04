<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.web.dao.Producto" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Lista de Productos</title>
</head>
<body>

<h1>Productos</h1>
    <table border="1">
        <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Precio</th>
            <th>Descripción</th>
            <th>Acciones</th>
        </tr>
        <%
            List<Producto> productos = (List<Producto>) request.getAttribute("productos");
            if (productos != null) {
                for (Producto p : productos) {
        %>
        <tr>
            <td><%= p.getId() %></td>
            <td><%= p.getNombre() %></td>
            <td><%= p.getPrecio() %></td>
            <td><%= p.getDescripcion() %></td>
            <td>
                <form action="EliminarProductoServlet" method="post" style="display:inline;">
                    <input type="hidden" name="id" value="<%= p.getId() %>"/>
                    <button type="submit">Eliminar</button>
                </form>
            </td>
        </tr>
        <%
                }
            }
        %>
    </table>
    <p><a href="agregarProducto.jsp">Agregar nuevo producto</a></p>

</body>
</html>