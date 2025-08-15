package com.example.e_trade_system.controller;

import com.example.e_trade_system.dto.ProductCreateDTO;
import com.example.e_trade_system.dto.ProductResponseDto;
import com.example.e_trade_system.entity.User;
import com.example.e_trade_system.exception.ProductNotFoundException;
import com.example.e_trade_system.repository.UserRepository;
import com.example.e_trade_system.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@CrossOrigin(origins = "*" , maxAge = 3600)
public class ProductController {

    private final ProductService productService;
    private final UserRepository userRepository;

    public ProductController(ProductService productService, UserRepository userRepository) {
        this.productService = productService;
        this.userRepository = userRepository;
    }

    @GetMapping("/allCategories")
    public ResponseEntity<List<String>> allCategories() {
        List<String> products = productService.getAllActiveCategories();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/active")
    public ResponseEntity<List<ProductResponseDto>> getAllActiveProducts() {
        List<ProductResponseDto> products = productService.findByActiveTrue();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/getProduct")
    public ResponseEntity<ProductResponseDto> getByIdProduct(@RequestParam Long id) throws ProductNotFoundException {

        ProductResponseDto product = productService.findById(id);

        return ResponseEntity.ok(product);

    }

    @PostMapping("/create-product")
    @PreAuthorize("hasAnyRole('ADMIN','SELLER')")
    public ResponseEntity<ProductResponseDto> createProduct( @Valid @RequestBody ProductCreateDTO productCreateDTO, Authentication authentication) throws ProductNotFoundException {


        ProductResponseDto productResponseDto= productService.createProduct(productCreateDTO, authentication);
        return ResponseEntity.status(201).body(productResponseDto);

    }

    @PutMapping("/update-product")
    @PreAuthorize("hasAnyRole('ADMIN','SELLER')")
    public ResponseEntity<ProductResponseDto> updateProduct(@RequestParam Long id , @Valid @RequestBody ProductCreateDTO productCreateDTO , Authentication authentication) throws Exception {

        ProductResponseDto productResponseDto= productService.updateProduct(id,productCreateDTO,authentication);
        return ResponseEntity.ok(productResponseDto);
    }

    @DeleteMapping("/delete-product")
    @PreAuthorize("hasAnyRole('ADMIN','SELLER')")
    public ResponseEntity<String> deleteProduct(@RequestParam Long id , Authentication authentication) throws ProductNotFoundException {

        productService.deleteProduct(id, authentication);
        return ResponseEntity.status(200).body("Product deleted successfully");
    };

    @GetMapping("/findByKeyword")
    public ResponseEntity<List<ProductResponseDto>> findProductNameOrDescription(@RequestParam String search) {
        productService.findAllWithKeyword(search);
        return ResponseEntity.ok(productService.findAllWithKeyword(search));
    }


    @GetMapping("/between-two-prices")
    public ResponseEntity<List<ProductResponseDto>> findBetweenPrices(@RequestParam BigDecimal low,@RequestParam BigDecimal high) {
List<ProductResponseDto> productResponseDto  = productService.findAllBetweenPrices(low,high);
return ResponseEntity.ok(productResponseDto);
    }

    @GetMapping("/category")
    public ResponseEntity<List<ProductResponseDto>> getProductsByCategory(@RequestParam String category) {
        List<ProductResponseDto> products = productService.findByCategory(category);
        return ResponseEntity.ok(products);
    }


}
