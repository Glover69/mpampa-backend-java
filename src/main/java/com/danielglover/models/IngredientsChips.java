package com.danielglover.models;

public class IngredientsChips{
    private String ingredient;
    private String image;

    // Constructors
    public IngredientsChips() {}

    public IngredientsChips(String ingredient, String image) {
        this.ingredient = ingredient;
        this.image = image;
    }

    // Getters and setters
    public String getIngredient() {
        return ingredient;
    }

    public void setIngredient(String ingredient) {
        this.ingredient = ingredient;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}