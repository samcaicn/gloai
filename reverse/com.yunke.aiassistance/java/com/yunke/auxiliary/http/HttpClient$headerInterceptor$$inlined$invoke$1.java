package com.yunke.auxiliary.http;
public final class HttpClient$headerInterceptor$$inlined$invoke$1 implements okhttp3.Interceptor {

    public HttpClient$headerInterceptor$$inlined$invoke$1()
    {
        return;
    }

    public final okhttp3.Response intercept(okhttp3.Interceptor$Chain p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "it");
        okhttp3.Request v0_2 = p6.request().newBuilder();
        okhttp3.Request$Builder v1_1 = v0_2.addHeader("imei", com.yunke.auxiliary.util.YunkeUtil.INSTANCE.getIMEI(com.yunke.auxiliary.AuxiliaryUtil.getContext(), 0));
        String v2_1 = com.yunke.auxiliary.util.AccountUtil.getCompany();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getCompany(...)");
        okhttp3.Request$Builder v1_2 = v1_1.addHeader("company", v2_1);
        String v2_2 = com.yunke.auxiliary.util.AccountUtil.getToken();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getToken(...)");
        okhttp3.Request$Builder v1_3 = v1_2.addHeader("token", v2_2);
        String v2_3 = com.yunke.auxiliary.util.AccountUtil.getUserId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "getUserId(...)");
        okhttp3.Request$Builder v1_4 = v1_3.addHeader("userId", v2_3);
        String v3_6 = com.yunke.auxiliary.AuxiliaryUtil.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "getContext(...)");
        okhttp3.Request$Builder v1_5 = v1_4.addHeader("ykcode", String.valueOf(com.yunke.auxiliary.util.AppUtil.INSTANCE.getVersionCode(v3_6)));
        String v3_8 = com.yunke.auxiliary.AuxiliaryUtil.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_8, "getContext(...)");
        okhttp3.Request$Builder v1_6 = v1_5.addHeader("version", com.yunke.auxiliary.util.AppUtil.INSTANCE.getVersionName(v3_8));
        String v2_10 = com.yunke.auxiliary.AuxiliaryUtil.getContext().getPackageName();
        if (v2_10 == null) {
            v2_10 = "";
        }
        v1_6.addHeader("package", v2_10);
        return p6.proceed(v0_2.build());
    }
}
