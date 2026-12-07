package com.yunke.common.net;
public final synthetic class f implements javax.net.ssl.HostnameVerifier {

    public synthetic f()
    {
        return;
    }

    public final boolean verify(String p1, javax.net.ssl.SSLSession p2)
    {
        return com.yunke.common.net.HttpConfigBaseUrl.a(p1, p2);
    }
}
