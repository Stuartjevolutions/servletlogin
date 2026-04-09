<link rel="stylesheet" href="css/styles.css">

<div class="container">

<h2>Agregar Producto</h2>

<form action="productos" method="post">

    <label>Nombre:</label><br>
    <input type="text" name="nombre" required>
    <br><br>

    <label>Precio:</label><br>
    <input type="number" step="0.01" name="precio" required>
    <br><br>

    <input type="submit" value="Guardar">

</form>

<br>
<a href="productos">? Volver</a>

</div>