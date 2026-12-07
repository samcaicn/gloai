package com.yunke.tts;
final class VolcanTTSWebSocketClient$dispatchResponse$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.tts.VolcanTTSWebSocketClient$a $handler;

    public VolcanTTSWebSocketClient$dispatchResponse$3(com.yunke.tts.VolcanTTSWebSocketClient$a p1)
    {
        this.$handler = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.l.a;
    }

    public final void invoke(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "json");
        this.$handler.l(p2);
        return;
    }
}
