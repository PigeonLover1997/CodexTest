package com.example.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * アプリケーションのエントリーポイントとなるクラスです。
 * - Spring Boot を起動し、内蔵サーバ（Tomcat）を立ち上げます。
 * - アプリ全体の自動設定やコンポーネントスキャンの起点になります。
 */
@SpringBootApplication
public class Application {

    /**
     * アプリケーションを起動するメソッドです。
     * 引数をそのまま Spring Boot に渡してブートストラップします。
     */
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}

