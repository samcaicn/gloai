package com.yunke.auxiliary.http.api;
public interface ApiService {

    public abstract Object aiAnalysis(String p0, okhttp3.RequestBody p1, kotlin.coroutines.Continuation p2);

    public abstract Object analysis(String p0, okhttp3.RequestBody p1, kotlin.coroutines.Continuation p2);

    public abstract retrofit2.Call checkAiRealtimeAssist(okhttp3.RequestBody p0);

    public abstract Object getApiKey(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object getPlanCustomer(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);

    public abstract Object saveAIAsr(okhttp3.RequestBody p0, kotlin.coroutines.Continuation p1);
}
