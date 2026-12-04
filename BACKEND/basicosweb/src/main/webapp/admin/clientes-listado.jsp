<%@page import="com.ipartek.formacion.oop.pojos.Cliente"%>
<%@page import="com.ipartek.formacion.oop.accesodatos.DaoCliente"%>
<%@page import="com.ipartek.formacion.oop.pojos.Producto"%>
<%@page import="com.ipartek.formacion.bibliotecas.fabrica.Fabrica"%>
<%@page import="com.ipartek.formacion.oop.accesodatos.DaoProducto"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Administración: Listado clientes</title>
</head>
<body>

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
			<%
			@SuppressWarnings("unchecked")
			Iterable<Cliente> clientes = (Iterable<Cliente>) request.getAttribute("clientes");

			for (Cliente c : clientes) {
			%>
			<tr>
				<th><%=c.getId()%></th>
				<td><%=c.getNombre()%></td>
				<td><%=c.getApellidos()%></td>
				<td><%=c.getNif()%></td>
				<td><a href="#">Editar</a> <a
					href="clientes/borrar?id=<%=c.getId()%>">Borrar</a></td>
			</tr>
			<%
			}
			%>
		</tbody>

		<tfoot>
			<tr>
				<td colspan="4"></td>
				<td><a href="#">Añadir</a></td>
			</tr>
		</tfoot>
	</table>

</body>
</html>