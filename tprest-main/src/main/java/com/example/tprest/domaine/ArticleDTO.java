package com.example.tprest.domaine;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

import java.io.Serializable;

/** DTO without Lombok: explicit getters/setters and simple builder */
public class ArticleDTO implements Serializable {
    private Long id;

    @Size(min = 1, max = 30, message = "description size must be between 1 and 30")
    private String description;

    private Double price;

    @Min(value = 1, message = "The quantity value must be greater than 1")
    private Double quantity;

    public ArticleDTO() {
    }

    public ArticleDTO(Long id, String description, Double price, Double quantity) {
        this.id = id;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Double getQuantity() {
        return quantity;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private String description;
        private Double price;
        private Double quantity;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder price(Double price) {
            this.price = price;
            return this;
        }

        public Builder quantity(Double quantity) {
            this.quantity = quantity;
            return this;
        }

        public ArticleDTO build() {
            return new ArticleDTO(id, description, price, quantity);
        }
    }
}