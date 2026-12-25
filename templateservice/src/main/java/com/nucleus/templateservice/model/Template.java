package com.nucleus.templateservice.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "templates") 
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Template {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String author;
    private String price;
    private long usageCount;
    private String icon;
    private String color;
    private String description;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "template_categories", joinColumns = @JoinColumn(name = "template_id"))
    @Column(name = "category")
    private List<String> categories; 
}