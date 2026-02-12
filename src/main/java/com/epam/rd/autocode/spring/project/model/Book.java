package com.epam.rd.autocode.spring.project.model;

import com.epam.rd.autocode.spring.project.model.enums.AgeGroup;
import com.epam.rd.autocode.spring.project.model.enums.Language;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "BOOKS")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "NAME")
    private String name;

    @Column(name = "GENRE")
    private String genre;

    @Enumerated(EnumType.STRING)
    @Column(name = "AGE_GROUP")
    private AgeGroup ageGroup;

    @Column(name = "PRICE")
    private BigDecimal price;

    @Column(name = "PUBLICATION_YEAR")
    private LocalDate publicationDate;

    @Column(name = "AUTHOR")
    private String author;

    @Column(name = "NUMBER_OF_PAGES")
    private Integer pages;

    @Column(name = "CHARACTERISTICS")
    private String characteristics;

    @Column(name = "DESCRIPTION")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "LANGUAGE")
    private Language language;

    public Book(Long id,
                String name,
                String genre,
                AgeGroup ageGroup,
                BigDecimal price,
                LocalDate publicationDate,
                String author,
                Integer pages,
                String characteristics,
                String description,
                Language language) {

        this.id = id;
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
}
