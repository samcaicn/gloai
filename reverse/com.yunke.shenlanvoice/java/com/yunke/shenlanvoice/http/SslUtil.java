package com.yunke.shenlanvoice.http;
public class SslUtil {

    public SslUtil()
    {
        return;
    }

    public static javax.net.ssl.SSLSocketFactory createSslSocketFactory()
    {
        try {
            Exception v1_2 = javax.net.ssl.SSLContext.getInstance("TLS");
            javax.net.ssl.TrustManager[] v2_1 = new javax.net.ssl.TrustManager[1];
            v2_1[0] = com.yunke.shenlanvoice.http.SslUtil.x509TrustManager();
            v1_2.init(0, v2_1, new java.security.SecureRandom());
            javax.net.ssl.SSLSocketFactory v0_1 = v1_2.getSocketFactory();
        } catch (Exception v1_1) {
            v1_1.printStackTrace();
        }
        return v0_1;
    }

    public static javax.net.ssl.X509TrustManager x509TrustManager()
    {
        return new com.yunke.shenlanvoice.http.SslUtil$1();
    }
}
