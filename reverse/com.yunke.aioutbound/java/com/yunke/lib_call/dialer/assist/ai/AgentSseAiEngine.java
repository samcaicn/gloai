package com.yunke.lib_call.dialer.assist.ai;
public final class AgentSseAiEngine {
    public static final kotlin.Lazy b;
    public static final okhttp3.MediaType c;
    public volatile okhttp3.Call a;

    static AgentSseAiEngine()
    {
        com.yunke.lib_call.dialer.assist.ai.AgentSseAiEngine.b = kotlin.LazyKt.lazy(new h2(12));
        com.yunke.lib_call.dialer.assist.ai.AgentSseAiEngine.c = okhttp3.MediaType.Companion.parse("application/json;charset=utf-8");
        return;
    }

    public AgentSseAiEngine()
    {
        return;
    }
}
