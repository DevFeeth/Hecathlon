package com.spring.henallux.hecathlon.model;

import java.io.Serializable;
import java.util.Map;

public class Translation implements Serializable {
    public static final String DEFAULT_LANGUAGE = "fr";

    private String name;
    private String description;
    private String longDescription;

    public static Translation find(Map<String, Translation> translations, String language) {
        Translation defaultTranslation = translations.getOrDefault(DEFAULT_LANGUAGE, new Translation());
        return translations.getOrDefault(language, defaultTranslation);
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getLongDescription() { return longDescription; }
    public void setLongDescription(String longDescription) { this.longDescription = longDescription; }
}
