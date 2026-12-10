<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/vistas/includes/cabecera.jsp" %>

	<h2>Listado de productos</h2>

	<ul>
		<c:forEach items="${productos}" var="p">
			<li>${p.nombre}:<fmt:formatNumber type="currency"
					value="${p.precio}" /> <a href="ficha?id=${p.id}">Ver ficha</a>
			</li>
		</c:forEach>
	</ul>

<%@ include file="/WEB-INF/vistas/includes/pie.jsp" %>