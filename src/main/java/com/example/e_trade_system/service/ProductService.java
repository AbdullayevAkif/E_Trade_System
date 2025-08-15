package com.example.e_trade_system.service;

import com.example.e_trade_system.dto.ProductCreateDTO;
import com.example.e_trade_system.dto.ProductResponseDto;
import com.example.e_trade_system.entity.Product;
import com.example.e_trade_system.entity.Role;
import com.example.e_trade_system.entity.User;
import com.example.e_trade_system.exception.NotPermissionException;
import com.example.e_trade_system.exception.ProductNotFoundException;
import com.example.e_trade_system.repository.ProductRepository;
import com.example.e_trade_system.repository.UserRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public ProductService(ProductRepository productRepository, UserRepository userRepository) {
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    public ProductResponseDto convertToProductResponseDto(Product product) {
        ProductResponseDto dto = new ProductResponseDto();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setPrice(product.getPrice());
        dto.setDescription(product.getDescription());
        dto.setStock(product.getStock());
        dto.setCategory(product.getCategory());
        dto.setImage(product.getImage());
        dto.setActive(product.isActive());
        return dto;
    }

    @Cacheable("activeProducts")
    public List<ProductResponseDto> findByActiveTrue() {
        return productRepository.findByActiveTrue()
                .stream()
                .map(this::convertToProductResponseDto)
                .collect(Collectors.toList());
    }
@Cacheable(value = "product" , key = "#id")
    public ProductResponseDto findById(Long id) throws ProductNotFoundException {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Məhsul tapılmadı: " + id));
        return convertToProductResponseDto(product);
    }

    @CacheEvict(value = {"activeProducts", "categoryProducts", "categories"}, allEntries = true)
    public ProductResponseDto createProduct(ProductCreateDTO dto ,  Authentication authentication) throws ProductNotFoundException {

        User user = (User) authentication.getPrincipal();

        Product product = new Product();
        product.setName(dto.getName());
        if(user.getRole().equals(Role.SELLER)) {
            product.setOwnerId(user.getId());
        }else{
            product.setOwnerId(null);
        }
        product.setPrice(dto.getPrice());
        product.setDescription(dto.getDescription());
        product.setStock(dto.getStock());
        product.setCategory(dto.getCategory());
        product.setImage(dto.getImageUrl());
        productRepository.save(product);
        return convertToProductResponseDto(product);
    }
    @CacheEvict(value = {"activeProducts", "categoryProducts", "categories"}, allEntries = true)
    public ProductResponseDto updateProduct(Long id, ProductCreateDTO dto, Authentication authentication) throws ProductNotFoundException {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Məhsul tapılmadı: " + id));

        User user = (User) authentication.getPrincipal();
        boolean isAdmin = user.getRole()== Role.ADMIN;

        if(!isAdmin){
            if(dto.getOwnerId()==null||!user.getId().equals(dto.getOwnerId())){
                throw new NotPermissionException("Not Access!");
            }
        }


        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setDescription(dto.getDescription());
        product.setStock(dto.getStock());
        product.setCategory(dto.getCategory());
        product.setImage(dto.getImageUrl());
        productRepository.save(product);
        return convertToProductResponseDto(product);
    }

    @CacheEvict(value = {"activeProducts", "categoryProducts", "categories"}, allEntries = true)
    public void deleteProduct(Long id , Authentication authentication) throws ProductNotFoundException {
        Product product = productRepository.findById(id).orElseThrow(()->new ProductNotFoundException("Product not found"));
        User user = (User) authentication.getPrincipal();


        if(user.getRole().equals(Role.ADMIN)){  productRepository.deleteById(id);}
        else if (user.getId().equals(product.getOwnerId())) {
            productRepository.delete(product);

        }else{
            throw new NotPermissionException("Not Access!");
        }

    }
@Cacheable(value = "categoryProducts" , key = "#category")
    public List<ProductResponseDto> findByCategory(String category) {
        return productRepository.findByCategoryAndActiveTrue(category)
                .stream()
                .map(this::convertToProductResponseDto)
                .collect(Collectors.toList());
    }

    @Cacheable("activeCategories")
    public List<String> getAllActiveCategories() {
        return productRepository.findAllDistinctCategoriesWhereActiveTrue();
    }

    @Cacheable(value="searchProduct" , key="#search")
    public List<ProductResponseDto> findAllWithKeyword(String search) {
        return productRepository.findByNameOrDescription(search)
                .stream()
                .map(this::convertToProductResponseDto)
                .collect(Collectors.toList());
    }
    @Cacheable(value = "priceRangeProducts", key = "#low + '_' + #high")
    public List<ProductResponseDto> findAllBetweenPrices(BigDecimal low, BigDecimal high) {
        return productRepository.findByPriceBetweenAndActiveTrue(low, high)
                .stream()
                .map(this::convertToProductResponseDto)
                .collect(Collectors.toList());
    }
}
