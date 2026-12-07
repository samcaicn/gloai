package com.yunke.live;
final class LiveServiceBridge$showDebugWindow$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic boolean $isShow;
    final synthetic com.yunke.live.LiveServiceBridge this$0;

    public LiveServiceBridge$showDebugWindow$1(com.yunke.live.LiveServiceBridge p1, boolean p2)
    {
        this.this$0 = p1;
        this.$isShow = p2;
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
        k3.b v0_1 = this.this$0.c();
        if (v0_1 != null) {
            v0_1.u(this.$isShow);
        }
        return;
    }
}
