package com.yunke.rpa.business;
final class RPAManager$startLive$5 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic boolean $choosePhoto;
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    final synthetic String $title;

    public RPAManager$startLive$5(com.yunke.api.live.model.LiveInfo p1, String p2, boolean p3)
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
        boolean v1_0 = this.$liveInfo.getLiveTaskId();
        if (!v1_0) {
            v1_0 = "";
        }
        String v4 = v1_0;
        String v5 = this.$title;
        boolean v6 = this.$choosePhoto;
        boolean v1_2 = new com.yunke.rpa.business.RPAManager$startLive$5$1(this.$liveInfo);
        com.yunke.rpa.business.RPAManager$startLive$5$2 v8_1 = new com.yunke.rpa.business.RPAManager$startLive$5$2(this.$liveInfo);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v4, "liveTaskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v5, "title");
        com.yunke.rpa.business.scripts.pinduoduo.d.a = 0;
        com.yunke.rpa.business.scripts.pinduoduo.d.b = 0;
        String v0_2 = com.yunke.rpa.business.scripts.pinduoduo.b.a;
        v0_2.setValue(0);
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
        com.yunke.rpa.business.scripts.pinduoduo.d.c = 0;
        com.yunke.rpa.business.scripts.pinduoduo.c v9_1 = new com.yunke.rpa.business.scripts.pinduoduo.c();
        if (!com.yunke.rpa.business.scripts.pinduoduo.d.e(v2, v4, v5, v6, 0, v8_1, v9_1)) {
            v9_1.a = 1;
            if (!v9_1.isInterrupted()) {
                v9_1.interrupt();
            }
            timber.log.Timber$a v12 = timber.log.Timber.a;
            com.yunke.rpa.business.RPAManager$startLive$5$1 v7_4 = new Object[0];
            v12.a("第一次开播失败，重试", v7_4);
            com.yunke.rpa.business.scripts.pinduoduo.c v9_4 = new com.yunke.rpa.business.scripts.pinduoduo.c();
            if (!com.yunke.rpa.business.scripts.pinduoduo.d.e(v2, v4, v5, v6, v1_2, v8_1, v9_4)) {
                v9_4.a = 1;
                if (!v9_4.isInterrupted()) {
                    v9_4.interrupt();
                }
                com.yunke.rpa.business.scripts.pinduoduo.d.a = 0;
                com.yunke.rpa.business.scripts.pinduoduo.d.b = 0;
                v0_2.setValue(0);
                com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
                com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
                Object[] v13_6 = new Object[0];
                v12.a("提交开播失败日志", v13_6);
            }
        }
        return;
    }
}
