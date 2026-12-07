package com.yunke.rpa.business;
final class RPAManager$startLive$6 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic boolean $choosePhoto;
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    final synthetic String $title;

    public RPAManager$startLive$6(com.yunke.api.live.model.LiveInfo p1, String p2, boolean p3)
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
        timber.log.Timber$a v0_1 = com.yunke.base.YKAppContext.Companion.getContext();
        String v2_1 = this.$liveInfo.getTaskInfo().getTaskId();
        boolean v1_0 = this.$liveInfo.getLiveTaskId();
        if (!v1_0) {
            v1_0 = "";
        }
        int v7;
        String v4 = v1_0;
        String v6 = this.$title;
        boolean v5 = this.$choosePhoto;
        if (this.$liveInfo.getShopCarRule() == null) {
            v7 = 0;
        } else {
            v7 = 1;
        }
        boolean v1_4 = new com.yunke.rpa.business.RPAManager$startLive$6$1(this.$liveInfo);
        com.yunke.rpa.business.RPAManager$startLive$6$2 v9_1 = new com.yunke.rpa.business.RPAManager$startLive$6$2(this.$liveInfo);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v4, "liveTaskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v6, "title");
        com.yunke.rpa.business.scripts.kuaishou.d.e = 0;
        com.yunke.rpa.business.scripts.kuaishou.d.a = 0;
        com.yunke.rpa.business.scripts.kuaishou.d.b = 0;
        com.yunke.rpa.business.scripts.kuaishou.d.d = 0;
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
        com.yunke.rpa.business.scripts.kuaishou.d.c = 0;
        com.yunke.rpa.business.scripts.kuaishou.d.b = v4;
        com.yunke.rpa.business.scripts.kuaishou.c v10_1 = new com.yunke.rpa.business.scripts.kuaishou.c();
        if (!com.yunke.rpa.business.scripts.kuaishou.d.e(v2_1, v4, v5, v6, v7, 0, v9_1, v10_1)) {
            v10_1.a = 1;
            if (!v10_1.isInterrupted()) {
                v10_1.interrupt();
            }
            timber.log.Timber$a v0_4 = timber.log.Timber.a;
            com.yunke.rpa.business.RPAManager$startLive$6$1 v8_2 = new Object[0];
            v0_4.k("第一次开播失败，重试", v8_2);
            com.yunke.rpa.business.scripts.kuaishou.c v10_4 = new com.yunke.rpa.business.scripts.kuaishou.c();
            if (!com.yunke.rpa.business.scripts.kuaishou.d.e(v2_1, v4, v5, v6, v7, v1_4, v9_1, v10_4)) {
                v10_4.a = 1;
                if (!v10_4.isInterrupted()) {
                    v10_4.interrupt();
                }
                com.yunke.rpa.business.scripts.kuaishou.d.e = 0;
                com.yunke.rpa.business.scripts.kuaishou.d.a = 0;
                com.yunke.rpa.business.scripts.kuaishou.d.b = 0;
                com.yunke.rpa.business.scripts.kuaishou.d.d = 0;
                com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
                com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
                Object[] v13_6 = new Object[0];
                v0_4.k("提交开播失败日志", v13_6);
            }
            Object[] v13_7 = new Object[0];
            v0_4.a("提交开播失败日志", v13_7);
        }
        return;
    }
}
