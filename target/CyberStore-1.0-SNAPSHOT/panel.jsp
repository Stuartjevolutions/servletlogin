<link rel="stylesheet" href="css/styles.css">

<div class="container">

<h1>CyberStore</h1>

<h3>Bienvenido: <%= session.getAttribute("usuario") %></h3>

<hr>

<ul>
    <li><a href="productos">Gestionar Productos</a></li>
    <li><a href="logout">Cerrar sesión</a></li>
</ul>

</div>