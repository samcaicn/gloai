package com.yunke.tts;
final class VolcanTTSWebSocketClient$runSession$2$handler$1$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.tts.ITTSClient$TTSConfig $config;
    final synthetic String $sessionId;
    final synthetic String $text;
    final synthetic okhttp3.l $ws;
    final synthetic com.yunke.tts.VolcanTTSWebSocketClient this$0;

    public VolcanTTSWebSocketClient$runSession$2$handler$1$1(String p1, com.yunke.tts.VolcanTTSWebSocketClient p2, okhttp3.l p3, String p4, com.yunke.tts.ITTSClient$TTSConfig p5)
    {
        this.$sessionId = p1;
        this.this$0 = p2;
        this.$ws = p3;
        this.$text = p4;
        this.$config = p5;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        com.yunke.tts.VolcanTTSWebSocketClient v0_3 = timber.log.Timber.a.v("TTSWebSocketClient");
        okhttp3.l v1_4 = this.$sessionId;
        String v2_4 = new StringBuilder();
        v2_4.append("Session started: ");
        v2_4.append(v1_4);
        String v2_1 = new Object[0];
        v0_3.a(v2_4.toString(), v2_1);
        com.yunke.tts.VolcanTTSWebSocketClient.m(this.this$0, this.$ws, this.$sessionId, this.$text, this.$config);
        com.yunke.tts.VolcanTTSWebSocketClient.j(this.this$0, this.$ws, this.$sessionId);
        return;
    }
}
