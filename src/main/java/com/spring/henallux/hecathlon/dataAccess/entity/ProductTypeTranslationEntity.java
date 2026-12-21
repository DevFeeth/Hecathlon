package com.spring.henallux.hecathlon.dataAccess.entity;

import java.io.Serializable;
import jakarta.persistence.*;

@Entity
@Table(name = "product_type_translation", uniqueConstraints = @UniqueConstraint(columnNames = {"type_id", "locale"}))
public class ProductTypeTranslationEntity implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "type_id", nullable = false)
    private ProductTypeEntity type;

    @Column(name = "locale", nullable = false, length = 2)
    private String locale;

    @Column(name = "name", nullable = false, length = 60)
    private String name;

    public ProductTypeTranslationEntity() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public ProductTypeEntity getType() { return type; }
    public void setType(ProductTypeEntity type) { this.type = type; }
    public String getLocale() { return locale; }
    public void setLocale(String locale) { this.locale = locale; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
