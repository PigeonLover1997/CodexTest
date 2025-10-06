package com.example.app.web;

/**
 * Hello API のレスポンスを表現するデータ転送オブジェクト（DTO）です。
 * - クライアントへ返すJSONの形を定義します。
 */
public class HelloResponse {

    /**
     * クライアントに返すメッセージ本文です。
     */
    private final String message;

    /**
     * メッセージを受け取って不変のレスポンスを生成します。
     */
    public HelloResponse(String message) {
        this.message = message;
    }

    /**
     * メッセージ本文を取得します。
     */
    public String getMessage() {
        return message;
    }
}

