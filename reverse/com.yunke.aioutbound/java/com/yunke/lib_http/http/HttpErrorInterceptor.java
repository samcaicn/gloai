package com.yunke.lib_http.http;
public final class HttpErrorInterceptor implements okhttp3.Interceptor {
    public static final com.yunke.lib_http.http.HttpErrorInterceptor$Companion Companion = None;
    private static final String TAG = "HttpErrorInterceptor";

    static HttpErrorInterceptor()
    {
        com.yunke.lib_http.http.HttpErrorInterceptor.Companion = new com.yunke.lib_http.http.HttpErrorInterceptor$Companion(0);
        return;
    }

    public HttpErrorInterceptor()
    {
        return;
    }

    private final String getErrorMessage(int p2)
    {
        if (p2 == 400) {
            return "请求参数错误";
        } else {
            if (p2 == 401) {
                return "登录已过期，请重新登录";
            } else {
                if (p2 == 403) {
                    return "没有访问权限";
                } else {
                    if (p2 == 404) {
                        return "接口不存在或已下线";
                    } else {
                        if (p2 == 500) {
                            return "服务器内部错误";
                        } else {
                            switch (p2) {
                                case 502:
                                    return "网关错误";
                                case 503:
                                    return "服务暂时不可用";
                                case 504:
                                    return "网关超时";
                                default:
                                    return qq0.f(p2, "服务器错误(", ")");
                            }
                        }
                    }
                }
            }
        }
    }

    public okhttp3.Response intercept(okhttp3.Interceptor$Chain p6)
    {
        p6.getClass();
        kotlin.Result$Companion v1_3 = p6.request();
        try {
            okhttp3.Response$Builder v6_2 = p6.proceed(v1_3);
        } catch (okhttp3.Response v5_8) {
            ec4.n("网络请求异常: ", v5_8.getMessage(), "HttpErrorInterceptor");
            throw v5_8;
        }
        if (!v6_2.isSuccessful()) {
            int v2_0 = v6_2.code();
            okhttp3.Response v5_1 = this.getErrorMessage(v2_0);
            kotlin.Result$Companion v1_1 = v1_3.url();
            String v3_1 = new StringBuilder("HTTP 错误: ");
            v3_1.append(v2_0);
            v3_1.append(" - ");
            v3_1.append(v1_1);
            com.yunke.lib_common.util.LogUtil.w("HttpErrorInterceptor", v3_1.toString());
            String v0_2 = ee.o("\n            {\n                \"code\": \"", v2_0, v2_0, "\",\n                \"httpCode\": ", ",\n                \"message\": \"");
            v0_2.append(v5_1);
            v0_2.append("\",\n                \"success\": false,\n                \"data\": null\n            }\n        ");
            okhttp3.Response v5_5 = okhttp3.ResponseBody.Companion.create(kotlin.text.StringsKt.trimIndent(v0_2.toString()), okhttp3.MediaType.Companion.get("application/json"));
            try {
                v6_2.close();
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (String v0_6) {
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_6));
            }
            return v6_2.newBuilder().code(200).message("OK").body(v5_5).build();
        } else {
            return v6_2;
        }
    }
}
