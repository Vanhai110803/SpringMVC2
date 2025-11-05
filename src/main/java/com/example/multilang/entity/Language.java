package com.example.multilang.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;

@Entity
@Table(name = "Language")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Language {

    @Id
    @Column(name = "LanguageID", length = 2)
    private String languageId;

    @Column(name = "Language", length = 20, nullable = false)
    private String language;
}