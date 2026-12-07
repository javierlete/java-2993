<%@page import="com.ipartek.formacion.oop.pojos.Producto"%>
<%@page import="com.ipartek.formacion.bibliotecas.fabrica.Fabrica"%>
<%@page import="com.ipartek.formacion.oop.accesodatos.DaoProducto"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<fmt:setLocale value="es_ES"/>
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

request.setAttribute("productos", dao.obtenerTodos());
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
			<c:forEach items="${productos}" var="p">
				<tr>
					<th>${p.id}</th>
					<td>${p.nombre}</td>
					<td><fmt:formatNumber type="currency" value="${p.precio}"/></td>
					<td><a href="productos-formulario.jsp?id=${p.id}">Editar</a> <a
						href="productos-listado.jsp?op=borrar&id=${p.id}">Borrar</a></td>
				</tr>
			</c:forEach>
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