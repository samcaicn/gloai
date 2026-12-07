package com.yunke.lib_http.service;
public class BaseApiService {

    public BaseApiService()
    {
        return;
    }

    public okhttp3.RequestBody getResponseBody(java.io.File p3)
    {
        p3.getClass();
        return okhttp3.RequestBody.Companion.create(okhttp3.MediaType.Companion.parse("multipart/form-data"), p3);
    }

    public okhttp3.RequestBody getResponseBody(Object p3)
    {
        if (p3 != null) {
            okhttp3.RequestBody v2_4 = okhttp3.MediaType.Companion.parse("application/json;charset=utf-8");
            String v3_2 = new com.google.gson.Gson().toJson(p3);
            v3_2.getClass();
            return okhttp3.RequestBody.Companion.create(v2_4, v3_2);
        } else {
            return okhttp3.RequestBody.Companion.create(okhttp3.MediaType.Companion.parse("application/json;charset=utf-8"), "");
        }
    }

    public okhttp3.RequestBody getResponseBody(String p3)
    {
        okhttp3.MediaType vtmp1 = okhttp3.MediaType.Companion.parse("application/json;charset=utf-8");
        if (p3 == null) {
            p3 = "";
        }
        return okhttp3.RequestBody.Companion.create(vtmp1, p3);
    }

    public okhttp3.RequestBody getResponseBody(java.util.Map p3)
    {
        if (p3 != null) {
            okhttp3.RequestBody v2_4 = okhttp3.MediaType.Companion.parse("application/json;charset=utf-8");
            String v3_2 = new com.google.gson.Gson().toJson(p3);
            v3_2.getClass();
            return okhttp3.RequestBody.Companion.create(v2_4, v3_2);
        } else {
            return okhttp3.RequestBody.Companion.create(okhttp3.MediaType.Companion.parse("application/json;charset=utf-8"), "");
        }
    }
}
