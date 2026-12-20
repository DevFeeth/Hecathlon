package com.spring.henallux.hecathlon.configuration;

import com.spring.henallux.hecathlon.constants.Constants;
import com.spring.henallux.hecathlon.model.Cart;
import com.spring.henallux.hecathlon.model.CartLine;
import com.spring.henallux.hecathlon.model.Product;
import com.spring.henallux.hecathlon.services.ProductService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.util.WebUtils;

import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Base64;
import java.util.stream.Collectors;

/**
 * Garde une copie du panier dans un cookie de 30 minutes, renouvelé à chaque page.
 * Le cookie ne contient que les articles, tailles et quantités : les prix viennent toujours de la base de données.
 */
@Component
public class CartCookieInterceptor implements HandlerInterceptor {
    public static final Duration LIFETIME = Duration.ofMinutes(30);

    private final ProductService productService;

    @Autowired
    public CartCookieInterceptor(ProductService productService) {
        this.productService = productService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        Cookie cookie = WebUtils.getCookie(request, Constants.CART_COOKIE);
        if (cookie != null && sessionCart(request) == null) {
            Cart cart = read(cookie.getValue());
            if (!cart.isEmpty()) {
                request.getSession().setAttribute(Constants.CART, cart);
            }
        }
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) {
        Cart cart = sessionCart(request);
        if (cart != null && !cart.isEmpty()) {
            addCookie(request, response, write(cart), LIFETIME);
        } else if (WebUtils.getCookie(request, Constants.CART_COOKIE) != null) {
            addCookie(request, response, "", Duration.ZERO);
        }
    }

    private static Cart sessionCart(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        return session == null ? null : (Cart) session.getAttribute(Constants.CART);
    }

    // Une ligne par article : identifiant, taille (vide si l'article n'en a pas) et quantité, séparés par des tabulations
    private static String write(Cart cart) {
        String text = cart.getLines().stream()
                .map(CartCookieInterceptor::writeLine)
                .collect(Collectors.joining("\n"));
        return Base64.getUrlEncoder().withoutPadding().encodeToString(text.getBytes(StandardCharsets.UTF_8));
    }

    private static String writeLine(CartLine line) {
        return line.getProduct().getId() + "\t" + (line.getSize() == null ? "" : line.getSize()) + "\t" + line.getQuantity();
    }

    // Le cookie peut avoir été modifié par le visiteur : tout ce qui n'est pas valide est ignoré
    private Cart read(String value) {
        Cart cart = new Cart();
        try {
            String text = new String(Base64.getUrlDecoder().decode(value), StandardCharsets.UTF_8);
            text.lines().forEach(line -> readLine(cart, line));
        } catch (IllegalArgumentException e) {
            return new Cart();
        }
        return cart;
    }

    private void readLine(Cart cart, String line) {
        String[] fields = line.split("\t", -1);
        if (fields.length != 3) {
            return;
        }
        Product product = productService.findById(fields[0]).orElse(null);
        String size = fields[1].isEmpty() ? null : fields[1];
        int quantity = Integer.parseInt(fields[2]);
        if (product == null || quantity < 1 || quantity > Cart.MAX_QUANTITY) {
            return;
        }
        boolean validSize = product.getSizes().isEmpty() ? size == null : size != null && product.getSizes().contains(size);
        if (validSize) {
            cart.add(product, size, quantity);
        }
    }

    private static void addCookie(HttpServletRequest request, HttpServletResponse response, String value, Duration maxAge) {
        ResponseCookie cookie = ResponseCookie.from(Constants.CART_COOKIE, value)
                .path(request.getContextPath().isEmpty() ? "/" : request.getContextPath()) // même chemin que la déconnexion, sinon le navigateur garde le cookie
                .maxAge(maxAge)
                .httpOnly(true)
                .secure(true)
                .sameSite("Lax")
                .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
    }
}
