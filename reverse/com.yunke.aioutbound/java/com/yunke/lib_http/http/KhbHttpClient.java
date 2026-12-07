package com.yunke.lib_http.http;
public final class KhbHttpClient {
    private static final String DEFAULT_BASE_URL = "https://lingji.yunkecn.com/";
    public static final com.yunke.lib_http.http.KhbHttpClient INSTANCE = None;
    private static final String TAG = "KhbHttpClient";
    private static final kotlin.Lazy okHttpClient$delegate;
    private static retrofit2.Retrofit retrofit;
    private static String retrofitBaseUrl;

    static KhbHttpClient()
    {
        com.yunke.lib_http.http.KhbHttpClient.INSTANCE = new com.yunke.lib_http.http.KhbHttpClient();
        com.yunke.lib_http.http.KhbHttpClient.okHttpClient$delegate = kotlin.LazyKt.lazy(new yo1(2));
        com.yunke.lib_http.http.KhbHttpClient.retrofitBaseUrl = "";
        return;
    }

    private KhbHttpClient()
    {
        return;
    }

    public static synthetic okhttp3.OkHttpClient a()
    {
        return com.yunke.lib_http.http.KhbHttpClient.okHttpClient_delegate$lambda$0();
    }

    private final okhttp3.OkHttpClient getOkHttpClient()
    {
        return ((okhttp3.OkHttpClient) com.yunke.lib_http.http.KhbHttpClient.okHttpClient$delegate.getValue());
    }

    private final retrofit2.Retrofit getRetrofit()
    {
        String v0 = this.baseUrl();
        retrofit2.converter.gson.GsonConverterFactory v1_2 = com.yunke.lib_http.http.KhbHttpClient.retrofit;
        if ((v1_2 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.lib_http.http.KhbHttpClient.retrofitBaseUrl, v0))) {
            retrofit2.Retrofit v3_4 = new retrofit2.Retrofit$Builder().baseUrl(v0).client(this.getOkHttpClient()).addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create()).build();
            com.yunke.lib_http.http.KhbHttpClient.retrofit = v3_4;
            com.yunke.lib_http.http.KhbHttpClient.retrofitBaseUrl = v0;
            v3_4.getClass();
            return v3_4;
        } else {
            return v1_2;
        }
    }

    private final String normalize(String p2)
    {
        if (!kotlin.text.StringsKt.u(p2, "/")) {
            return a65.a(p2, "/");
        } else {
            return p2;
        }
    }

    private static final okhttp3.OkHttpClient okHttpClient_delegate$lambda$0()
    {
        java.util.concurrent.TimeUnit v3 = java.util.concurrent.TimeUnit.SECONDS;
        return new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).connectTimeout(15, v3).writeTimeout(15, v3).readTimeout(20, v3).build();
    }

    public final String baseUrl()
    {
        try {
            String v0_1 = com.yunke.lib_common.util.SharedManage.INSTANCE.getString("key_khb_api_base_url", "");
        } catch (boolean v1_2) {
            ec4.w("读取卡呼宝接口地址失败: ", v1_2.getMessage(), "KhbHttpClient");
        }
        if (kotlin.text.StringsKt.isBlank(v0_1)) {
            v0_1 = "https://lingji.yunkecn.com/";
        }
        return this.normalize(v0_1);
    }

    public final Object create(Class p1)
    {
        p1.getClass();
        return this.getRetrofit().create(p1);
    }

    public final void updateBaseUrl(String p4)
    {
        p4.getClass();
        String v0_1 = kotlin.text.StringsKt.trim(p4).toString();
        if ((v0_1.length() <= 0) || (kotlin.text.StringsKt.Y(v0_1, "http"))) {
            com.yunke.lib_common.util.SharedManage.INSTANCE.putString("key_khb_api_base_url", v0_1);
            ec4.w("卡呼宝接口地址已更新: ", this.baseUrl(), "KhbHttpClient");
            return;
        } else {
            com.yunke.lib_common.util.LogUtil.w("KhbHttpClient", "忽略非法的卡呼宝接口地址: ".concat(p4));
            return;
        }
    }
}
