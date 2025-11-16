package data.md3_session05.Controller;

import data.md3_session05.Model.Product;
import data.md3_session05.Service.ProductService;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;
    private static final int PAGE_SIZE = 5;

    @GetMapping
    public String listProducts(@RequestParam(defaultValue = "1") int page, Model model) {
        List<Product> products = productService.getProductsForHomePage(page);

        model.addAttribute("products", productService.getProductsForHomePage(page));
        model.addAttribute("totalPages", productService.getTotalPages());
        model.addAttribute("currentPage", page);

        return "ProductList";
    }
    @GetMapping("/addToCart/{id}")
    public String showAddToCartConfirmation(@PathVariable int id, Model model) {
        Product product = productService.getProductById(id);
        model.addAttribute("product", product);
        return "addProduct";
    }
    @PostMapping("/addToCart/{id}")
    public String addToCart(@PathVariable int id, @ModelAttribute Product product, RedirectAttributes redirectAttributes) {
        product.setId(id);
        boolean rs = productService.addToCart(product.getId());

        if (rs) {
            redirectAttributes.addFlashAttribute("message", "Đã thêm sản phẩm vào giỏ hàng!");
        } else {
            redirectAttributes.addFlashAttribute("message", "Thêm sản phẩm thất bại.");
        }
        
        return "redirect:/ProductList";
    }
}
