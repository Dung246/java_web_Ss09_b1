package com.example.java_web_ss09_b1.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/cart")
public class CartController {

    // Lấy car
    private Map<String, Integer> getCart(HttpSession session) {
        Map<String, Integer> cart = (Map<String, Integer>) session.getAttribute("cart");

        if (cart == null) {
            cart = new HashMap<>();
            session.setAttribute("cart", cart);
        }

        return cart;
    }

    // Thêm sản phẩm vào giỏ
    @GetMapping("/add")
    public String addToCart(
            @RequestParam("id") String productId,
            HttpSession session
    ) {
        Map<String, Integer> cart = getCart(session);

        cart.put(productId, cart.getOrDefault(productId, 0) + 1);

        return "redirect:/cart/view";
    }

    // Xem giỏ hàng
    @GetMapping("/view")
    public String viewCart(HttpSession session, Model model) {
        Map<String, Integer> cart = getCart(session);

        model.addAttribute("cart", cart);
        model.addAttribute("totalItems", cart.values().stream().mapToInt(i -> i).sum());

        return "cart"; // tên file view (cart.html hoặc cart.jsp)
    }

    // Xóa 1 sản phẩm
    @GetMapping("/remove")
    public String removeFromCart(
            @RequestParam("id") String productId,
            HttpSession session
    ) {
        Map<String, Integer> cart = getCart(session);

        cart.remove(productId);

        return "redirect:/cart/view";
    }

    // Cập nhật số lượng
    @PostMapping("/update")
    public String updateCart(
            @RequestParam("id") String productId,
            @RequestParam("quantity") int quantity,
            HttpSession session
    ) {
        Map<String, Integer> cart = getCart(session);

        if (quantity <= 0) {
            cart.remove(productId);
        } else {
            cart.put(productId, quantity);
        }

        return "redirect:/cart/view";
    }

    // Xóa toàn bộ giỏ hàng
    @GetMapping("/clear")
    public String clearCart(HttpSession session) {
        session.removeAttribute("cart");
        return "redirect:/cart/view";
    }

    // Trang checkout
    @GetMapping("/checkout")
    public String checkout(HttpSession session, Model model) {
        Map<String, Integer> cart = getCart(session);

        model.addAttribute("cart", cart);

        return "checkout";
    }
}