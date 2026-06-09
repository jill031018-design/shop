package com.human.shop.vo;

import java.time.LocalDateTime;

public class ProductVO {

    // 상품 번호
    private Long id;

    // 상품명
    private String name;

    // 상품 가격
    private int price;

    // 상품 설명
    private String description;

    // 상품 재고
    private int stock;

    // 등록일
    private LocalDateTime createdAt;

    // 삭제 여부
    private boolean deleted;

    // 기본 생성자
    public ProductVO() {
    }

    // getter
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public int getStock() {
        return stock;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public boolean isDeleted() {
        return deleted;
    }

    // setter
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", description='" + description + '\'' +
                ", stock=" + stock +
                ", createdAt=" + createdAt +
                ", deleted=" + deleted +
                '}';
    }
}
