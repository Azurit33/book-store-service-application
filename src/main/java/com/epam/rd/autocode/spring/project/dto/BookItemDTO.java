package com.epam.rd.autocode.spring.project.dto;

import jakarta.validation.constraints.*;

public class BookItemDTO {

    @NotBlank(message = "Book name must not be blank")
    private String bookName;

    @NotNull(message = "Quantity must not be null")
    @Positive(message = "Quantity must be positive")
    private Integer quantity;

    public BookItemDTO() {}

    public BookItemDTO(String bookName, Integer quantity) {
        this.bookName = bookName;
        this.quantity = quantity;
    }

    public String getBookName() { return bookName; }
    public void setBookName(String bookName) { this.bookName = bookName; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}
