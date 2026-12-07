<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<%@ taglib uri="http://sargue.net/jsptags/time" prefix="javatime"%>
<fmt:setLocale value="es_ES" />
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Amazonia</title>
<base href="${pageContext.request.contextPath}/">
</head>
<body>

	<h1>Amazonia</h1>

	<ul>
		<li>Listado clientes: <a href="admin/clientes">Clientes</a></li>
		<li>Listado productos: <a href="admin/productos-listado.jsp">Productos</a></li>
	</ul>