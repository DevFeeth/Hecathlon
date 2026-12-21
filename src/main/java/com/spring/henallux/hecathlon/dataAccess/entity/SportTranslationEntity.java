package com.spring.henallux.hecathlon.dataAccess.entity;

import java.io.Serializable;
import jakarta.persistence.*;

@Entity
@Table(name = "sport_translation", uniqueConstraints = @UniqueConstraint(columnNames = {"sport_id", "locale"}))
public class SportTranslationEntity implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "sport_id", nullable = false)
    private SportEntity sport;

    @Column(name = "locale", nullable = false, length = 2)
    private String locale;

    @Column(name = "name", nullable = false, length = 60)
    private String name;

    @Column(name = "description", length = 500)
    private String description;

    public SportTranslationEntity() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public SportEntity getSport() { return sport; }
    public void setSport(SportEntity sport) { this.sport = sport; }
    public String getLocale() { return locale; }
    public void setLocale(String locale) { this.locale = locale; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
