package Model;

import java.util.List;

public class Recipe {

	private int id;
	private String name;
	private List<String> ingredients;
	private List<String> instructions;
	private int prepTimeMinutes;
	private int cookTimeMinutes;
	private int servings;
	private String difficulty;
	private String cuisine;
	private int caloriesPerServing;
	private List<String> tags;
	private String userId;
	private String image;
	private double rating;
	private int reviewCount;
	private List<String> mealType;
	
	public Recipe() {
		
	}

	public Recipe(int id, String name, List<String> ingredients, List<String> instructions, int prepTimeMinutes,
			int cookTimeMinutes, int servings, String difficulty, String cuisine, int caloriesPerServing,
			List<String> tags, String userId, String image, double rating, int reviewCount, List<String> mealType) {
		super();
		this.id = id;
		this.name = name;
		this.ingredients = ingredients;
		this.instructions = instructions;
		this.prepTimeMinutes = prepTimeMinutes;
		this.cookTimeMinutes = cookTimeMinutes;
		this.servings = servings;
		this.difficulty = difficulty;
		this.cuisine = cuisine;
		this.caloriesPerServing = caloriesPerServing;
		this.tags = tags;
		this.userId = userId;
		this.image = image;
		this.rating = rating;
		this.reviewCount = reviewCount;
		this.mealType = mealType;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<String> getIngredients() {
		return ingredients;
	}

	public void setIngredients(List<String> ingredients) {
		this.ingredients = ingredients;
	}

	public List<String> getInstructions() {
		return instructions;
	}

	public void setInstructions(List<String> instructions) {
		this.instructions = instructions;
	}

	public int getPrepTimeMinutes() {
		return prepTimeMinutes;
	}

	public void setPrepTimeMinutes(int prepTimeMinutes) {
		this.prepTimeMinutes = prepTimeMinutes;
	}

	public int getCookTimeMinutes() {
		return cookTimeMinutes;
	}

	public void setCookTimeMinutes(int cookTimeMinutes) {
		this.cookTimeMinutes = cookTimeMinutes;
	}

	public int getServings() {
		return servings;
	}

	public void setServings(int servings) {
		this.servings = servings;
	}

	public String getDifficulty() {
		return difficulty;
	}

	public void setDifficulty(String difficulty) {
		this.difficulty = difficulty;
	}

	public String getCuisine() {
		return cuisine;
	}

	public void setCuisine(String cuisine) {
		this.cuisine = cuisine;
	}

	public int getCaloriesPerServing() {
		return caloriesPerServing;
	}

	public void setCaloriesPerServing(int caloriesPerServing) {
		this.caloriesPerServing = caloriesPerServing;
	}

	public List<String> getTags() {
		return tags;
	}

	public void setTags(List<String> tags) {
		this.tags = tags;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public double getRating() {
		return rating;
	}

	public void setRating(double rating) {
		this.rating = rating;
	}

	public int getReviewCount() {
		return reviewCount;
	}

	public void setReviewCount(int reviewCount) {
		this.reviewCount = reviewCount;
	}

	public List<String> getMealType() {
		return mealType;
	}

	public void setMealType(List<String> mealType) {
		this.mealType = mealType;
	}
	
	
	
}
	