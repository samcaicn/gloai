package com.yunke.auxiliary.http;
public final class SSEClient$createSSERequest$1 implements okhttp3.Callback {
    final synthetic com.yunke.auxiliary.http.SSEClient$SSEListener $listener;
    final synthetic com.yunke.auxiliary.http.SSEClient this$0;

    SSEClient$createSSERequest$1(com.yunke.auxiliary.http.SSEClient$SSEListener p1, com.yunke.auxiliary.http.SSEClient p2)
    {
        this.$listener = p1;
        this.this$0 = p2;
        return;
    }

    public void onFailure(okhttp3.Call p2, java.io.IOException p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "e");
        this.$listener.onError(((Exception) p3));
        return;
    }

    public void onResponse(okhttp3.Call p2, okhttp3.Response p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "response");
        if (p3.isSuccessful()) {
            com.yunke.auxiliary.http.SSEClient.access$processSSEResponse(this.this$0, p3, this.$listener);
            return;
        } else {
            this.$listener.onError(p3);
            return;
        }
    }
}
