package com.yunke.shenlanvoice.http;
public class SslUtil$TrustXHostnameVerifier implements javax.net.ssl.HostnameVerifier {

    public SslUtil$TrustXHostnameVerifier()
    {
        return;
    }

    public boolean verify(String p3, javax.net.ssl.SSLSession p4)
    {
        boolean v4_1 = javax.net.ssl.HttpsURLConnection.getDefaultHostnameVerifier().verify(com.yunke.shenlanvoice.http.GreenDaoUtils.getHttpUrl(), p4);
        android.util.Log.e("Longer", new StringBuilder().append("hostname：").append(p3).toString());
        android.util.Log.e("Longer", new StringBuilder().append("verify：").append(v4_1).toString());
        return v4_1;
    }
}
