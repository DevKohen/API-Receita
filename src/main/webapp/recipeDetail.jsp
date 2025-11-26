<%@ page language="java" contentType="text/html;charset=UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="Model.Recipe"%>
<!DOCTYPE html>
<html>
<head>
<title>Detalhes da Receita</title>
<link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
	<header>
		<h1>
			<a href="recipe" class="logo-link"> Receita </a>
		</h1>
	</header>

	<%
	Recipe receita = (Recipe) request.getAttribute("receitas");
	%>

	<div class="receita-detalhes">
		<div class="image-box">
			<img src="<%=receita.getImage()%>" alt="Capa da receita">
		</div>

		<div class="info">
			<h1><%=receita.getName()%></h1>

<div class="ingredientes">
    <strong>Ingredientes:</strong>
    <ul>
        <%
        for (String ing : receita.getIngredients()) {
        %>
        <li><%=ing%></li>
        <%
        }
        %>
    </ul>
</div>

<div class="modo-preparo">
    <strong>Modo de Preparo:</strong>
    <ol>
        <%
        for (String step : receita.getInstructions()) {
        %>
        <li><%=step%></li>
        <%
        }
        %>
    </ol>
</div>
			<p class="temparo">
				<strong>Tempo de Preparo (minutos):</strong>
				<%=receita.getPrepTimeMinutes()%>
			</p>

			<p class="tempo-cozinhando">
				<strong>Tempo de Cozimento (minutos):</strong>
				<%=receita.getCookTimeMinutes()%>
			</p>

			<p class="serve">
				<strong>Porções:</strong>
				<%=receita.getServings()%>
			</p>

			<p class="dificuldade">
				<strong>Dificuldade:</strong>
				<%=receita.getDifficulty()%>
			</p>

			<p class="regiao">
				<strong>Culinária:</strong>
				<%=receita.getCuisine()%>
			</p>

			<p class="calorias-fatias">
				<strong>Calorias por Porção:</strong>
				<%=receita.getCaloriesPerServing()%>
			</p>

			<p class="tags">
				<strong>Tags:</strong>
				<%=receita.getTags()%>
			</p>

			<p class="avaliacao">
				<strong>Avaliação:</strong>
				<%=receita.getRating()%>
			</p>

			<p class="tipo-ref">
				<strong>Tipo de Refeição:</strong>
				<%=receita.getMealType()%>
			</p>

			<a href="recipe" class="back-btn">⬅ Voltar</a>
		</div>

	</div>
</body>
</html>