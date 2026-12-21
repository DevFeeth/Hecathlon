package com.spring.henallux.hecathlon.model;

import com.spring.henallux.hecathlon.TestCatalog;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ProductTest {
    private static Product product(String price, String oldPrice) {
        return TestCatalog.product("id", "name", "running", TestCatalog.SHOES, price, oldPrice);
    }

    @Test
    void discountIsRoundedToNearestPercent() {
        assertEquals(18, product("89.99", "109.99").getDiscountPercent());
        assertEquals(17, product("24.99", "29.99").getDiscountPercent());
        assertEquals(20, product("79.99", "99.99").getDiscountPercent());
    }

    @Test
    void noDiscountWithoutHigherOldPrice() {
        assertEquals(0, product("59.99", null).getDiscountPercent());
        assertEquals(0, product("59.99", "59.99").getDiscountPercent());
    }

    @Test
    void nameFollowsTheLanguageAndFallsBackToFrench() {
        assertEquals("Shoes", TestCatalog.SHOES.getName("en"));
        assertEquals("Chaussures", TestCatalog.SHOES.getName("de"));
        assertEquals("Chaussures running homme Pace 500", TestCatalog.pace500().getName("en"));
    }

    @Test
    void referenceIsTheUpperCaseId() {
        assertEquals("PACE-500", TestCatalog.pace500().getReference());
    }
}
