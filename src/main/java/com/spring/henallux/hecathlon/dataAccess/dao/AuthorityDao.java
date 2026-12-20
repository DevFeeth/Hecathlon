package com.spring.henallux.hecathlon.dataAccess.dao;

import com.spring.henallux.hecathlon.dataAccess.entity.AuthorityEntity;
import com.spring.henallux.hecathlon.dataAccess.repository.AuthorityRepository;
import com.spring.henallux.hecathlon.dataAccess.util.AuthorityMapper;
import com.spring.henallux.hecathlon.model.Authority;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class AuthorityDao implements AuthorityDataAccess {
    private final AuthorityRepository authorityRepository;
    private final AuthorityMapper authorityMapper;

    @Autowired
    public AuthorityDao(AuthorityRepository authorityRepository, AuthorityMapper authorityMapper) {
        this.authorityRepository = authorityRepository;
        this.authorityMapper = authorityMapper;
    }

    @Override
    public Authority findByName(String name) {
        AuthorityEntity entity = authorityRepository.findByName(name);
        return entity != null ? authorityMapper.authorityEntityToAuthorityModel(entity) : null;
    }
}
