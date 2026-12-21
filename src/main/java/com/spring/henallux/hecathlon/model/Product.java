package com.spring.henallux.hecathlon.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Product implements Serializable {
    private String id;
    private Map<String, Translation> translations = new HashMap<>();
    private String brand;
    private String sportId;
    private ProductType type;
    private BigDecimal price;
    private BigDecimal oldPrice;
    private String image;
    private List<String> sizes = new ArrayList<>();
    private int position;

    public int getDiscountPercent() {
        if (oldPrice == null || oldPrice.compareTo(price) <= 0) {
            return 0;
        }
        return oldPrice.subtract(price)
                .multiply(BigDecimal.valueOf(100))
                .divide(oldPrice, 0, RoundingMode.HALF_UP)
                .intValue();
    }

    public String getName(String language) { return Translation.find(translations, language).getName(); }
    public String getDescription(String language) { return Translation.find(translations, language).getDescription(); }
    public String getLongDescription(String language) { return Translation.find(translations, language).getLongDescription(); }

    public String getReference() { return id.toUpperCase(); }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Map<String, Translation> getTranslations() { return translations; }
    public void setTranslations(Map<String, Translation> translations) { this.translations = translations; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getSportId() { return sportId; }
    public void setSportId(String sportId) { this.sportId = sportId; }
    public ProductType getType() { return type; }
    public void setType(ProductType type) { this.type = type; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public BigDecimal getOldPrice() { return oldPrice; }
    public void setOldPrice(BigDecimal oldPrice) { this.oldPrice = oldPrice; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    public List<String> getSizes() { return sizes; }
    public void setSizes(List<String> sizes) { this.sizes = sizes; }
    public int getPosition() { return position; }
    public void setPosition(int position) { this.position = position; }
}
