<%@page import="java.time.LocalDate"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/includes/cabecera.jsp"%>
<%
request.setAttribute("hoy", LocalDate.now());
%>
<p>
	Listado a
	<javatime:format style="F-" value="${hoy}" />
</p>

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
				<td><a href="admin/clientes/formulario?id=${c.id}">Editar</a> <a
					href="admin/clientes/borrar?id=${c.id}">Borrar</a></td>
			</tr>
		</c:forEach>
	</tbody>

	<tfoot>
		<tr>
			<td colspan="4"></td>
			<td><a href="admin/clientes/formulario">Añadir</a></td>
		</tr>
	</tfoot>
</table>

<%@ include file="/WEB-INF/includes/pie.jsp"%>