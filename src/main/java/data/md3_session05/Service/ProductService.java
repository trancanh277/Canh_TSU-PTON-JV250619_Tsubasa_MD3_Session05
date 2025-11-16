package data.md3_session05.Service;

import data.md3_session05.Model.Product;
import data.md3_session05.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;
    private final int PAGE_SIZE = 5;

    public List<Product> getProductsForHomePage(int page) {
        return productRepository.getProductsPaged(page, PAGE_SIZE);
    }

    public int getTotalPages() {
        int totalProducts = productRepository.getTotalProducts();
        return (int) Math.ceil((double) totalProducts / PAGE_SIZE);
    }

    public boolean addToCart(int productId) {
        return productRepository.addToCart(productId, 1);
    }

   public Product getProductById(int id) {
        return productRepository.getProductById(id);
    }
}