package com.example.app.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * シンプルな挨拶APIを提供するコントローラーです。
 * - HTTP GET /api/hello に対して、固定メッセージをJSONで返します。
 * - 学習用の最小例としてルーティングとJSONレスポンスの基本を示します。
 */
@RestController
@RequestMapping("/api")
public class HelloController {

    /**
     * 挨拶メッセージを返すエンドポイントです。
     * 入力は不要で、固定のメッセージを `HelloResponse` として返します。
     */
    @GetMapping("/hello")
    public HelloResponse hello() {
        return new HelloResponse("Hello from Spring Boot!");
    }
}

