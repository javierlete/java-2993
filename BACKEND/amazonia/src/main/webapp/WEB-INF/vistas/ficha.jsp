<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<fmt:setLocale value="es_ES" />
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Amazonia: Ficha de ${producto.nombre}</title>
</head>
<body>

	<h1>Amazonia</h1>

	<c:if test="${producto != null}">
		<h2>${producto.nombre}</h2>

		<dl>
			<dt>Nombre</dt>
			<dd>${producto.nombre}</dd>
			<dt>Precio</dt>
			<dd>
				<fmt:formatNumber type="currency" value="${producto.precio}" />
			</dd>
		</dl>
	</c:if>
	
	<c:if test="${producto == null}">
		<h2>No se ha encontrado el producto</h2>
	</c:if>
</body>
</html>