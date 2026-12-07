package com.yunke.tts;
final class VolcanTTSWebSocketClient$dispatchResponse$1 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.tts.VolcanTTSWebSocketClient this$0;

    public VolcanTTSWebSocketClient$dispatchResponse$1(com.yunke.tts.VolcanTTSWebSocketClient p1)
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

    public final void invoke(int p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "msg");
        StringBuilder v1_4 = new StringBuilder();
        v1_4.append("Connection failed: ");
        v1_4.append(p6);
        v1_4.append(" ");
        v1_4.append(p7);
        Object[] v4_1 = new Object[0];
        timber.log.Timber.a.d(v1_4.toString(), v4_1);
        kotlinx.coroutines.v v5_2 = com.yunke.tts.VolcanTTSWebSocketClient.g(this.this$0);
        if (v5_2 != null) {
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("Connection failed: ");
            v1_2.append(p6);
            v1_2.append(" ");
            v1_2.append(p7);
            v5_2.completeExceptionally(new RuntimeException(v1_2.toString()));
        }
        return;
    }
}
