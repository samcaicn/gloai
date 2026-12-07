package com.yunke.rpa.business;
final class RPAManager$startCheckLiveStop$1$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;

    public RPAManager$startCheckLiveStop$1$1(com.yunke.api.live.model.LiveInfo p1)
    {
        this.$liveInfo = p1;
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
        long v0_2 = this.$liveInfo.getTaskInfo().getTaskId();
        String v2_1 = this.$liveInfo.getLiveTaskId();
        if (v2_1 == null) {
            v2_1 = "";
        }
        com.yunke.rpa.business.scripts.tiktok.b.c(v0_2, v2_1);
        return;
    }
}
