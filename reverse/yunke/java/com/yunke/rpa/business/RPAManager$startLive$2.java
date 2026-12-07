package com.yunke.rpa.business;
final class RPAManager$startLive$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic boolean $choosePhoto;
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    final synthetic String $title;

    public RPAManager$startLive$2(com.yunke.api.live.model.LiveInfo p1, String p2, boolean p3)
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
        timber.log.Timber$a v0_1 = this.$liveInfo.getPlatformPackage();
        if (v0_1 == null) {
            v0_1 = "com.zhiliaoapp.musically";
        }
        String v1_0 = this.$liveInfo.getTaskInfo().getTaskId();
        String v3_1 = this.$liveInfo.getLiveTaskId();
        if (v3_1 == null) {
            v3_1 = "";
        }
        String v4 = this.$title;
        boolean v5_1 = this.$liveInfo.getShopCarRule();
        if (v5_1) {
            v5_1.getType();
        }
        boolean v5_2 = this.$choosePhoto;
        com.yunke.rpa.business.RPAManager$startLive$2$1 v6_1 = new com.yunke.rpa.business.RPAManager$startLive$2$1(this.$liveInfo);
        com.yunke.rpa.business.RPAManager$startLive$2$2 v7_2 = new com.yunke.rpa.business.RPAManager$startLive$2$2(this.$liveInfo);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_1, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v3_1, "liveTaskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v4, "title");
        com.yunke.rpa.business.scripts.tiktok.b.k();
        com.yunke.rpa.business.scripts.tiktok.b.h = 0;
        com.yunke.rpa.business.scripts.tiktok.b.a = v0_1;
        com.yunke.rpa.business.scripts.tiktok.b.f = new com.yunke.rpa.business.scripts.tiktok.c(v1_0, v3_1);
        timber.log.Timber$a v0_5 = new com.yunke.rpa.business.scripts.tiktok.a(com.yunke.rpa.business.scripts.tiktok.b.a);
        com.yunke.rpa.business.scripts.tiktok.b.g = v0_5;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5);
        if (!com.yunke.rpa.business.scripts.tiktok.b.i(v4, v5_2, 0, v7_2, v0_5)) {
            timber.log.Timber$a v0_7 = com.yunke.rpa.business.scripts.tiktok.b.g;
            if (v0_7 != null) {
                v0_7.b = 1;
                if (!v0_7.isInterrupted()) {
                    Thread.interrupted();
                }
            }
            com.yunke.rpa.business.scripts.tiktok.b.g = 0;
            timber.log.Timber$a v0_9 = timber.log.Timber.a;
            String v1_4 = new Object[0];
            v0_9.a("第一次开播失败，重试", v1_4);
            String v1_6 = new com.yunke.rpa.business.scripts.tiktok.a(com.yunke.rpa.business.scripts.tiktok.b.a);
            com.yunke.rpa.business.scripts.tiktok.b.g = v1_6;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_6);
            if (!com.yunke.rpa.business.scripts.tiktok.b.i(v4, v5_2, v6_1, v7_2, v1_6)) {
                com.yunke.rpa.business.scripts.tiktok.b.k();
                Object[] v8_6 = new Object[0];
                v0_9.a("提交开播失败日志", v8_6);
            }
        }
        return;
    }
}
