package com.yunke.module_auxiliary.http;
public final class CallScriptSseClient$createRequest$2 implements okhttp3.Callback {
    final synthetic com.yunke.module_auxiliary.http.CallScriptSseClient$Listener $listener;
    final synthetic com.yunke.module_auxiliary.http.CallScriptSseClient this$0;

    public CallScriptSseClient$createRequest$2(com.yunke.module_auxiliary.http.CallScriptSseClient$Listener p1, com.yunke.module_auxiliary.http.CallScriptSseClient p2)
    {
        this.$listener = p1;
        this.this$0 = p2;
        return;
    }

    public void onFailure(okhttp3.Call p2, java.io.IOException p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "e");
        this.$listener.onError(p3);
        return;
    }

    public void onResponse(okhttp3.Call p4, okhttp3.Response p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "response");
        if (p5.isSuccessful()) {
            com.yunke.module_auxiliary.http.CallScriptSseClient.access$processResponse(this.this$0, p5, this.$listener);
            return;
        } else {
            com.yunke.module_auxiliary.http.CallScriptSseClient v4_1 = this.$listener;
            StringBuilder v1_1 = new StringBuilder("Unexpected code: ");
            v1_1.append(p5);
            v4_1.onError(new java.io.IOException(v1_1.toString()));
            return;
        }
    }
}
