package com.yunke.common.net;
public class HttpConfigBaseUrl {
    private Object a;
    private retrofit2.Retrofit b;
    private String c;

    public HttpConfigBaseUrl()
    {
        return;
    }

    public static synthetic boolean a(String p0, javax.net.ssl.SSLSession p1)
    {
        return 1;
    }

    private Object b(Class p2)
    {
        if (this.b == null) {
            this.b = com.yunke.common.net.HttpConfigBaseUrl.c(this.c);
        }
        return this.b.create(p2);
    }

    private static retrofit2.Retrofit c(String p6)
    {
        try {
            retrofit2.converter.gson.GsonConverterFactory v1_8;
            javax.net.ssl.TrustManager[] v4 = new javax.net.ssl.TrustManager[1];
            v4[0] = new com.yunke.common.net.HttpConfigBaseUrl$1();
            long v3_5 = javax.net.ssl.SSLContext.getInstance("SSL");
            v3_5.init(0, v4, new java.security.SecureRandom());
            retrofit2.converter.gson.GsonConverterFactory v1_2 = java.util.concurrent.TimeUnit.SECONDS;
            okhttp3.OkHttpClient v0_7 = new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).sslSocketFactory(v3_5.getSocketFactory(), ((javax.net.ssl.X509TrustManager) v4[0])).connectTimeout(20, v1_2).readTimeout(20, v1_2).writeTimeout(20, v1_2).hostnameVerifier(new com.yunke.common.net.f());
        } catch (java.security.KeyManagementException) {
            return 0;
        }
        if (com.yunke.net.d.b().e() == null) {
            v1_8 = new com.yunke.common.net.a();
        } else {
            v1_8 = com.yunke.net.d.b().e();
        }
        return new retrofit2.Retrofit$Builder().baseUrl(p6).addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create()).client(v0_7.addInterceptor(v1_8).addInterceptor(new com.yunke.common.net.h()).proxy(java.net.Proxy.NO_PROXY).dns(new com.yunke.common.net.ApiDns()).build()).build();
    }

    public Object d(Class p1, String p2)
    {
        this.c = p2;
        if (this.a == null) {
            this.a = this.b(p1);
        }
        return this.a;
    }
}
