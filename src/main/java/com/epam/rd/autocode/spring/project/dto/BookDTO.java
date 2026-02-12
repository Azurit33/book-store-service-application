package com.epam.rd.autocode.spring.project.dto;

import com.epam.rd.autocode.spring.project.model.enums.AgeGroup;
import com.epam.rd.autocode.spring.project.model.enums.Language;

import java.math.BigDecimal;
import java.time.LocalDate;
import jakarta.validation.constraints.*;

public class BookDTO {

    @NotBlank(message = "Name must not be blank")
    private String name;

    @NotBlank(message = "Genre must not be blank")
    private String genre;

    @NotNull(message = "Age group must not be null")
    private AgeGroup ageGroup;

    @NotNull(message = "Price must not be null")
    @Positive(message = "Price must be positive")
    private BigDecimal price;

    @NotNull(message = "Publication date must not be null")
    private LocalDate publicationDate;

    @NotBlank(message = "Author must not be blank")
    private String author;

    @NotNull(message = "Pages must not be null")
    @Positive(message = "Pages must be positive")
    private Integer pages;

    private String characteristics;

    private String description;

    @NotNull(message = "Language must not be null")
    private Language language;

    public BookDTO() {
    }

    public BookDTO(String name,
                   String genre,
                   AgeGroup ageGroup,
                   BigDecimal price,
                   LocalDate publicationDate,
                   String author,
                   Integer pages,
                   String characteristics,
                   String description,
                   Language language) {
        this.name = name;
        this.genre = genre;
        this.ageGroup = ageGroup;
        this.price = price;
        this.publicationDate = publicationDate;
        this.author = author;
        this.pages = pages;
        this.characteristics = characteristics;
        this.description = description;
        this.language = language;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public AgeGroup getAgeGroup() { return ageGroup; }
    public void setAgeGroup(AgeGroup ageGroup) { this.ageGroup = ageGroup; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public LocalDate getPublicationDate() { return publicationDate; }
    public void setPublicationDate(LocalDate publicationDate) { this.publicationDate = publicationDate; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public Integer getPages() { return pages; }
    public void setPages(Integer pages) { this.pages = pages; }

    public String getCharacteristics() { return characteristics; }
    public void setCharacteristics(String characteristics) { this.characteristics = characteristics; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Language getLanguage() { return language; }
    public void setLanguage(Language language) { this.language = language; }
}
