package com.yunke.repository.net.interceptor;
public final class RequestHeaderInterceptor implements okhttp3.Interceptor {
    private final com.yunke.repository.net.base.INetworkRequiredInfo requiredInfo;

    public RequestHeaderInterceptor(com.yunke.repository.net.base.INetworkRequiredInfo p1)
    {
        this.requiredInfo = p1;
        return;
    }

    public okhttp3.Response intercept(okhttp3.Interceptor$Chain p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "chain");
        okhttp3.Request v0_3 = p4.request().newBuilder();
        v0_3.addHeader("os", "android");
        String v1_8 = this.requiredInfo;
        if (v1_8 != null) {
            String v1_0 = v1_8.getAppVersionName();
            if (v1_0 != null) {
                v0_3.addHeader("versionName", v1_0);
            }
        }
        String v1_1 = this.requiredInfo;
        if (v1_1 != null) {
            String v1_2 = v1_1.getApplicationContext();
            if (v1_2 != null) {
                String v1_3 = v1_2.getPackageName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "it.packageName");
                v0_3.addHeader("appVersionCode", v1_3);
            }
        }
        v0_3.addHeader("token", "21085FDF34D34F11B21E95CA19D82F03_weixiaozhu");
        v0_3.addHeader("userId", "6CD6764F0F614383BAD0BB4809E6EEC1");
        v0_3.addHeader("imei", "");
        return p4.proceed(v0_3.build());
    }
}
