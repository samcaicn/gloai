package com.yunke.tts;
final class VolcanTTSWebSocketClient$runSession$2$handler$1$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.tts.ITTSClient$TTSConfig $config;
    final synthetic kotlinx.coroutines.l $continuation;
    final synthetic String $sessionId;
    final synthetic com.yunke.tts.VolcanTTSWebSocketClient$a $this_apply;
    final synthetic com.yunke.tts.VolcanTTSWebSocketClient this$0;

    public VolcanTTSWebSocketClient$runSession$2$handler$1$2(String p1, com.yunke.tts.VolcanTTSWebSocketClient p2, kotlinx.coroutines.l p3, com.yunke.tts.ITTSClient$TTSConfig p4, com.yunke.tts.VolcanTTSWebSocketClient$a p5)
    {
        this.$sessionId = p1;
        this.this$0 = p2;
        this.$continuation = p3;
        this.$config = p4;
        this.$this_apply = p5;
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
        com.yunke.tts.VolcanTTSWebSocketClient$a v0_4 = timber.log.Timber.a.v("TTSWebSocketClient");
        int v1_3 = this.$sessionId;
        com.yunke.tts.VolcanTTSWebSocketClient v2_4 = new StringBuilder();
        v2_4.append("Session finished: ");
        v2_4.append(v1_3);
        com.yunke.tts.VolcanTTSWebSocketClient v2_1 = new Object[0];
        v0_4.a(v2_4.toString(), v2_1);
        com.yunke.tts.VolcanTTSWebSocketClient.n(this.this$0, 0);
        com.yunke.tts.VolcanTTSWebSocketClient.e(this.this$0, this.$continuation, this.$config, this.$this_apply.a(), this.$this_apply.g(), this.$this_apply.f());
        return;
    }
}
