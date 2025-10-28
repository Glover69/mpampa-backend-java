package com.danielglover.entities;

import com.danielglover.models.IngredientsChips;
import com.danielglover.models.Variations;
import com.danielglover.models.productStatus;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "products")


public class Product {

    @Id
    private String _id;

    private String productID;
    private String productImage;
    private productStatus productStatus;
    private List<String> subImages;
    private String productName;
    private String ingredients;
    private List<IngredientsChips> ingredientsChips;
    private List<String> preparation;
    private double productPrice;
    private boolean hasSizes;
    private List<Variations> variations;
    private List<String> type;
    private double averageReviewRating;
    private int reviewsCount;
    private double reviewsTotalValue;
    private int totalStock;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


    public String getProductID() {
        return productID;
    }

    public void setProductID(String productId) {
        this.productID = productId;
    }

    public String getProductImage() {
        return productImage;
    }

    public void setProductImage(String productImage) {
        this.productImage = productImage;
    }

    public productStatus getProductStatus() {
        return productStatus;
    }

    public void setProductStatus(productStatus productStatus) {
        this.productStatus = productStatus;
    }

    public List<String> getSubImages() {
        return subImages;
    }

    public void setSubImages(List<String> subImages) {
        this.subImages = subImages;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getIngredients() {
        return ingredients;
    }

    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }

    public List<IngredientsChips> getIngredientsChips() {
        return ingredientsChips;
    }

    public void setIngredientsChips(List<IngredientsChips> ingredientsChips) {
        this.ingredientsChips = ingredientsChips;
    }

    public List<String> getPreparation() {
        return preparation;
    }

    public void setPreparation(List<String> preparation) {
        this.preparation = preparation;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    public boolean isHasSizes() {
        return hasSizes;
    }

    public void setHasSizes(boolean hasSizes) {
        this.hasSizes = hasSizes;
    }

    public List<Variations> getVariations() {
        return variations;
    }

    public void setVariations(List<Variations> variations) {
        this.variations = variations;
    }

    public List<String> getType() {
        return type;
    }

    public void setType(List<String> type) {
        this.type = type;
    }

    public double getAverageReviewRating() {
        return averageReviewRating;
    }

    public void setAverageReviewRating(double averageReviewRating) {
        this.averageReviewRating = averageReviewRating;
    }

    public int getReviewsCount() {
        return reviewsCount;
    }

    public void setReviewsCount(int reviewsCount) {
        this.reviewsCount = reviewsCount;
    }

    public double getReviewsTotalValue() {
        return reviewsTotalValue;
    }

    public void setReviewsTotalValue(double reviewsTotalValue) {
        this.reviewsTotalValue = reviewsTotalValue;
    }

    public int getTotalStock() {
        return totalStock;
    }

    public void setTotalStock(int totalStock) {
        this.totalStock = totalStock;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}