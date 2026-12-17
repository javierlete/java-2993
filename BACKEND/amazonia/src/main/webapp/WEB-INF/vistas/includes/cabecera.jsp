<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<fmt:setLocale value="es_ES" />
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Amazonia</title>
<base href="${pageContext.request.contextPath}/cf/">
<link rel="stylesheet" href="../css/amazonia.css">
</head>
<body>

	<h1>Amazonia</h1>

	<ul>
		<li><a href="">Principal</a></li>
		<li><a href="carrito">Carrito</a></li>

		<c:if test="${sessionScope.usuario != null}">
			<c:if test="${sessionScope.usuario.cliente.isEmpty()}">
				<li>${sessionScope.usuario.email}</li>
			</c:if>

			<c:if test="${sessionScope.usuario.cliente.isPresent()}">
				<li>${sessionScope.usuario.cliente.get().nombre}</li>
			</c:if>

			<li><a href="admin/productos">Administración de productos</a></li>
		</c:if>

		<c:choose>
			<c:when test="${sessionScope.usuario == null}">
				<li><a href="login">Iniciar sesión</a></li>
			</c:when>
			<c:otherwise>
				<li><a href="logout">Cerrar sesión</a></li>
			</c:otherwise>
		</c:choose>
	</ul>