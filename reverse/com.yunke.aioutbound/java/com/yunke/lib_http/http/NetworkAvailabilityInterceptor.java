package com.yunke.lib_http.http;
public final class NetworkAvailabilityInterceptor implements okhttp3.Interceptor {
    private final android.content.Context context;

    public NetworkAvailabilityInterceptor(android.content.Context p1)
    {
        p1.getClass();
        this.context = p1;
        return;
    }

    private final okhttp3.ResponseBody createErrorBody(int p3, boolean p4, String p5)
    {
        okhttp3.ResponseBody v2_0 = new com.google.gson.Gson;
        v2_0();
        okhttp3.ResponseBody v2_4 = v2_0.toJson(p5);
        okhttp3.ResponseBody$Companion v3_2 = ee.o("\n            {\n                \"code\": ", p3, p3, ",\n                \"httpCode\": ", ",\n                \"success\": ");
        v3_2.append(p4);
        v3_2.append(",\n                \"message\": ");
        v3_2.append(v2_4);
        v3_2.append(",\n                \"data\": null\n            }\n        ");
        return okhttp3.ResponseBody.Companion.create(v3_2.toString(), okhttp3.MediaType.Companion.get("application/json"));
    }

    private final okhttp3.Response createSafeErrorResponse(okhttp3.Interceptor$Chain p6, String p7)
    {
        if (p7 == null) {
            try {
                p7 = "No network connection available";
            } catch (Exception) {
                okhttp3.Response v5_6 = new okhttp3.Response$Builder;
                v5_6();
                return v5_6.request(p6.request()).protocol(okhttp3.Protocol.HTTP_1_1).code(200).message("OK").body(okhttp3.ResponseBody.Companion.create("{\"code\":599,\"httpCode\":599,\"success\":false,\"message\":\"Network error\",\"data\":null}", okhttp3.MediaType.Companion.get("application/json"))).build();
            }
        }
        return new okhttp3.Response$Builder().request(p6.request()).protocol(okhttp3.Protocol.HTTP_1_1).code(200).message("OK").body(this.createErrorBody(599, 0, p7)).sentRequestAtMillis(-1).receivedResponseAtMillis(System.currentTimeMillis()).build();
    }

    public static synthetic okhttp3.Response createSafeErrorResponse$default(com.yunke.lib_http.http.NetworkAvailabilityInterceptor p0, okhttp3.Interceptor$Chain p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.createSafeErrorResponse(p1, p2);
    }

    public okhttp3.Response intercept(okhttp3.Interceptor$Chain p3)
    {
        p3.getClass();
        String v0_0 = this.context;
        if (v0_0 != null) {
            if (com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(v0_0)) {
                return p3.proceed(p3.request());
            } else {
                com.yunke.lib_common.util.LogUtil.w("NetworkAvailabilityInterceptor", "网络异常，请检查网络连接");
                this = com.yunke.lib_http.http.NetworkAvailabilityInterceptor.createSafeErrorResponse$default(this, p3, 0, 2, 0);
                return this;
            }
        } else {
            this = p3.proceed(p3.request());
            return this;
        }
    }
}
