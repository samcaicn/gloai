package com.yunke.base.network.hbx;
public final synthetic class b implements javax.net.ssl.HostnameVerifier {

    public synthetic b()
    {
        return;
    }

    public final boolean verify(String p1, javax.net.ssl.SSLSession p2)
    {
        return com.yunke.base.network.hbx.HBXHttpConfig.a(p1, p2);
    }
}
