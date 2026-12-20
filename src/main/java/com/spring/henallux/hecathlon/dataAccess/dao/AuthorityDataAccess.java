package com.spring.henallux.hecathlon.dataAccess.dao;

import com.spring.henallux.hecathlon.model.Authority;

public interface AuthorityDataAccess {
    Authority findByName(String name);
}
