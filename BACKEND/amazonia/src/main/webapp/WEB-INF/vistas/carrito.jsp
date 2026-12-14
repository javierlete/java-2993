<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/vistas/includes/cabecera.jsp"%>

<h2>Carrito</h2>

<table>
	<thead>
		<tr>
			<th>Nombre</th>
			<th>Precio</th>
			<th>Cantidad</th>
			<th>Importe</th>
			<th>IVA</th>
			<th>Total</th>
			<th>OPCIONES</th>
		</tr>
	</thead>

	<tbody>
		<c:forEach items="${carrito.lineas}" var="l">
			<tr>
				<th>${l.producto.nombre}</th>
				<td><fmt:formatNumber type="currency"
						value="${l.producto.precio}" /></td>
				<td>
					<form>
						<button>-</button>
						<input value="${l.cantidad}">
						<button>+</button>
					</form>
				</td>
				<td><fmt:formatNumber type="currency" value="${l.importe}" /></td>
				<td><fmt:formatNumber type="currency" value="${l.iva}" /></td>
				<td><fmt:formatNumber type="currency" value="${l.total}" /></td>
				<td><a href="#">Eliminar</a></td>
			</tr>
		</c:forEach>
	</tbody>

	<tfoot>
		<tr>
			<td colspan="3"></td>
			<th><fmt:formatNumber type="currency" value="${carrito.importe}" /></th>
			<th><fmt:formatNumber type="currency" value="${carrito.iva}" /></th>
			<th><fmt:formatNumber type="currency" value="${carrito.total}" /></th>
			<td><a href="#">Vaciar carrito</a></td>
		</tr>
	</tfoot>
</table>

<%@ include file="/WEB-INF/vistas/includes/pie.jsp"%>