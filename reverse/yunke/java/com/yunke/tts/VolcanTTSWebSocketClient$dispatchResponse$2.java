package com.yunke.tts;
final class VolcanTTSWebSocketClient$dispatchResponse$2 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.tts.VolcanTTSWebSocketClient this$0;

    public VolcanTTSWebSocketClient$dispatchResponse$2(com.yunke.tts.VolcanTTSWebSocketClient p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((Number) p1).intValue(), ((String) p2));
        return kotlin.l.a;
    }

    public final void invoke(int p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "msg");
        j4.p v1_2 = com.yunke.tts.VolcanTTSWebSocketClient.f(this.this$0);
        if (v1_2 != null) {
            j4.p v1_3 = v1_2.c();
            if (v1_3 != null) {
                v1_3.invoke(Integer.valueOf(p2), p3);
            }
        }
        return;
    }
}
