package com.ecommerce.controller;

import java.util.HashMap;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.ecommerce.globle.GlobalData;
import com.ecommerce.model.Product;

@Controller
public class PaymentController {

    @GetMapping("/payment")
    public String payment(Model model) {

        model.addAttribute("cartCount", GlobalData.cart.size());

        model.addAttribute("total",
                GlobalData.cart.stream()
                        .mapToDouble(Product::getPrice)
                        .sum());

        return "payment";
    }

    @PostMapping("/payment")
    public String payNow(Model model) {

        model.addAttribute("result", "🎉 Order Placed Successfully");

        HashMap<String, String> parameters = new HashMap<>();

        parameters.put("Payment", "Successful");
        parameters.put("Order Status", "Confirmed");
        parameters.put("Delivery", "3-5 Working Days");

        model.addAttribute("parameters", parameters);

        GlobalData.cart.clear();

        return "orderPlaced";
    }
}