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

@WebServlet("/detail")
public class RecipeDetailServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int id = Integer.parseInt(request.getParameter("id"));
		Recipe receitas = RecipeRepository.getPratoByRecipeId(id);


		request.setAttribute("receitas", receitas);
		request.getRequestDispatcher("recipeDetail.jsp").forward(request, response);

	}

}
