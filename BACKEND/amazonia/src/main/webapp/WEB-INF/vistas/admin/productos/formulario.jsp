<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/vistas/includes/cabecera.jsp" %>

<form action="admin/productos/formulario" method="post">
	<input type="hidden" name="id" value="${producto.id}">
	<input name="nombre" value="${producto.nombre}" placeholder="Nombre">
	<input name="precio" value="${producto.precio}" placeholder="Precio">
	
	<button>Guardar</button>
</form>

<%@ include file="/WEB-INF/vistas/includes/pie.jsp" %>