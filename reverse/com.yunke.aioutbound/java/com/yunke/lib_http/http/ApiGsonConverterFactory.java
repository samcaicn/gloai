package com.yunke.lib_http.http;
public final class ApiGsonConverterFactory extends retrofit2.Converter$Factory {
    public static final com.yunke.lib_http.http.ApiGsonConverterFactory$Companion Companion;
    private final retrofit2.Converter$Factory delegate;

    static ApiGsonConverterFactory()
    {
        com.yunke.lib_http.http.ApiGsonConverterFactory.Companion = new com.yunke.lib_http.http.ApiGsonConverterFactory$Companion(0);
        return;
    }

    private ApiGsonConverterFactory(retrofit2.Converter$Factory p1)
    {
        this.delegate = p1;
        return;
    }

    public synthetic ApiGsonConverterFactory(retrofit2.Converter$Factory p1, kotlin.jvm.internal.DefaultConstructorMarker p2)
    {
        this(p1);
        return;
    }

    public static synthetic Object a(retrofit2.Converter p0, okhttp3.ResponseBody p1)
    {
        return com.yunke.lib_http.http.ApiGsonConverterFactory.responseBodyConverter$lambda$0(p0, p1);
    }

    private static final Object responseBodyConverter$lambda$0(retrofit2.Converter p1, okhttp3.ResponseBody p2)
    {
        p2.getClass();
        return com.yunke.lib_http.http.ApiGsonConverterFactory$Companion.access$convertResponse(com.yunke.lib_http.http.ApiGsonConverterFactory.Companion, p1, p2);
    }

    public retrofit2.Converter requestBodyConverter(reflect.Type p1, otation.Annotation[] p2, otation.Annotation[] p3, retrofit2.Retrofit p4)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        return this.delegate.requestBodyConverter(p1, p2, p3, p4);
    }

    public retrofit2.Converter responseBodyConverter(reflect.Type p1, otation.Annotation[] p2, retrofit2.Retrofit p3)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        int v0_3 = this.delegate.responseBodyConverter(p1, p2, p3);
        if (v0_3 != 0) {
            return new de(v0_3, 0);
        } else {
            return 0;
        }
    }
}
