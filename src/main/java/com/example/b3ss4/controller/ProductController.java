package com.example.b3ss4.controller;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    static class Product {
        private String id;
        private String name;
        private double price;

        public Product() {}

        public Product(String id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }

        // Getters và Setters bắt buộc phải có để Jackson thực hiện ánh xạ dữ liệu JSON
        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }
    }
    static class ApiResponse {
        private String message;
        private long timestamp;

        public ApiResponse(String message) {
            this.message = message;
            this.timestamp = System.currentTimeMillis();
        }

        public String getMessage() { return message; }
        public long getTimestamp() { return timestamp; }
    }
    private final List<Product> productDatabase = new CopyOnWriteArrayList<>();
    public ProductController() {
        productDatabase.add(new Product("PROD001", "Bàn phím cơ AKKO", 1250000));
        productDatabase.add(new Product("PROD002", "Chuột không dây Logitech", 650000));
    }
    @PutMapping("/{productId}")
    public ResponseEntity<?> updateProduct(
            @PathVariable String productId,
            @RequestBody Product incomingProduct) {
        Optional<Product> productOpt = productDatabase.stream()
                .filter(p -> p.getId().equalsIgnoreCase(productId))
                .findFirst();
        if (productOpt.isEmpty()) {
            return new ResponseEntity<>(
                    new ApiResponse("Cập nhật thất bại: Không tìm thấy sản phẩm với mã ID: " + productId),
                    HttpStatus.NOT_FOUND
            );
        }

        Product existingProduct = productOpt.get();
        existingProduct.setName(incomingProduct.getName());
        existingProduct.setPrice(incomingProduct.getPrice());
        return new ResponseEntity<>(existingProduct, HttpStatus.OK);
    }
    @DeleteMapping("/{productId}")
    public ResponseEntity<?> deleteProduct(@PathVariable String productId) {

        Optional<Product> productOpt = productDatabase.stream()
                .filter(p -> p.getId().equalsIgnoreCase(productId))
                .findFirst();

        if (productOpt.isEmpty()) {
            return new ResponseEntity<>(
                    new ApiResponse("Xóa thất bại: Không tìm thấy sản phẩm với mã ID: " + productId),
                    HttpStatus.NOT_FOUND
            );
        }
        productDatabase.remove(productOpt.get());
        return new ResponseEntity<>(
                new ApiResponse("Xóa thành công: Sản phẩm với mã " + productId + " đã bị loại bỏ khỏi kho hàng."),
                HttpStatus.OK
        );
    }
}