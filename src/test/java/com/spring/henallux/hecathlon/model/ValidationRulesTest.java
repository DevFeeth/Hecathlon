package com.spring.henallux.hecathlon.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ValidationRulesTest {
    @Test
    void sanitizeRemovesHtmlAndScripts() {
        assertThat(ValidationRules.sanitize("<script>alert(1)</script>Camille")).isEqualTo("Camille");
        assertThat(ValidationRules.sanitize("<b onclick=\"x()\">Martin</b>")).isEqualTo("Martin");
    }

    @Test
    void sanitizeKeepsNormalText() {
        assertThat(ValidationRules.sanitize("  Rue de l'Église 12 & Fils  ")).isEqualTo("Rue de l'Église 12 & Fils");
        assertThat(ValidationRules.sanitize(null)).isNull();
    }

    @Test
    void formsSanitizeFreeTextFields() {
        RegistrationForm form = new RegistrationForm();

        form.setFirstName("<img src=x onerror=alert(1)>Lucas");
        form.setEmail(" <b>Lucas@Example.com</b> ");

        assertThat(form.getFirstName()).isEqualTo("Lucas");
        assertThat(form.getEmail()).isEqualTo("lucas@example.com");
    }
}
