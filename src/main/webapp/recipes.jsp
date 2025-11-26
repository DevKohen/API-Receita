<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="Model.Recipe" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Preparando - Receitas Deliciosas</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
	<header>
		<h1>
			<a href="recipe" class="logo-link"> Receita </a>
		</h1>
	</header>

<section class="search-bar">
    <form method="get" action="recipe">
        <input type="text" name="name" placeholder="🔍 Buscar por Nome...">
        <button type="submit">Procurar</button>
    </form>
</section>

<section id="receitas-container">
<%
    List<Recipe> receita = (List<Recipe>) request.getAttribute("receitas");

    if (receita != null && !receita.isEmpty()) {
        for (Recipe r : receita){
%>
    <div class="receita-card">
        <a href="detail?id=<%=r.getId()%>">
            <img src="<%=r.getImage()%>" alt="<%=r.getName()%>">
        </a>
        <div class="receita-info">
            <h2><%=r.getName()%></h2>
        </div>
    </div>
<%
        }
    } else {
%>
    <p>Nenhuma receita encontrada</p>
<%
    }
%>
</section>
</body>
</html>
