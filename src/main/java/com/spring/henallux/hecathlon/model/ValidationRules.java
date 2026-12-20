package com.spring.henallux.hecathlon.model;

import org.owasp.html.HtmlPolicyBuilder;
import org.owasp.html.PolicyFactory;
import org.springframework.web.util.HtmlUtils;

import java.util.List;

public final class ValidationRules {
    public static final String PHONE = "^[0-9]{9,15}$";
    public static final String POSTAL_CODE = "^[0-9]{4,5}$";
    public static final String EMAIL = "^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$";
    public static final String PASSWORD = "^(?=.*[A-Z])(?=.*[0-9]).*$";
    public static final List<String> COUNTRIES = List.of("Belgique", "France", "Luxembourg");

    private static final PolicyFactory NO_HTML = new HtmlPolicyBuilder().toFactory();

    private ValidationRules() {}

    public static String withoutSeparators(String phone) {
        return phone == null ? null : phone.replaceAll("[\\s./()-]", "");
    }

    public static String sanitize(String input) {
        return input == null ? null : HtmlUtils.htmlUnescape(NO_HTML.sanitize(input)).trim();
    }
}
