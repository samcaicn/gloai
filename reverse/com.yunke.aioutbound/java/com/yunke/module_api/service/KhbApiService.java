package com.yunke.module_api.service;
public interface KhbApiService {

    public abstract Object claim(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object release(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object status(String p0, String p1, kotlin.coroutines.Continuation p2);
}
