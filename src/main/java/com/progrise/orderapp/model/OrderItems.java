package com.progrise.orderapp.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;

/**
 * 注文アイテムテーブル
 */
@Getter
@Setter
@Entity(name = "OrderItemsEntity")
@Table(name = "order_items")
public class OrderItems {
    /**
     * 注文アイテムID
     */
    @Id
    @Column(name = "id", nullable = false)
    private Integer id;

    /**
     * 注文ID
     */
    @ManyToOne(optional = false)
    @JoinColumn(name = "order_id", nullable = false)
    private Orders order;

    /**
     * 商品ID
     */
    @ManyToOne(optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Products product;

    /**
     * 数量
     */
    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    /**
     * 単価
     */
    @Column(name = "unit_price", nullable = false)
    private Integer unitPrice;

    /**
     * 小計
     */
    @Column(name = "subtotal", nullable = false)
    private Integer subtotal;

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