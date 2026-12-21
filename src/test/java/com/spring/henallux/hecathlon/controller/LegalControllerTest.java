package com.spring.henallux.hecathlon.controller;

import com.spring.henallux.hecathlon.TestCatalog;
import com.spring.henallux.hecathlon.configuration.MainConfiguration;
import com.spring.henallux.hecathlon.configuration.WebSecurityConfiguration;
import com.spring.henallux.hecathlon.services.ProductService;
import com.spring.henallux.hecathlon.services.SportService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LegalController.class)
@Import({WebSecurityConfiguration.class, MainConfiguration.class})
class LegalControllerTest {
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

    @ParameterizedTest
    @CsvSource({
            "/confidentialite, fr, 7. Réclamation",
            "/confidentialite, en, 7. Complaints",
            "/cookies, fr, 3. Supprimer les cookies",
            "/cookies, en, 3. Deleting cookies",
            "/conditions-generales, fr, 8. Litiges et droit applicable",
            "/conditions-generales, en, 8. Disputes and applicable law",
            "/mentions-legales, fr, 5. Responsabilité",
            "/mentions-legales, en, 5. Liability"
    })
    void legalPagesArePublicAndFullyTranslated(String url, String lang, String lastSection) throws Exception {
        mockMvc.perform(get(url).param("lang", lang))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString(lastSection)))
                .andExpect(content().string(containsString("href=\"" + url + "\"")))
                // une clé de traduction manquante s'affiche telle quelle
                .andExpect(content().string(not(containsString("legal."))));
    }
}
