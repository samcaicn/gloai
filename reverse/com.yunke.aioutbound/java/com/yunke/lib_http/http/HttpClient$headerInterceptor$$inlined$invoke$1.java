package com.yunke.lib_http.http;
public final class HttpClient$headerInterceptor$$inlined$invoke$1 implements okhttp3.Interceptor {

    public HttpClient$headerInterceptor$$inlined$invoke$1()
    {
        return;
    }

    public final okhttp3.Response intercept(okhttp3.Interceptor$Chain p5)
    {
        p5.getClass();
        okhttp3.Response v4_0 = p5.request();
        if (!com.yunke.lib_http.http.HttpClientKt.isLexOpenApi(v4_0)) {
            okhttp3.Response v4_1 = v4_0.newBuilder();
            String v0_9 = com.yunke.lib_http.account.AccountManage.INSTANCE;
            String v1_3 = com.yunke.lib_common.util.AppUtil.INSTANCE;
            String v0_4 = v4_1.addHeader("company", v0_9.getCompany()).addHeader("token", v0_9.getToken()).addHeader("userId", v0_9.getUserId()).addHeader("ykcode", String.valueOf(v1_3.getVersionCode(com.yunke.lib_common.BaseApplication.getContext()))).addHeader("version", String.valueOf(v1_3.getVersionName(com.yunke.lib_common.BaseApplication.getContext())));
            String v1_7 = com.yunke.lib_common.BaseApplication.getContext().getPackageName();
            if (v1_7 == null) {
                v1_7 = "";
            }
            String v0_5 = v0_4.addHeader("package", v1_7);
            String v1_9 = java.util.Locale.getDefault().toLanguageTag();
            v1_9.getClass();
            v0_5.addHeader("Accept-Language", v1_9);
            String v0_7 = a75.f(com.yunke.lib_common.BaseApplication.getContext());
            if (v0_7.length() <= 0) {
                v4_1.addHeader("pt", "202");
            } else {
                v4_1.addHeader("imei", v0_7);
            }
            return p5.proceed(v4_1.build());
        } else {
            return p5.proceed(v4_0);
        }
    }
}
