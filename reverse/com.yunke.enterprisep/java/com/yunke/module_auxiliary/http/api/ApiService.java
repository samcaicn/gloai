package com.yunke.module_auxiliary.http.api;
public interface ApiService {

    public abstract Object analysis(String p0, okhttp3.RequestBody p1, kotlin.coroutines.Continuation p2);

    public abstract Object check(kotlin.coroutines.Continuation p0);

    public abstract Object getPlanCustomer(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getToken(kotlin.coroutines.Continuation p0);

    public abstract Object incomingCall(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object openingOnly(String p0, okhttp3.RequestBody p1, kotlin.coroutines.Continuation p2);

    public abstract Object saveAIAsr(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);
}
