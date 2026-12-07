package com.yunke.lib_http.http;
public final class TokenExpiredInterceptor implements okhttp3.Interceptor {

    public TokenExpiredInterceptor()
    {
        return;
    }

    private final okhttp3.ResponseBody createBody(com.yunke.lib_http.bean.ResultBean p3)
    {
        p3.getClass();
        int v2_1 = com.yunke.lib_common.util.GSonUtil.toJson(p3);
        if (v2_1 == 0) {
            return 0;
        } else {
            return okhttp3.ResponseBody.Companion.create(v2_1, okhttp3.MediaType.Companion.get("application/json"));
        }
    }

    private final okhttp3.Response processResponse(okhttp3.Request p3, okhttp3.Response p4)
    {
        if (p4.isSuccessful()) {
            com.yunke.lib_http.bean.ResultBean v3_3 = p4.body();
            if (v3_3 != null) {
                com.yunke.lib_http.bean.ResultBean v3_4 = v3_3.string();
                if (v3_4 != null) {
                    String v0_0;
                    com.yunke.lib_http.bean.ResultBean v3_2 = ((com.yunke.lib_http.bean.ResultBean) com.yunke.lib_common.util.GSonUtil.fromJson(v3_4, com.yunke.lib_http.bean.ResultBean));
                    if (v3_2 == null) {
                        v0_0 = 0;
                    } else {
                        v0_0 = v3_2.getCode();
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v0_0, com.yunke.lib_http.enums.Status.TOKEN_ERROR.getType())) {
                        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("EVENT_TOKEN_ERROR").postLiveData(Boolean.TRUE);
                    }
                    return p4.newBuilder().code(200).message("OK").body(this.createBody(v3_2)).build();
                }
            }
        }
        return p4;
    }

    public okhttp3.Response intercept(okhttp3.Interceptor$Chain p3)
    {
        p3.getClass();
        okhttp3.Request v0 = p3.request();
        okhttp3.Response v3_1 = p3.proceed(v0);
        if (!com.yunke.lib_http.http.HttpClientKt.isLexOpenApi(v0)) {
            return this.processResponse(v0, v3_1);
        } else {
            return v3_1;
        }
    }
}
