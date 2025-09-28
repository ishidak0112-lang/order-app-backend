package com.progrise.orderapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;

/**
 * 商品カテゴリマスタ
 */
@Getter
@Setter
@Entity(name = "CategoriesEntity")
@Table(name = "categories")
public class Categories {
    /**
     * カテゴリID
     */
    @Id
    @Column(name = "id", nullable = false)
    private Integer id;

    /**
     * カテゴリ名
     */
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    /**
     * 表示順序
     */
    @ColumnDefault("0")
    @Column(name = "sort_order")
    private Integer sortOrder;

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