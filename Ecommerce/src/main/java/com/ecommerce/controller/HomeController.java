package com.ecommerce.controller;

import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.ecommerce.globle.GlobalData;
import com.ecommerce.model.Product;
import com.ecommerce.service.CategoryService;
import com.ecommerce.service.ProductService;
import org.springframework.web.bind.annotation.ResponseBody;
@Controller
public class HomeController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private ProductService productService;
    
   
    
 // Default Index Page
    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("cartCount", GlobalData.cart.size());

        model.addAttribute("categories", categoryService.getAllCategory());
        model.addAttribute("products", productService.getAllProduct());
        
        List<Product> allProducts = productService.getAllProduct();

        if(!allProducts.isEmpty()){

            Product medicineOfDay =
                    allProducts.get(new Random().nextInt(allProducts.size()));

            model.addAttribute("medicineOfDay", medicineOfDay);

        }

        return "index";
    }

    // Home Page
    @GetMapping("/home")
    public String homePage(Model model) {

        model.addAttribute("cartCount", GlobalData.cart.size());

        model.addAttribute("categories", categoryService.getAllCategory());

        model.addAttribute("products", productService.getAllProduct());

        return "home";
    }
    
    //health calcultor
    @GetMapping("/healthCalculator")
    public String healthCalculator() {
        return "healthCalculator";
    }
    
    
    //ai medicine
    @GetMapping("/aiMedicine")
    @ResponseBody
    public List<Product> aiMedicine(@RequestParam String keyword){

        return productService.searchProducts(keyword);

    }
    
    
    //Ajaxsearch
    @GetMapping("/searchAjax")
    @ResponseBody
    public List<Product> searchAjax(@RequestParam String keyword){

        return productService.searchProducts(keyword);

    }
    
    //search bar
    @GetMapping("/search")
    public String searchProduct(@RequestParam String keyword, Model model) {

        List<Product> products = productService.searchProducts(keyword);

        System.out.println("Keyword = " + keyword);
        System.out.println("Products Found = " + products.size());

        model.addAttribute("categories", categoryService.getAllCategory());
        model.addAttribute("products", products);
        model.addAttribute("cartCount", GlobalData.cart.size());

        return "shop";
    }
    // test 
    @GetMapping("/test")
    public String test() {
        return "index";
    }
    
    // Shop Page
    @GetMapping("/shop")
    public String shop(Model model) {

        model.addAttribute("categories", categoryService.getAllCategory());
        model.addAttribute("products", productService.getAllProduct());
        model.addAttribute("cartCount", GlobalData.cart.size());

        return "shop";
    }

    // Shop By Category
    @GetMapping("/shop/category/{id}")
    public String shopByCategory(@PathVariable int id, Model model) {

        model.addAttribute("categories", categoryService.getAllCategory());
        model.addAttribute("products", productService.getAllProductsByCategoryId(id));
        model.addAttribute("cartCount", GlobalData.cart.size());

        return "shop";
    }

    // View Single Product
    @GetMapping("/shop/viewproduct/{id}")
    public String viewProduct(@PathVariable int id, Model model) {

        model.addAttribute("product", productService.getProductById(id).orElse(null));
        model.addAttribute("cartCount", GlobalData.cart.size());

        return "viewProduct";
    }
}