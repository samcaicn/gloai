package com.yunke.rpa.business;
final class RPAManager$startLive$8 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic boolean $choosePhoto;
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    final synthetic String $title;

    public RPAManager$startLive$8(com.yunke.api.live.model.LiveInfo p1, String p2, boolean p3)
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
        com.yunke.rpa.business.scripts.mt.c v0_3 = this.$liveInfo.getTaskInfo().getTaskId();
        timber.log.Timber$a v2_0 = this.$liveInfo.getLiveTaskId();
        if (v2_0 == null) {
            v2_0 = "";
        }
        int v4_2;
        String v3 = this.$title;
        int v4_1 = this.$liveInfo.getShopCarRule();
        if (v4_1 == 0) {
            v4_2 = -1;
        } else {
            v4_2 = v4_1.getType();
        }
        boolean v5 = this.$choosePhoto;
        com.yunke.rpa.business.RPAManager$startLive$8$1 v6_1 = new com.yunke.rpa.business.RPAManager$startLive$8$1(this.$liveInfo);
        com.yunke.rpa.business.RPAManager$startLive$8$2 v7_2 = new com.yunke.rpa.business.RPAManager$startLive$8$2(this.$liveInfo);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v2_0, "liveTaskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v3, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v7_2, "onSuccess");
        com.yunke.rpa.business.scripts.mt.b.c = 0;
        com.yunke.rpa.business.scripts.mt.b.d = 0;
        com.yunke.rpa.business.scripts.mt.b.e = 0;
        com.yunke.rpa.business.scripts.mt.b.i.clear();
        com.yunke.rpa.business.scripts.mt.b.b = 0;
        com.yunke.rpa.business.scripts.mt.b.f = 0;
        com.yunke.rpa.business.scripts.mt.b.g = 0;
        com.yunke.rpa.business.scripts.mt.f.a.setValue(0);
        com.yunke.rpa.business.scripts.mt.b.h = 0;
        com.yunke.rpa.business.scripts.mt.b.g = v2_0;
        com.yunke.rpa.business.scripts.mt.b.f = new com.yunke.rpa.business.scripts.mt.a(v0_3, v2_0);
        com.yunke.rpa.business.scripts.mt.c v0_4 = new com.yunke.rpa.business.scripts.mt.c();
        if (!com.yunke.rpa.business.scripts.mt.b.e(v0_4, v3, v4_2, v5, 0)) {
            timber.log.Timber$a v2_6 = timber.log.Timber.a;
            Object[] v13 = new Object[0];
            v2_6.a("第一次开播失败", v13);
            v0_4.a = 1;
            if (!v0_4.isInterrupted()) {
                v0_4.interrupt();
            }
            com.yunke.rpa.business.scripts.mt.c v12_3 = new com.yunke.rpa.business.scripts.mt.c();
            if (!com.yunke.rpa.business.scripts.mt.b.e(v12_3, v3, v4_2, v5, v6_1)) {
                Object[] v14_10 = new Object[0];
                v2_6.a("第二次开播失败", v14_10);
            } else {
                v7_2.invoke();
                com.yunke.rpa.business.scripts.mt.c v0_7 = com.yunke.rpa.business.scripts.mt.b.f;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_7);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter("com.meituan.mliveanchor", "packageName");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_7, "delegate");
                com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v0_7;
                com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = "com.meituan.mliveanchor";
                com.yunke.rpa.business.scripts.mt.b.b = 1;
                com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(1);
                Object[] v14_11 = new Object[0];
                v2_6.a("开始直播成功", v14_11);
            }
            v0_4 = v12_3;
        } else {
            v7_2.invoke();
            timber.log.Timber$a v2_8 = com.yunke.rpa.business.scripts.mt.b.f;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_8);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter("com.meituan.mliveanchor", "packageName");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v2_8, "delegate");
            com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v2_8;
            com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = "com.meituan.mliveanchor";
            com.yunke.rpa.business.scripts.mt.b.b = 1;
            com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(1);
            Object[] v14_1 = new Object[0];
            timber.log.Timber.a.a("开始直播成功", v14_1);
        }
        v0_4.a = 1;
        if (!v0_4.isInterrupted()) {
            v0_4.interrupt();
        }
        return;
    }
}
