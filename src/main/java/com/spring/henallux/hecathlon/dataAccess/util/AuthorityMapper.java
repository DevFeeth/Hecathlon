package com.spring.henallux.hecathlon.dataAccess.util;

import com.spring.henallux.hecathlon.dataAccess.entity.AuthorityEntity;
import com.spring.henallux.hecathlon.model.Authority;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.security.core.GrantedAuthority;

@Mapper(componentModel = "spring")
public interface AuthorityMapper {
    @Mapping(source = "name", target = "name")
    Authority authorityEntityToAuthorityModel(AuthorityEntity authorityEntity);

    @Mapping(source = "name", target = "name")
    AuthorityEntity authorityModelToAuthorityEntity(Authority authority);

    default AuthorityEntity grantedAuthorityToAuthorityEntity(GrantedAuthority authority) {
        return authorityModelToAuthorityEntity((Authority) authority);
    }

}
