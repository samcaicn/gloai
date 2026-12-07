package com.yunke.tts;
final class VolcanTTSWebSocketClient$runSession$2$handler$1$3 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic kotlinx.coroutines.l $continuation;
    final synthetic com.yunke.tts.VolcanTTSWebSocketClient this$0;

    public VolcanTTSWebSocketClient$runSession$2$handler$1$3(com.yunke.tts.VolcanTTSWebSocketClient p1, kotlinx.coroutines.l p2)
    {
        this.this$0 = p1;
        this.$continuation = p2;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((Number) p1).intValue(), ((String) p2));
        return kotlin.l.a;
    }

    public final void invoke(int p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "msg");
        int v0_5 = new StringBuilder();
        v0_5.append("Error ");
        v0_5.append(p3);
        v0_5.append(": ");
        v0_5.append(p4);
        Object v3_1 = v0_5.toString();
        int v0_2 = new Object[0];
        timber.log.Timber.a.r(v3_1, v0_2);
        com.yunke.tts.VolcanTTSWebSocketClient.n(this.this$0, 0);
        if (this.$continuation.isActive()) {
            this.$continuation.resumeWith(kotlin.Result.constructor-impl(kotlin.e.a(new RuntimeException(v3_1))));
        }
        return;
    }
}
