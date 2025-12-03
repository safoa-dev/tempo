package com.example.soukify.data.models;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Shop Model - Firebase POJO for shop data
 * Used for Firestore serialization and follows MVVM pattern
 */
public class ShopModel {
    private String shopId;
    private String name;
    private String category;
    private double rating;
    private int reviews;
    private String location;
    private String imageUrl;
    private boolean favorite;
    private boolean liked;
    private int likesCount;
    private boolean hasProducts;
    private String searchableName;
    private String createdAt;
    private String phone;
    private String email;
    private String address;
    private String userId;
    private String regionId;
    private String cityId;
    private boolean hasPromotion;
    private int searchCount;

    // 🌟 NOUVEAU : Map pour stocker les évaluations par utilisateur
    // Clé = userId, Valeur = note (0.0 à 5.0)
    private Map<String, Float> userRatings;

    // Date formatter for consistent date format
    private static final String DATE_FORMAT = "dd/MM/yyyy HH:mm";

    // Default constructor required for Firestore
    public ShopModel() {
        this.favorite = false;
        this.liked = false;
        this.likesCount = 0;
        this.hasProducts = false;
        this.rating = 0.0;
        this.reviews = 0;
        this.userRatings = new HashMap<>(); // 🌟 Initialiser la Map
    }

    public ShopModel(String name, String category, String location, String imageUrl) {
        this.name = name;
        this.category = category;
        this.location = location;
        this.imageUrl = imageUrl;
        this.rating = 0.0;
        this.reviews = 0;
        this.favorite = false;
        this.liked = false;
        this.likesCount = 0;
        this.hasProducts = false;
        this.searchableName = name.toLowerCase();
        this.createdAt = formatCurrentDate();
        this.userRatings = new HashMap<>(); // 🌟
    }

    public ShopModel(String userId, String name, String category, String phone, String email, String address, String location, String imageUrl, String regionId, String cityId) {
        this.userId = userId;
        this.name = name;
        this.category = category;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.location = location;
        this.imageUrl = imageUrl;
        this.regionId = regionId;
        this.cityId = cityId;
        this.rating = 0.0;
        this.reviews = 0;
        this.favorite = false;
        this.liked = false;
        this.likesCount = 0;
        this.hasProducts = false;
        this.searchableName = name.toLowerCase();
        this.createdAt = new SimpleDateFormat(DATE_FORMAT, Locale.getDefault()).format(new Date());
        this.userRatings = new HashMap<>(); // 🌟
    }

    public ShopModel(String shopId, String userId, String name, String category, String phone, String email, String address, String location, String imageUrl, String regionId, String cityId) {
        this.shopId = shopId;
        this.userId = userId;
        this.name = name;
        this.category = category;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.location = location;
        this.imageUrl = imageUrl;
        this.regionId = regionId;
        this.cityId = cityId;
        this.rating = 0.0;
        this.reviews = 0;
        this.favorite = false;
        this.liked = false;
        this.likesCount = 0;
        this.hasProducts = false;
        this.searchableName = name.toLowerCase();
        this.createdAt = new SimpleDateFormat(DATE_FORMAT, Locale.getDefault()).format(new Date());
        this.userRatings = new HashMap<>(); // 🌟
    }

    // Helper method to format current date consistently
    private String formatCurrentDate() {
        SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT, Locale.getDefault());
        return sdf.format(new Date());
    }

    // 🌟 NOUVEAU : Getter et Setter pour userRatings
    public Map<String, Float> getUserRatings() {
        if (userRatings == null) {
            userRatings = new HashMap<>();
        }
        return userRatings;
    }

    public void setUserRatings(Map<String, Float> userRatings) {
        this.userRatings = userRatings;
    }

    // 🌟 NOUVEAU : Méthode pour calculer la moyenne des évaluations
    public void calculateAverageRating() {
        if (userRatings == null || userRatings.isEmpty()) {
            this.rating = 0.0;
            this.reviews = 0;
            return;
        }

        float sum = 0;
        for (Float value : userRatings.values()) {
            sum += value;
        }

        this.reviews = userRatings.size();
        this.rating = Math.round((sum / reviews) * 10.0) / 10.0; // Arrondi à 1 décimale
    }

    // 🌟 NOUVEAU : Vérifier si un utilisateur a déjà évalué
    public boolean hasUserRated(String userId) {
        return userRatings != null && userRatings.containsKey(userId);
    }

    // 🌟 NOUVEAU : Obtenir la note d'un utilisateur
    public float getUserRating(String userId) {
        if (userRatings != null && userRatings.containsKey(userId)) {
            return userRatings.get(userId);
        }
        return 0f;
    }

    // Getters and Setters
    public String getShopId() {
        return shopId;
    }

    public void setShopId(String shopId) {
        this.shopId = shopId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
        this.searchableName = name.toLowerCase();
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public int getReviews() {
        return reviews;
    }

    public void setReviews(int reviews) {
        this.reviews = reviews;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public boolean isFavorite() {
        return favorite;
    }

    public void setFavorite(boolean favorite) {
        this.favorite = favorite;
    }

    public boolean isLiked() {
        return liked;
    }

    public void setLiked(boolean liked) {
        this.liked = liked;
    }

    public int getLikesCount() {
        return likesCount;
    }

    public void setLikesCount(int likesCount) {
        this.likesCount = likesCount;
    }

    public boolean isHasProducts() {
        return hasProducts;
    }

    public void setHasProducts(boolean hasProducts) {
        this.hasProducts = hasProducts;
    }

    public String getSearchableName() {
        return searchableName;
    }

    public void setSearchableName(String searchableName) {
        this.searchableName = searchableName;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getRegionId() {
        return regionId;
    }

    public void setRegionId(String regionId) {
        this.regionId = regionId;
    }

    public String getCityId() {
        return cityId;
    }

    public void setCityId(String cityId) {
        this.cityId = cityId;
    }

    public boolean isHasPromotion() {
        return hasPromotion;
    }

    public void setHasPromotion(boolean hasPromotion) {
        this.hasPromotion = hasPromotion;
    }

    public int getSearchCount() {
        return searchCount;
    }

    public void setSearchCount(int searchCount) {
        this.searchCount = searchCount;
    }

    private List<String> likedByUserIds = new ArrayList<>();

    public List<String> getLikedByUserIds() {
        return likedByUserIds;
    }

    public void setLikedByUserIds(List<String> likedByUserIds) {
        this.likedByUserIds = likedByUserIds;
    }

    private boolean hasLivraison;

    public boolean hasLivraison() {
        return hasLivraison;
    }

    public void setHasLivraison(boolean hasLivraison) {
        this.hasLivraison = hasLivraison;
    }

    private String searchableText;

    public String getSearchableText() {
        return searchableText;
    }

    public void setSearchableText(String searchableText) {
        this.searchableText = searchableText;
    }

    public void generateSearchableText() {
        StringBuilder sb = new StringBuilder();

        if (name != null) sb.append(name.toLowerCase()).append(" ");
        if (category != null) sb.append(category.toLowerCase()).append(" ");
        if (location != null) sb.append(location.toLowerCase()).append(" ");
        if (address != null) sb.append(address.toLowerCase()).append(" ");
        if (email != null) sb.append(email.toLowerCase()).append(" ");

        this.searchableText = sb.toString().trim();
    }
}
