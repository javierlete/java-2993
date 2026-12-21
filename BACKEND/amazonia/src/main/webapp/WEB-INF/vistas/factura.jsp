<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/vistas/includes/cabecera.jsp"%>

<h2>Factura</h2>

<dl>
	<dt>Fecha</dt>
	<dd>${factura.fecha}</dd>

	<dt>Número</dt>
	<dd>${factura.numero}</dd>

	<dt>Nombre</dt>
	<dd>${factura.cliente.nombre}</dd>

	<dt>Apellidos</dt>
	<dd>${factura.cliente.apellidos}</dd>

	<dt>NIF</dt>
	<dd>${factura.cliente.nif}</dd>
</dl>

<table>
	<thead>
		<tr>
			<th>Nombre</th>
			<th>Precio</th>
			<th>Cantidad</th>
			<th>Importe</th>
			<th>IVA</th>
			<th>Total</th>
		</tr>
	</thead>

	<tbody>
		<c:forEach items="${factura.lineas}" var="l">
			<tr>
				<th>${l.producto.nombre}</th>
				<td><fmt:formatNumber type="currency"
						value="${l.producto.precio}" /></td>
				<td>${l.cantidad}</td>
				<td><fmt:formatNumber type="currency" value="${l.importe}" /></td>
				<td><fmt:formatNumber type="currency" value="${l.iva}" /></td>
				<td><fmt:formatNumber type="currency" value="${l.total}" /></td>
			</tr>
		</c:forEach>
	</tbody>

	<tfoot>
		<tr>
			<td colspan="3"></td>
			<th><fmt:formatNumber type="currency" value="${factura.importe}" /></th>
			<th><fmt:formatNumber type="currency" value="${factura.iva}" /></th>
			<th><fmt:formatNumber type="currency" value="${factura.total}" /></th>
		</tr>
	</tfoot>
</table>

<%@ include file="/WEB-INF/vistas/includes/pie.jsp"%>