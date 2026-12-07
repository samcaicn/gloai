package com.yunke.rpa.business;
final class RPAManager$startLive$4 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic boolean $choosePhoto;
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    final synthetic String $title;

    public RPAManager$startLive$4(com.yunke.api.live.model.LiveInfo p1, String p2, boolean p3)
    {
        this.$liveInfo = p1;
        this.$title = p2;
        this.$choosePhoto = p3;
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
        String v0_1 = com.yunke.base.YKAppContext.Companion.getContext();
        long v2 = this.$liveInfo.getTaskInfo().getTaskId();
        com.yunke.rpa.business.RPAManager$startLive$4$1 v1_0 = this.$liveInfo.getLiveTaskId();
        if (v1_0 == null) {
            v1_0 = "";
        }
        String v4 = v1_0;
        String v5 = this.$title;
        boolean v6 = this.$choosePhoto;
        com.yunke.rpa.business.RPAManager$startLive$4$1 v1_2 = new com.yunke.rpa.business.RPAManager$startLive$4$1(this.$liveInfo);
        com.yunke.rpa.business.RPAManager$startLive$4$2 v8_1 = new com.yunke.rpa.business.RPAManager$startLive$4$2(this.$liveInfo);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v4, "liveTaskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v5, "title");
        com.yunke.rpa.business.scripts.wechatvideo.g.e();
        com.yunke.rpa.business.scripts.wechatvideo.g.d = 0;
        com.yunke.rpa.business.scripts.wechatvideo.g.e = Long.valueOf(v2);
        com.yunke.rpa.business.scripts.wechatvideo.g.f = v4;
        com.yunke.rpa.business.scripts.wechatvideo.a v9_1 = new com.yunke.rpa.business.scripts.wechatvideo.a();
        com.yunke.rpa.business.scripts.c.c("com.tencent.mm");
        v9_1.start();
        if (!com.yunke.rpa.business.scripts.wechatvideo.f.e(v2, v4, v5, v6, 0, v8_1, v9_1)) {
            v9_1.a = 1;
            if (!v9_1.isInterrupted()) {
                v9_1.interrupt();
            }
            timber.log.Timber$a v11 = timber.log.Timber.a;
            com.yunke.rpa.business.RPAManager$startLive$4$1 v7_4 = new Object[0];
            v11.a("第一次开播失败, 重试", v7_4);
            com.yunke.rpa.business.scripts.wechatvideo.a v9_4 = new com.yunke.rpa.business.scripts.wechatvideo.a();
            com.yunke.rpa.business.scripts.c.c("com.tencent.mm");
            v9_4.start();
            if (!com.yunke.rpa.business.scripts.wechatvideo.f.e(v2, v4, v5, v6, v1_2, v8_1, v9_4)) {
                v9_4.a = 1;
                if (!v9_4.isInterrupted()) {
                    v9_4.interrupt();
                }
                Object[] v12_6 = new Object[0];
                v11.a("开播失败", v12_6);
                com.yunke.rpa.business.scripts.wechatvideo.g.e();
            }
        }
        return;
    }
}
