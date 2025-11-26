package Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import Model.Recipe;
import Model.RecipeRepository;

@WebServlet("/recipe")
public class RecipeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		List<Recipe> receita = RecipeRepository.fetchRecipeFromBackend();
		
		
		String filtrotitulo = request.getParameter("name");


		if (filtrotitulo != null && !filtrotitulo.trim().isEmpty()) {
			String search = filtrotitulo.toLowerCase();
			receita.removeIf(g -> !g.getName().toLowerCase().contains(search));
		}
		
		
		request.setAttribute("receitas", receita);
		request.getRequestDispatcher("recipes.jsp").forward(request, response);
		
	}
}