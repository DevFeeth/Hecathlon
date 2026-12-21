package com.spring.henallux.hecathlon.controller;

import com.spring.henallux.hecathlon.TestCatalog;
import com.spring.henallux.hecathlon.configuration.MainConfiguration;
import com.spring.henallux.hecathlon.configuration.WebSecurityConfiguration;
import com.spring.henallux.hecathlon.services.ProductService;
import com.spring.henallux.hecathlon.services.SportService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest({HomeController.class, AboutController.class})
@Import({WebSecurityConfiguration.class, MainConfiguration.class})
class HomeControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService productService;

    @MockitoBean
    private SportService sportService;

    @BeforeEach
    void setUp() {
        when(sportService.getSports()).thenReturn(TestCatalog.sports());
    }

    @Test
    void homePageShowsSportsFromTheDatabase() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Course à pied")))
                .andExpect(content().string(containsString("Cyclisme")));
    }

    @Test
    void pagesSendSecurityHeaders() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(header().string("Content-Security-Policy", containsString("script-src 'self'")))
                .andExpect(header().string("X-Frame-Options", "SAMEORIGIN"))
                .andExpect(content().string(containsString("/js/autosubmit.js")));
    }

    @Test
    void sportNamesFollowTheLanguage() throws Exception {
        mockMvc.perform(get("/").param("lang", "en"))
                .andExpect(content().string(containsString("Running")))
                .andExpect(content().string(containsString("Cycling")));
    }

    @Test
    void everyPageLinksLoginSignUpAboutCatalogueAndCart() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(content().string(containsString("href=\"/login\"")))
                .andExpect(content().string(containsString("href=\"/a-propos\"")))
                .andExpect(content().string(containsString("href=\"/sports\"")))
                .andExpect(content().string(containsString("href=\"/panier\"")))
                .andExpect(content().string(containsString("lang=en")));
    }

    @Test
    void aboutPageIsPublic() throws Exception {
        mockMvc.perform(get("/a-propos"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Notre histoire")));
    }
}
