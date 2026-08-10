package com.nucleus.billingservice.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "plans")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Plan {

    @Id
    private String id;

    @Indexed(unique = true)
    private String planKey;

    private String name;
    private String description;

    private Integer priceCents;
    private String priceSuffix;

    private ToggleMode mode;

    private String ctaLabel;
    private CtaVariant ctaVariant;
    private boolean highlight;

    private List<String> usage;

    private Integer sortOrder;

    public enum ToggleMode {
        SDK,
        EDITOR
    }

    public enum CtaVariant {
        NEUTRAL,
        ACCENT,
        HIGHLIGHT
    }
}