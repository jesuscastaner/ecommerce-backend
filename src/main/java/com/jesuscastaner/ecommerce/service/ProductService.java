package com.jesuscastaner.ecommerce.service;

import com.jesuscastaner.ecommerce.model.Product;
import com.jesuscastaner.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service class for managing {@link Product} entities.
 */
@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    /**
     * Retrieve all products.
     *
     * @return List of all products
     */
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    /**
     * Retrieve a product by its ID.
     *
     * @param id The ID of the product
     * @return An Optional containing the product if found, or empty if not found
     */
    public Optional<Product> getProductById(Long id) {
        return repo.findById(id);
    }

    /**
     * Search products by a keyword.
     *
     * @param keyword The search keyword
     * @return List of products matching the keyword
     */
    public List<Product> searchProducts(String keyword) {
        return repo.findByKeyword(keyword);
    }

    /**
     * Create a new product.
     *
     * @param product The product to create
     * @return The created product
     * @throws IllegalArgumentException if a product with the same ISBN already exists
     */
    public Product createProduct(Product product) {
        if (repo.existsByIsbn(product.getIsbn())) {
            throw new IllegalArgumentException("Ya existe un libro con ese ISBN");
        }
        return repo.save(product);
    }

    /**
     * Update an existing product.
     *
     * @param id             The ID of the product to update
     * @param productDetails The new product details
     * @return An Optional containing the updated product if found, or empty if not found
     */
    public Optional<Product> updateProduct(Long id, Product productDetails) {
        return repo.findById(id).map(product -> {
            if (!product.getIsbn().equals(productDetails.getIsbn())
                && repo.existsByIsbn(productDetails.getIsbn())) {
                throw new IllegalArgumentException("Ya existe un libro con ese ISBN");
            }

            product.setIsbn(productDetails.getIsbn());
            product.setTitle(productDetails.getTitle());
            product.setAuthor(productDetails.getAuthor());
            product.setCategory(productDetails.getCategory());
            product.setDescription(productDetails.getDescription());
            product.setPrice(productDetails.getPrice());
            product.setStock(productDetails.getStock());

            return repo.save(product);
        });
    }

    /**
     * Delete a product by its ID.
     *
     * @param id The ID of the product to delete
     * @return True if the product was deleted, false if not found
     */
    public boolean deleteProduct(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
