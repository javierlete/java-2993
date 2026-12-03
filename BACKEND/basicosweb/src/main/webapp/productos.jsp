<%@page import="com.ipartek.formacion.oop.pojos.Producto"%>
<%@page import="com.ipartek.formacion.bibliotecas.fabrica.Fabrica"%>
<%@page import="com.ipartek.formacion.oop.accesodatos.DaoProducto"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Listado de productos</title>
</head>
<body>

	<%
	DaoProducto dao = Fabrica.fabricar("dao.producto");
	%>

	<ul>
		<%
		for (Producto p : dao.obtenerTodos()) {
		%>
		<li><%= p.getNombre() %></li>
		<%
		}
		%>
	</ul>

</body>
</html>