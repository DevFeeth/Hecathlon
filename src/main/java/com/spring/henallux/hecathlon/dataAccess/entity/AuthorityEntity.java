package com.spring.henallux.hecathlon.dataAccess.entity;

import java.io.Serializable;
import jakarta.persistence.*;

@Entity
@Table(name = "authority")
public class AuthorityEntity implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name")
    private String name;

    public AuthorityEntity() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
