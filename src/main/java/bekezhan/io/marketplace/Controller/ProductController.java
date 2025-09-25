package bekezhan.io.marketplace.Controller;

import bekezhan.io.marketplace.Model.Product;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class ProductController {

    @GetMapping("/")
    public String getProduct(Model model) {
        List<Product> products = new ArrayList<>();
        products.add(new Product(1L, "Mac Book Pro", "8 GB RAM 256 GB SSD Intel Core i7", 1199.99));
        products.add(new Product(2L, "Mac Book Pro", "16 GB RAM 500 GB SSD Apple M1", 1499.99));
        products.add(new Product(3L,"Mac Book Pro", "16 GB RAM 1 TB SSD Apple M1", 1799.99));
        products.add(new Product(4L, "ASUS Tuf Gaming", "16 GB RAM 500 GB SSD Intel Core i7", 1299.99));
        products.add(new Product(5L, "HP Laser Pro", "8 GB RAM 500 GB SSD Intel Core i5", 999.99));
        products.add(new Product(6L, "Lenovo Legion", "32 GB RAM 512 GB SSD Intel Core i7", 1399.99));


        model.addAttribute("products", products);
        return "index";
    }
}
