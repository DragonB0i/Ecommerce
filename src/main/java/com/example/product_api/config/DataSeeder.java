package com.example.product_api.config;

import com.example.product_api.model.Product;
import com.example.product_api.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;

    public DataSeeder(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        productRepository.deleteAll();

        // --- Electronics ---
        Product p1 = new Product(null, "ALKETRON Icecube T10", "Windows 11 Pro Gaming Desktop Pc", 120000.00, "/images/cpu.jpg", "Alketron", 15, "Electronics", true);
        Product p2 = new Product(null, "Geforce RTX 3050", "Zota Gaming Geforce RTX 3050 Graphics Card", 20000.00, "/images/graphics.jpg", "Nvidia", 10, "Electronics", false);
        Product p3 = new Product(null, "Hp Inkjet Printer", "Hp Inkjet Wi-fi Printer", 5000.00, "/images/printer.jpg", "Hp", 5, "Electronics", false);
        Product p4 = new Product(null, "Apple Watch SE", "Apple Watch SE [GPS + Cellular 44mm]", 30000.00, "/images/watch.jpg", "Apple", 20, "Electronics", true);
        Product p5 = new Product(null, "HP 15 Laptop", "13th Gen Intel Core i5-1334U, (16GB DDR4,512GB SSD)", 50000.00, "/images/laptop.jpg", "Hp", 30, "Electronics", true);

        // --- Mobiles ---
        Product p6 = new Product(null, "Apple iPhone 17 Pro", "A17 Pro chip, Titanium design", 134900.00, "/images/iphone.jpg", "Apple", 12, "Mobiles", false);
        Product p7 = new Product(null, "Xiaomi 15 Ultra", "Silver Chrome, 16GB/512GB), 200 MP", 106999.00, "/images/xiaomi.jpg", "Xiaomi", 18, "Mobiles", true);
        Product p8 = new Product(null, "Samsung Galaxy S25 Ultra", "Galaxy AI, S Pen, 200MP Camera", 129999.00, "/images/samsung.jpg", "Samsung", 15, "Mobiles", false);
        Product p9 = new Product(null, "Realme GT 7 Pro", "Mars Orange,12GB+256GB, Snapdragon 8 Elite Processor", 49999.00, "/images/realme.jpg", "Realme", 22, "Mobiles", true);
        Product p10 = new Product(null, "iQOO Z10 5G", "Silver, 8GB RAM, 128GB Stroage", 19999.00, "/images/iqoo.jpg", "IQoo", 25, "Mobiles", false);


        productRepository.saveAll(List.of(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10));
        System.out.println("---- 10 Sample Products Seeded into Database ----");
    }
}

