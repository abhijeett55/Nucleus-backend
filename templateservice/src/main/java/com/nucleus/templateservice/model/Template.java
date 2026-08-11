package com.nucleus.templateservice.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "templates")
public class Template {

    @Id
    private String id;

    @Indexed(unique = true)
    private String name;

    private String author;

    private String price;

    private Integer usageCount; 

    private String icon;  

    
    private List<String> categories; 

    private String color;

    private String description; 
}