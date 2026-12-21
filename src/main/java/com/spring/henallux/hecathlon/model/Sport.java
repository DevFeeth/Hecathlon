package com.spring.henallux.hecathlon.model;

import java.util.HashMap;
import java.util.Map;

public class Sport {
    private String id;
    private Map<String, Translation> translations = new HashMap<>();
    private String image;
    private int position;

    public String getName(String language) { return Translation.find(translations, language).getName(); }
    public String getDescription(String language) { return Translation.find(translations, language).getDescription(); }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Map<String, Translation> getTranslations() { return translations; }
    public void setTranslations(Map<String, Translation> translations) { this.translations = translations; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    public int getPosition() { return position; }
    public void setPosition(int position) { this.position = position; }
}
