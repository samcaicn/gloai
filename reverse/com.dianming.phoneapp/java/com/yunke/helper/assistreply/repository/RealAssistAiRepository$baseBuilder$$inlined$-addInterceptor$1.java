package com.yunke.helper.assistreply.repository;
public final class RealAssistAiRepository$baseBuilder$$inlined$-addInterceptor$1 implements okhttp3.Interceptor {

    public RealAssistAiRepository$baseBuilder$$inlined$-addInterceptor$1()
    {
        return;
    }

    public final okhttp3.Response intercept(okhttp3.Interceptor$Chain p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "chain");
        okhttp3.Request v0_5 = p12.request();
        okhttp3.Request v0_4 = v0_5.newBuilder().headers(v0_5.headers().newBuilder().set("Accept", "text/event-stream").build()).build();
        if (com.yunke.helper.assistreply.repository.RealAssistAiRepository.d(com.yunke.helper.assistreply.repository.RealAssistAiRepository.a)) {
            String v1_2 = kotlin.collections.CollectionsKt.joinToString$default(v0_4.headers(), " | ", 0, 0, 0, 0, com.yunke.helper.assistreply.repository.RealAssistAiRepository$a.a, 30, 0);
            StringBuilder v2_3 = new StringBuilder();
            v2_3.append("AssistReply [AI] headers=");
            v2_3.append(v1_2);
            com.yunke.util.j.d(v2_3.toString());
        }
        return p12.proceed(v0_4);
    }
}
