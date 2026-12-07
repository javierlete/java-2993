<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/includes/cabecera.jsp" %>

	<form action="admin/clientes/formulario" method="post">
		<input type="hidden" name="id" value="${cliente.id}">
		<input name="nombre" placeholder="Nombre" value="${cliente.nombre}">
		<input name="apellidos" placeholder="Apellidos" value="${cliente.apellidos}">
		<input name="nif" placeholder="NIF" value="${cliente.nif}">

		<button>Guardar</button>
	</form>

<%@ include file="/WEB-INF/includes/pie.jsp" %>