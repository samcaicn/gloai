package com.yunke.whats4b.net;
public class TMT implements javax.net.ssl.TrustManager, javax.net.ssl.X509TrustManager {

    public TMT()
    {
        return;
    }

    public void checkClientTrusted(java.security.cert.X509Certificate[] p1, String p2)
    {
        return;
    }

    public void checkServerTrusted(java.security.cert.X509Certificate[] p1, String p2)
    {
        return;
    }

    public java.security.cert.X509Certificate[] getAcceptedIssuers()
    {
        return 0;
    }

    public boolean isClientTrusted(java.security.cert.X509Certificate[] p1)
    {
        return 1;
    }

    public boolean isServerTrusted(java.security.cert.X509Certificate[] p1)
    {
        return 1;
    }
}
