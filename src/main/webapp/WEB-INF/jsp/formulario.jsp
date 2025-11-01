<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Formulario - JSP</title>
</head>
<body>
  <h2>Formulario (GET)</h2>
  <form action="procesar-get" method="get">
    <label>Nombre: <input type="text" name="nombre" required></label>
    <button type="submit">Enviar (GET)</button>
  </form>

  <h2>Formulario (POST)</h2>
  <form action="procesar" method="post">
    <label>Nombre: <input type="text" name="nombre" required></label><br>
    <label>Edad: <input type="number" name="edad"></label><br>
    <button type="submit">Enviar (POST)</button>
  </form>
</body>
</html>
