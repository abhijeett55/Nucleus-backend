package com.nucleus.billingservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.List;

@Entity
@Table(name = "plans")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Plan {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private String id;

    @Column(name = "plan_key", unique = true, nullable = false)
    private String planKey;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "price_cents")
    private Integer priceCents;

    @Column(name = "price_suffix")
    private String priceSuffix;

    @Enumerated(EnumType.STRING)
    @Column(name = "mode", nullable = false)
    private ToggleMode mode;

    @Column(name = "cta_label")
    private String ctaLabel;

    @Enumerated(EnumType.STRING)
    @Column(name = "cta_variant")
    private CtaVariant ctaVariant;

    @Column(name = "highlight", nullable = false)
    private boolean highlight;

    // @JdbcTypeCode(SqlTypes.JSON)
    // @Column(name = "usage", columnDefinition = "jsonb")
    // private List<String> usage;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "plan_usage", joinColumns = @JoinColumn(name = "plan_id"))
    @Column(name = "usage_item")
    private List<String> usage;

    @Column(name = "sort_order")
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