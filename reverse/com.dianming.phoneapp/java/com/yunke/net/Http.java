package com.yunke.net;
public class Http {
    private Object a;
    private retrofit2.Retrofit b;

    public Http()
    {
        return;
    }

    private Object a(Class p2)
    {
        if (this.b == null) {
            this.b = com.yunke.net.Http.b();
        }
        return this.b.create(p2);
    }

    private static retrofit2.Retrofit b()
    {
        try {
            javax.net.ssl.TrustManager[] v4 = new javax.net.ssl.TrustManager[1];
            v4[0] = new com.yunke.net.Http$1();
            retrofit2.converter.gson.GsonConverterFactory v3_8 = javax.net.ssl.SSLContext.getInstance("SSL");
            v3_8.init(0, v4, new java.security.SecureRandom());
            retrofit2.Retrofit$Builder v1_2 = java.util.concurrent.TimeUnit.SECONDS;
            return new retrofit2.Retrofit$Builder().baseUrl(com.yunke.net.d.b().d()).addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create()).client(new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).sslSocketFactory(v3_8.getSocketFactory(), ((javax.net.ssl.X509TrustManager) v4[0])).connectTimeout(20, v1_2).readTimeout(20, v1_2).writeTimeout(20, v1_2).hostnameVerifier(new com.yunke.net.Http$2()).addInterceptor(com.yunke.net.d.b().e()).addInterceptor(new com.yunke.common.net.h()).proxy(java.net.Proxy.NO_PROXY).dns(new com.yunke.common.net.ApiDns()).build()).build();
        } catch (java.security.KeyManagementException) {
            return 0;
        }
    }

    public Object c(Class p2)
    {
        if (this.a == null) {
            this.a = this.a(p2);
        }
        return this.a;
    }
}
