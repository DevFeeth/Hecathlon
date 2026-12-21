package com.spring.henallux.hecathlon.dataAccess.dao;

import com.spring.henallux.hecathlon.dataAccess.repository.ProductRepository;
import com.spring.henallux.hecathlon.dataAccess.util.CatalogMapper;
import com.spring.henallux.hecathlon.model.Product;
import com.spring.henallux.hecathlon.model.ProductType;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class ProductDao implements ProductDataAccess {
    private final ProductRepository productRepository;
    private final CatalogMapper catalogMapper;

    @Autowired
    public ProductDao(ProductRepository productRepository, CatalogMapper catalogMapper) {
        this.productRepository = productRepository;
        this.catalogMapper = catalogMapper;
    }

    @Override
    public Product findById(String id) {
        return productRepository.findById(id).map(catalogMapper::productEntityToProductModel).orElse(null);
    }

    @Override
    public Page<Product> search(String sportId, String typeId, boolean onSaleOnly, BigDecimal maxPrice, Pageable pageable) {
        return productRepository.search(sportId, typeId, onSaleOnly, maxPrice, pageable).map(catalogMapper::productEntityToProductModel);
    }

    @Override
    public Map<String, Long> countBySport() {
        return productRepository.countBySport().stream()
                .collect(Collectors.toMap(row -> (String) row[0], row -> (Long) row[1]));
    }

    @Override
    public List<ProductType> findTypesOfSport(String sportId) {
        return productRepository.findTypesOfSport(sportId).stream()
                .map(catalogMapper::productTypeEntityToProductTypeModel)
                .toList();
    }
}
