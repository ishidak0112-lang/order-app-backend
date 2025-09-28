package com.progrise.orderapp.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;

/**
 * 支払いテーブル
 */
@Getter
@Setter
@Entity(name = "PaymentsEntity")
@Table(name = "payments")
public class Payments {
    /**
     * 支払いID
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
     * 支払い方法
     */
    @Lob
    @Column(name = "method", nullable = false)
    private String method;

    /**
     * 支払金額
     */
    @Column(name = "amount", nullable = false)
    private Integer amount;

    /**
     * 支払日時
     */
    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "paid_at", nullable = false)
    private Instant paidAt;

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