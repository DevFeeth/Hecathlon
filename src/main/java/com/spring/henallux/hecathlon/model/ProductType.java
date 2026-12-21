package com.spring.henallux.hecathlon.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class ProductType implements Serializable {
    private String id;
    private Map<String, Translation> translations = new HashMap<>();
    private int position;

    public String getName(String language) { return Translation.find(translations, language).getName(); }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Map<String, Translation> getTranslations() { return translations; }
    public void setTranslations(Map<String, Translation> translations) { this.translations = translations; }
    public int getPosition() { return position; }
    public void setPosition(int position) { this.position = position; }
}
