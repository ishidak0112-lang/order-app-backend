package com.progrise.orderapp.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;

/**
 * ユーザーマスタ
 */
@Getter
@Setter
@Entity(name = "UsersEntity")
@Table(name = "users")
public class Users {
    /**
     * ユーザーID
     */
    @Id
    @Column(name = "id", nullable = false)
    private Integer id;

    /**
     * ユーザー名
     */
    @Column(name = "username", nullable = false, length = 50)
    private String username;

    /**
     * メールアドレス
     */
    @Column(name = "email", nullable = false, length = 100)
    private String email;

    /**
     * パスワードハッシュ
     */
    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    /**
     * 権限
     */
    @Lob
    @Column(name = "role", nullable = false)
    private String role;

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