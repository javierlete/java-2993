<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<fmt:setLocale value="es_ES" />
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Amazonia: Listado de productos</title>
</head>
<body>

	<h1>Amazonia</h1>

	<h2>Listado de productos</h2>

	<ul>
		<c:forEach items="${productos}" var="p">
			<li>${p.nombre}:<fmt:formatNumber type="currency"
					value="${p.precio}" /> <a href="ficha?id=${p.id}">Ver ficha</a>
			</li>
		</c:forEach>
	</ul>

</body>
</html>