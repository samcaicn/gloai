package com.yunke.versioncontrol.utils;
public class SSLHelper {

    public SSLHelper()
    {
        return;
    }

    public static javax.net.ssl.SSLSocketFactory getSSLSocketFactory(java.io.InputStream p4)
    {
        try {
            javax.net.ssl.SSLContext v1_1 = javax.net.ssl.SSLContext.getInstance("TLS");
            javax.net.ssl.TrustManager[] v2_1 = new javax.net.ssl.TrustManager[1];
            v2_1[0] = com.yunke.versioncontrol.utils.SSLHelper.getTrustManager(p4);
            v1_1.init(0, v2_1, 0);
            return v1_1.getSocketFactory();
        } catch (Exception v4_2) {
            v4_2.printStackTrace();
            return 0;
        }
    }

    public static javax.net.ssl.X509TrustManager getTrustAllManager()
    {
        return new com.yunke.versioncontrol.utils.SSLHelper$2();
    }

    public static javax.net.ssl.SSLSocketFactory getTrustAllSSLSocketFactory()
    {
        try {
            Exception v1_2 = javax.net.ssl.SSLContext.getInstance("TLS");
            javax.net.ssl.TrustManager[] v3_1 = new javax.net.ssl.TrustManager[1];
            v3_1[0] = new com.yunke.versioncontrol.utils.SSLHelper$1();
            v1_2.init(0, v3_1, 0);
            javax.net.ssl.SSLSocketFactory v0_1 = v1_2.getSocketFactory();
            return v0_1;
        } catch (Exception v1_1) {
            v1_1.printStackTrace();
            return v0_1;
        }
    }

    public static javax.net.ssl.X509TrustManager getTrustManager(java.io.InputStream p3)
    {
        try {
            Exception v3_8 = ((java.security.cert.X509Certificate) java.security.cert.CertificateFactory.getInstance("X.509").generateCertificate(p3));
            int v1_1 = java.security.KeyStore.getInstance(java.security.KeyStore.getDefaultType());
            v1_1.load(0, 0);
            v1_1.setCertificateEntry("ca", v3_8);
            Exception v3_2 = javax.net.ssl.TrustManagerFactory.getInstance(javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm());
            v3_2.init(v1_1);
            return ((javax.net.ssl.X509TrustManager) v3_2.getTrustManagers()[0]);
        } catch (Exception v3_6) {
            v3_6.printStackTrace();
            return 0;
        }
    }
}
