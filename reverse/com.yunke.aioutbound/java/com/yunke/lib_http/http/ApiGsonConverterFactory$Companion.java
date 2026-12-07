package com.yunke.lib_http.http;
public final class ApiGsonConverterFactory$Companion {

    private ApiGsonConverterFactory$Companion()
    {
        return;
    }

    public synthetic ApiGsonConverterFactory$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static final synthetic Object access$convertResponse(com.yunke.lib_http.http.ApiGsonConverterFactory$Companion p0, retrofit2.Converter p1, okhttp3.ResponseBody p2)
    {
        return p0.convertResponse(p1, p2);
    }

    private final Object convertResponse(retrofit2.Converter p3, okhttp3.ResponseBody p4)
    {
        int v0_1;
        String v1 = 0;
        if (!(p4 instanceof com.yunke.lib_http.http.ApiPathResponseBody)) {
            v0_1 = 0;
        } else {
            v0_1 = ((com.yunke.lib_http.http.ApiPathResponseBody) p4);
        }
        if (v0_1 != 0) {
            v1 = v0_1.getApiPath();
        }
        try {
            String v2_0 = p3.convert(p4);
            return v2_0;
        } catch (IllegalStateException v3_2) {
            if (v1 != null) {
                if (!kotlin.text.StringsKt.isBlank(v1)) {
                    throw new com.google.gson.JsonSyntaxException(v2_0.userMessage$lib_http(v1), v3_2);
                }
            }
            throw v3_2;
        } catch (IllegalStateException v3_1) {
            if (v1 != null) {
                if (!kotlin.text.StringsKt.isBlank(v1)) {
                    if (v2_0.isUnexpectedToken(v3_1)) {
                        throw new com.google.gson.JsonSyntaxException(v2_0.userMessage$lib_http(v1), v3_1);
                    }
                }
            }
            throw v3_1;
        }
    }

    private final boolean isUnexpectedToken(IllegalStateException p1)
    {
        int v0_0 = p1.getMessage();
        if ((v0_0 == 0) || ((!kotlin.text.StringsKt.q(v0_0, "Expected ")) || (!kotlin.text.StringsKt.q(v0_0, " but was ")))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final com.yunke.lib_http.http.ApiGsonConverterFactory create()
    {
        this = new com.yunke.lib_http.http.ApiGsonConverterFactory;
        retrofit2.converter.gson.GsonConverterFactory v0 = retrofit2.converter.gson.GsonConverterFactory.create();
        v0.getClass();
        this(v0, 0);
        return this;
    }

    public final String userMessage$lib_http(String p2)
    {
        p2.getClass();
        String v1_0 = new StringBuilder;
        v1_0("接口解析异常：");
        v1_0.append(p2);
        return v1_0.toString();
    }
}
