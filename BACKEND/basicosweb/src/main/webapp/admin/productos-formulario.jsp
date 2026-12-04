<%@page import="java.math.BigDecimal"%>
<%@page import="java.util.Optional"%>
<%@page import="com.ipartek.formacion.oop.pojos.Producto"%>
<%@page import="com.ipartek.formacion.bibliotecas.fabrica.Fabrica"%>
<%@page import="com.ipartek.formacion.oop.accesodatos.DaoProducto"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%
DaoProducto dao = Fabrica.fabricar("dao.producto");

if ("POST".equals(request.getMethod())) {
	String nombre = request.getParameter("nombre");
	String sPrecio = request.getParameter("precio"); 
	
	BigDecimal precio = new BigDecimal(sPrecio);
	
	Producto producto = new Producto(null, nombre, precio);
	
	dao.insertar(producto);
	
	response.sendRedirect("productos-listado.jsp");
	
	return;
}

String sId = request.getParameter("id");

Long id = sId == null ? null : Long.parseLong(sId);

Optional<Producto> p = dao.obtenerPorId(id);
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Formulario de productos</title>
</head>
<body>

	<form action="productos-formulario.jsp" method="post">
		<input name="nombre" placeholder="Nombre"
			value="<%=p.isPresent() ? p.get().getNombre() : ""%>"> <input
			name="precio" placeholder="Precio"
			value="<%=p.isPresent() ? p.get().getPrecio() : ""%>">

		<button>Guardar</button>
	</form>

</body>
</html>