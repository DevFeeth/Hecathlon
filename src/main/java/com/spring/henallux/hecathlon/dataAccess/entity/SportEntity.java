package com.spring.henallux.hecathlon.dataAccess.entity;

import java.io.Serializable;
import jakarta.persistence.*;

import java.util.HashMap;
import java.util.Map;

@Entity
@Table(name = "sport")
public class SportEntity implements Serializable {
    @Id
    @Column(name = "id", length = 30)
    private String id;

    @Column(name = "image")
    private String image;

    @Column(name = "position", nullable = false)
    private int position;

    @OneToMany(mappedBy = "sport", fetch = FetchType.EAGER)
    @MapKey(name = "locale")
    private Map<String, SportTranslationEntity> translations = new HashMap<>();

    public SportEntity() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    public int getPosition() { return position; }
    public void setPosition(int position) { this.position = position; }
    public Map<String, SportTranslationEntity> getTranslations() { return translations; }
    public void setTranslations(Map<String, SportTranslationEntity> translations) { this.translations = translations; }
}
