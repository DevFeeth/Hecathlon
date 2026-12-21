package com.spring.henallux.hecathlon.dataAccess.repository;

import com.spring.henallux.hecathlon.dataAccess.entity.ProductEntity;
import com.spring.henallux.hecathlon.dataAccess.entity.ProductTypeEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, String> {
    @Query("select p from ProductEntity p where p.sport.id = :sportId"
            + " and (:typeId is null or p.type.id = :typeId)"
            + " and (:onSaleOnly = false or p.oldPrice > p.price)"
            + " and (:maxPrice is null or p.price <= :maxPrice)")
    Page<ProductEntity> search(@Param("sportId") String sportId, @Param("typeId") String typeId,
                               @Param("onSaleOnly") boolean onSaleOnly, @Param("maxPrice") BigDecimal maxPrice,
                               Pageable pageable);

    @Query("select p.sport.id, count(p) from ProductEntity p group by p.sport.id")
    List<Object[]> countBySport();

    @Query("select distinct t from ProductEntity p join p.type t where p.sport.id = :sportId order by t.position")
    List<ProductTypeEntity> findTypesOfSport(@Param("sportId") String sportId);
}
