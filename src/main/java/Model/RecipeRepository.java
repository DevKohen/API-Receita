package Model;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class RecipeRepository {

	private static final String NODE_BACKEND_URL = "https://dummyjson.com/recipes";

	public static List<Recipe> fetchRecipeFromBackend() {
		List<Recipe> receita = new ArrayList();
		try {
			HttpClient client = HttpClient.newHttpClient();
			HttpRequest request = HttpRequest.newBuilder().uri(new URI(NODE_BACKEND_URL)).GET().build();

			HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

			if (response.statusCode() == 200) {
				String json = response.body();
				ObjectMapper mapper = new ObjectMapper();

				RecipeResponse rr = mapper.readValue(json,RecipeResponse.class);
				receita = rr.getRecipes();
			} else {
				System.out.println("Erro ao buscar Receitas: " + response.statusCode());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return receita;
	}

	public static Recipe getPratoByRecipeId(int id) {

		Recipe prato = null;

		try {
			HttpClient client = HttpClient.newHttpClient();
			HttpRequest request = HttpRequest.newBuilder().uri(new URI(NODE_BACKEND_URL + "/" + id)).GET().build();

			HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

			if (response.statusCode() == 200) {
				String json = response.body();
				ObjectMapper mapper = new ObjectMapper();

				prato = mapper.readValue(json,Recipe.class);
			} else {
				System.out.println("Erro ao buscar o prato " + response.statusCode());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return prato;
	}

}