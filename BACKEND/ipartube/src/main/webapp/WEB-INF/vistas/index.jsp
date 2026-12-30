<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>IparTube</title>
</head>
<body>
	<h1>IparTube</h1>
	
	<c:if test="${sessionScope.usuario != null}">
		<dl>
			<dt>Usuario</dt>
			<dd>${sessionScope.usuario.nombre}</dd>
		</dl>
	</c:if>

	<h2>Canales</h2>
	<ul>
		<c:forEach items="${canales}" var="c">
			<li>${c.nombre}: (${c.usuario.nombre})<br>${c.descripcion}</li>
		</c:forEach>
	</ul>

	<h2>Videos</h2>
	<ul>
		<c:forEach items="${videos}" var="v">
			<li>${v.titulo}<iframe width="560" height="315" src="${v.url}"
					title="YouTube video player"
					allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share"
					referrerpolicy="strict-origin-when-cross-origin" allowfullscreen></iframe>
			</li>
		</c:forEach>
	</ul>

</body>
</html>