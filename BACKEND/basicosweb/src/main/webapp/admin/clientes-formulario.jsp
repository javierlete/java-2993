<%@page import="com.ipartek.formacion.oop.pojos.Cliente"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Formulario de clientes</title>
</head>
<body>

	<%
	Cliente c = (Cliente) request.getAttribute("cliente");
	%>

	<form>
		<input placeholder="Nombre" value="<%= c != null ? c.getNombre(): ""%>">
		<input placeholder="Apellidos" value="<%= c != null ? c.getApellidos() : ""%>">
		<input placeholder="NIF" value="<%= c != null ? c.getNif() : ""%>">

		<button>Guardar</button>
	</form>

</body>
</html>