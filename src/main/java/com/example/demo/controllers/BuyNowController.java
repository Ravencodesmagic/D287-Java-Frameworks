package com.example.demo.controllers;

import com.example.demo.domain.Product;
import com.example.demo.repositories.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
public class BuyNowController {

    private final ProductRepository productRepository;

    public BuyNowController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/buyProduct")
    public String buyProduct(@RequestParam("productID") Long productID, RedirectAttributes redirectAttributes) {

        Optional<Product> productOptional = productRepository.findById(productID);

        if (productOptional.isPresent()) {
            Product product = productOptional.get();

            if (product.getInv() > 0) {
                product.setInv(product.getInv() - 1);
                productRepository.save(product);
                redirectAttributes.addFlashAttribute("successMessage", "Purchase successful. Product inventory has been updated.");
            } else {
                redirectAttributes.addFlashAttribute("failureMessage", "Purchase failed. Product is out of stock.");
            }
        } else {
            redirectAttributes.addFlashAttribute("failureMessage", "Purchase failed. Product could not be found.");
        }

        return "redirect:/mainscreen";
    }
}