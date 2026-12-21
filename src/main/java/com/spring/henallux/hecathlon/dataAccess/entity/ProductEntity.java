package com.spring.henallux.hecathlon.dataAccess.entity;

import java.io.Serializable;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "product")
public class ProductEntity implements Serializable {
    @Id
    @Column(name = "id", length = 40)
    private String id;

    @Column(name = "brand", nullable = false, length = 60)
    private String brand;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "sport_id", nullable = false)
    private SportEntity sport;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "type_id", nullable = false)
    private ProductTypeEntity type;

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "old_price", precision = 10, scale = 2)
    private BigDecimal oldPrice;

    @Column(name = "image")
    private String image;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "product_size", joinColumns = @JoinColumn(name = "product_id"))
    @OrderColumn(name = "position")
    @Column(name = "size", nullable = false, length = 10)
    private List<String> sizes = new ArrayList<>();

    @Column(name = "position", nullable = false)
    private int position;

    @OneToMany(mappedBy = "product", fetch = FetchType.EAGER)
    @MapKey(name = "locale")
    private Map<String, ProductTranslationEntity> translations = new HashMap<>();

    public ProductEntity() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public SportEntity getSport() { return sport; }
    public void setSport(SportEntity sport) { this.sport = sport; }
    public ProductTypeEntity getType() { return type; }
    public void setType(ProductTypeEntity type) { this.type = type; }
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
    public Map<String, ProductTranslationEntity> getTranslations() { return translations; }
    public void setTranslations(Map<String, ProductTranslationEntity> translations) { this.translations = translations; }
}
