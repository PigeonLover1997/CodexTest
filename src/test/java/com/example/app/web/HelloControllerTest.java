package com.example.app.web;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

/**
 * HelloController の基本的な動作を確認するテストクラスです。
 * - `/api/hello` が 200 OK を返すこと
 * - JSON に `message` フィールドが含まれること
 */
@WebMvcTest(HelloController.class)
class HelloControllerTest {

    /**
     * MVC環境（コントローラ部分）のテスト実行に用いるモックです。
     * 実サーバを起動せずにHTTPリクエスト/レスポンスの検証を行います。
     */
    @Autowired
    MockMvc mockMvc;

    /**
     * `/api/hello` が期待どおりのJSONレスポンスを返すことを検証します。
     */
    @Test
    @DisplayName("GET /api/hello -> 200 and message present")
    void hello_returnsMessage() throws Exception {
        mockMvc.perform(get("/api/hello"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Hello from Spring Boot!"));
    }
}

