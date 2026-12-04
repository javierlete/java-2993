<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Administración: Listado productos</title>
</head>
<body>

<table>
	<thead>
		<tr>
			<th>Id</th>
			<th>Nombre</th>
			<th>Precio</th>
			<th>OPCIONES</th>
		</tr>
	</thead>
	
	<tbody>
		<tr>
			<th>1</th>
			<td>PRODUCTO1</td>
			<td>1234,56€</td>
			<td>
				<a href="#">Editar</a>
				<a href="#">Borrar</a>
			</td>
		</tr>
	</tbody>
	
	<tfoot>
		<tr>
			<td colspan="3"></td>
			<td>
				<a href="#">Añadir</a>
			</td>
		</tr>
	</tfoot>
</table>

</body>
</html>