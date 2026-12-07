<%@page import="java.time.LocalDate"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="http://sargue.net/jsptags/time" prefix="javatime" %>
<%
request.setAttribute("hoy", LocalDate.now());
%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Administración: Listado clientes</title>
</head>
<body>

	<p>Listado a <javatime:format style="F-" value="${hoy}"/> </p>

	<table>
		<thead>
			<tr>
				<th>Id</th>
				<th>Nombre</th>
				<th>Apellidos</th>
				<th>NIF</th>
				<th>OPCIONES</th>
			</tr>
		</thead>

		<tbody>
			<c:forEach items="${clientes}" var="c">
				<tr>
					<th>${c.id}</th>
					<td>${c.nombre}</td>
					<td>${c.apellidos}</td>
					<td>${c.nif}</td>
					<td><a href="clientes/formulario?id=${c.id}">Editar</a> <a
						href="clientes/borrar?id=${c.id}">Borrar</a></td>
				</tr>
			</c:forEach>
		</tbody>

		<tfoot>
			<tr>
				<td colspan="4"></td>
				<td><a href="clientes/formulario">Añadir</a></td>
			</tr>
		</tfoot>
	</table>

</body>
</html>