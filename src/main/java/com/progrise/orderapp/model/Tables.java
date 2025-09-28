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
 * 店舗テーブルマスタ
 */
@Getter
@Setter
@Entity(name = "TablesEntity")
@Table(name = "tables")
public class Tables {
    /**
     * テーブルID
     */
    @Id
    @Column(name = "id", nullable = false)
    private Integer id;

    /**
     * テーブル名
     */
    @Column(name = "name", nullable = false, length = 20)
    private String name;

    /**
     * QRコードURL
     */
    @Column(name = "qr_code_url")
    private String qrCodeUrl;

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