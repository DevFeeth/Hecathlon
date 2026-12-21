package com.spring.henallux.hecathlon.dataAccess.entity;

import java.io.Serializable;
import jakarta.persistence.*;

@Entity
@Table(name = "product_translation", uniqueConstraints = @UniqueConstraint(columnNames = {"product_id", "locale"}))
public class ProductTranslationEntity implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private ProductEntity product;

    @Column(name = "locale", nullable = false, length = 2)
    private String locale;

    @Column(name = "name", nullable = false, length = 120)
    private String name;

    @Column(name = "short_description", length = 120)
    private String description;

    @Column(name = "description", length = 1000)
    private String longDescription;

    public ProductTranslationEntity() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public ProductEntity getProduct() { return product; }
    public void setProduct(ProductEntity product) { this.product = product; }
    public String getLocale() { return locale; }
    public void setLocale(String locale) { this.locale = locale; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getLongDescription() { return longDescription; }
    public void setLongDescription(String longDescription) { this.longDescription = longDescription; }
}
