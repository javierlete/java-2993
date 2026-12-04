<%@page import="com.ipartek.formacion.oop.pojos.Producto"%>
<%@page import="com.ipartek.formacion.bibliotecas.fabrica.Fabrica"%>
<%@page import="com.ipartek.formacion.oop.accesodatos.DaoProducto"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%
DaoProducto dao = Fabrica.fabricar("dao.producto");

String op = request.getParameter("op");

if (op != null) {
	switch (op) {
	case "borrar":
		Long id = Long.parseLong(request.getParameter("id"));
		dao.borrar(id);
		break;
	}
}
%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Administración: Listado productos</title>
</head>
<body>

	<table>
		<thead>
			<tr>
				<th>Id</th>
				<th>Nombre</th>
				<th>Precio</th>
				<th>OPCIONES</th>
			</tr>
		</thead>

		<tbody>
			<%
			for (Producto p : dao.obtenerTodos()) {
			%>
			<tr>
				<th><%=p.getId()%></th>
				<td><%=p.getNombre()%></td>
				<td><%=p.getPrecio()%></td>
				<td><a href="productos-formulario.jsp?id=<%=p.getId()%>">Editar</a> <a
					href="productos-listado.jsp?op=borrar&id=<%=p.getId()%>">Borrar</a></td>
			</tr>
			<%
			}
			%>
		</tbody>

		<tfoot>
			<tr>
				<td colspan="3"></td>
				<td><a href="productos-formulario.jsp">Añadir</a></td>
			</tr>
		</tfoot>
	</table>

</body>
</html>