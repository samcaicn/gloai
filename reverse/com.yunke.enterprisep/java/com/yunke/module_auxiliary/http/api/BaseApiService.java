package com.yunke.module_auxiliary.http.api;
public class BaseApiService {

    public BaseApiService()
    {
        return;
    }

    public okhttp3.RequestBody getResponseBody(java.io.File p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "file");
        return okhttp3.RequestBody.Companion.create(okhttp3.MediaType.Companion.parse("multipart/form-data"), p4);
    }

    public okhttp3.RequestBody getResponseBody(Object p4)
    {
        okhttp3.RequestBody v4_1;
        if (p4 != null) {
            okhttp3.MediaType v0_2 = okhttp3.MediaType.Companion.parse("application/json;charset=utf-8");
            okhttp3.RequestBody v4_3 = new com.google.gson.Gson().toJson(p4);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "toJson(...)");
            v4_1 = okhttp3.RequestBody.Companion.create(v0_2, v4_3);
        } else {
            v4_1 = okhttp3.RequestBody.Companion.create(okhttp3.MediaType.Companion.parse("application/json;charset=utf-8"), "");
        }
        return v4_1;
    }

    public okhttp3.RequestBody getResponseBody(String p4)
    {
        okhttp3.MediaType vtmp1 = okhttp3.MediaType.Companion.parse("application/json;charset=utf-8");
        if (p4 == null) {
            p4 = "";
        }
        return okhttp3.RequestBody.Companion.create(vtmp1, p4);
    }

    public okhttp3.RequestBody getResponseBody(java.util.Map p4)
    {
        okhttp3.RequestBody v4_1;
        if (p4 != null) {
            okhttp3.MediaType v0_2 = okhttp3.MediaType.Companion.parse("application/json;charset=utf-8");
            okhttp3.RequestBody v4_3 = new com.google.gson.Gson().toJson(p4);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "toJson(...)");
            v4_1 = okhttp3.RequestBody.Companion.create(v0_2, v4_3);
        } else {
            v4_1 = okhttp3.RequestBody.Companion.create(okhttp3.MediaType.Companion.parse("application/json;charset=utf-8"), "");
        }
        return v4_1;
    }
}
