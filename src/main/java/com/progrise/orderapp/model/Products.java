package com.progrise.orderapp.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;

/**
 * 商品マスタ
 */
@Getter
@Setter
@Entity(name = "ProductsEntity")
@Table(name = "products")
public class Products {
    /**
     * 商品ID
     */
    @Id
    @Column(name = "id", nullable = false)
    private Integer id;

    /**
     * 商品名
     */
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    /**
     * 価格
     */
    @Column(name = "price", nullable = false)
    private Integer price;

    /**
     * 商品画像URL
     */
    @Column(name = "image_url")
    private String imageUrl;

    /**
     * カテゴリID
     */
    @ManyToOne(optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private Categories category;

    /**
     * 販売中フラグ
     */
    @ColumnDefault("1")
    @Column(name = "is_active", nullable = false)
    private Boolean isActive = false;

    /**
     * 作成者
     */
    @Column(name = "created_by", nullable = false, length = 50)
    private String createdBy;

    /**
     * 作成日時
     */
    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    /**
     * 更新者
     */
    @Column(name = "updated_by", length = 50)
    private String updatedBy;

    /**
     * 更新日時
     */
    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "updated_at")
    private Instant updatedAt;

}