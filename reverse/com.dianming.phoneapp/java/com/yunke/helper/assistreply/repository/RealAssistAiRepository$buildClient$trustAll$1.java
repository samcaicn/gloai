package com.yunke.helper.assistreply.repository;
public final class RealAssistAiRepository$buildClient$trustAll$1 implements javax.net.ssl.X509TrustManager {

    RealAssistAiRepository$buildClient$trustAll$1()
    {
        return;
    }

    public void checkClientTrusted(java.security.cert.X509Certificate[] p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "chain");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "authType");
        return;
    }

    public void checkServerTrusted(java.security.cert.X509Certificate[] p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "chain");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "authType");
        return;
    }

    public java.security.cert.X509Certificate[] getAcceptedIssuers()
    {
        java.security.cert.X509Certificate[] v0_1 = new java.security.cert.X509Certificate[0];
        return v0_1;
    }
}
