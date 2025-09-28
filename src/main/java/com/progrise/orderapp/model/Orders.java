package com.progrise.orderapp.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;

/**
 * 注文テーブル
 */
@Getter
@Setter
@Entity(name = "OrdersEntity")
@Table(name = "orders")
public class Orders {
    /**
     * 注文ID(UUID)
     */
    @Id
    @Column(name = "id", nullable = false, length = 36)
    private String id;

    /**
     * テーブル番号
     */
    @Column(name = "table_no", nullable = false, length = 20)
    private String tableNo;

    /**
     * 注文ステータス
     */
    @Lob
    @Column(name = "status", nullable = false)
    private String status;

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