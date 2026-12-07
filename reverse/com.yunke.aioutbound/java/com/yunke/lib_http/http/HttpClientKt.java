package com.yunke.lib_http.http;
public final class HttpClientKt {
    public static final String LEX_OPEN_API_HOST = "lex-api.lexiangjuchuang.com";

    public static final boolean isLexOpenApi(okhttp3.Request p1)
    {
        p1.getClass();
        return kotlin.text.StringsKt.v(p1.url().host(), "lex-api.lexiangjuchuang.com");
    }
}
