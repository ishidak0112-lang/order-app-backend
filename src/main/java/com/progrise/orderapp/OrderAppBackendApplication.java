package com.progrise.orderapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * OrderAppBackendApplication
 *
 * <p>Spring Boot アプリケーションのエントリーポイントとなるクラス。</p>
 * <ul>
 *   <li>アプリ全体を起動する</li>
 *   <li>Spring のコンポーネントスキャンの起点になる</li>
 * </ul>
 */
@SpringBootApplication
public class OrderAppBackendApplication {

    /**
     * アプリケーションを起動するメインメソッド。
     *
     * @param args コマンドライン引数
     */
    public static void main(String[] args) {
        SpringApplication.run(OrderAppBackendApplication.class, args);
    }
}
