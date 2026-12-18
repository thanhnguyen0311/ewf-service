package com.danny.ewf_service.entity.product;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "product_details")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@ToString
public class ProductDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "description")
    private String description;

    @Column(name = "html_description")
    private String htmlDescription;

    @Column(name = "metadata")
    private String metadata;

    @Column(name = "product_types")
    private String productType;

    @Column(name = "chair_type")
    private String chairType;

    @Column(name = "pieces")
    private String pieces;

    @Column(name = "collection")
    private String collection;

    @Column(name = "main_category")
    private String mainCategory;

    @Column(name = "sub_category")
    private String subCategory;

    @Column(name = "size_shape")
    private String sizeShape;

    @Column(name = "finish")
    private String finish;

    @Column(name = "style")
    private String style;

    @Column(name = "material")
    private String material;

    @Column(name = "short_title")
    private String shortTitle;

    @Column(name = "is_luxe")
    private Boolean isLuxe;

    @Column(name = "group_id")
    private String groupID;


    @Column(name = "bed_type")
    private String bedType;

    @Column(name = "meta_description")
    private String metaDescription;

    @Column(name = "meta_title")
    private String metaTitle;

    @Column(name = "sub_title")
    private String subTitle;

    @Column(name = "sub_description")
    private String subDescription;


}
