<%@ page import="java.util.*, com.mycompany.cyberstore.model.Producto" %>
<link rel="stylesheet" href="css/styles.css">

<div class="container">

<h2>Lista de Productos</h2>

<a href="agregarProducto.jsp">? Agregar Producto</a>
<br><br>

<table>
<tr>
    <th>ID</th>
    <th>Nombre</th>
    <th>Precio</th>
    <th>Acción</th>
</tr>

<%
List<Producto> lista = (List<Producto>) request.getAttribute("productos");

if (lista != null) {
    for(Producto p : lista){
%>
<tr>
    <td><%= p.getId() %></td>
    <td><%= p.getNombre() %></td>
    <td>$<%= p.getPrecio() %></td>
    <td>
        <a href="productos?accion=eliminar&id=<%=p.getId()%>">Eliminar</a>
    </td>
</tr>
<%
    }
}
%>

</table>

<br>
<a href="panel.jsp">? Volver</a>

</div>