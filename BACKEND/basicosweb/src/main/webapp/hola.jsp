<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Hola</title>
</head>
<body>

<form action="">
	<input name="nombre" placeholder="Nombre">
</form>

<p>Hola <%= request.getParameter("nombre") %></p>

</body>
</html>