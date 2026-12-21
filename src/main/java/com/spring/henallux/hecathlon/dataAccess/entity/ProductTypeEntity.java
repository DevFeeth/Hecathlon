package com.spring.henallux.hecathlon.dataAccess.entity;

import java.io.Serializable;
import jakarta.persistence.*;

import java.util.HashMap;
import java.util.Map;

@Entity
@Table(name = "product_type")
public class ProductTypeEntity implements Serializable {
    @Id
    @Column(name = "id", length = 30)
    private String id;

    @Column(name = "position", nullable = false)
    private int position;

    @OneToMany(mappedBy = "type", fetch = FetchType.EAGER)
    @MapKey(name = "locale")
    private Map<String, ProductTypeTranslationEntity> translations = new HashMap<>();

    public ProductTypeEntity() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public int getPosition() { return position; }
    public void setPosition(int position) { this.position = position; }
    public Map<String, ProductTypeTranslationEntity> getTranslations() { return translations; }
    public void setTranslations(Map<String, ProductTypeTranslationEntity> translations) { this.translations = translations; }
}
