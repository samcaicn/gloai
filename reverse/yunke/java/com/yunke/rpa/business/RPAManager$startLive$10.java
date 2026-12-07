package com.yunke.rpa.business;
final class RPAManager$startLive$10 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic boolean $choosePhoto;
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    final synthetic String $title;

    public RPAManager$startLive$10(com.yunke.api.live.model.LiveInfo p1, String p2, boolean p3)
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
        timber.log.Timber$b v0_6 = this.$liveInfo.getTaskInfo().getTaskId();
        boolean v2_0 = this.$liveInfo.getLiveTaskId();
        if (!v2_0) {
            v2_0 = "";
        }
        Object[] v3_0 = this.$title;
        String v4_1 = this.$liveInfo.getShopCarRule();
        if (v4_1 != null) {
            v4_1.getType();
        }
        String v4_4 = this.$liveInfo.getTaskInfo().getRatioType();
        com.yunke.rpa.business.RPAManager$startLive$10$1 v5_1 = new com.yunke.rpa.business.RPAManager$startLive$10$1(this.$liveInfo);
        com.yunke.rpa.business.RPAManager$startLive$10$2 v6_2 = new com.yunke.rpa.business.RPAManager$startLive$10$2(this.$liveInfo);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v2_0, "liveTaskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v3_0, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v4_4, "ratioType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v6_2, "onSuccess");
        com.yunke.rpa.business.scripts.lazada.e.b();
        com.yunke.rpa.business.scripts.lazada.e.j = 0;
        com.yunke.rpa.business.scripts.lazada.e.f = Long.valueOf(v0_6);
        com.yunke.rpa.business.scripts.lazada.e.g = v2_0;
        timber.log.Timber$b v0_4 = new com.yunke.rpa.business.scripts.lazada.a();
        com.yunke.rpa.business.scripts.lazada.e.d = v0_4;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4);
        if (!com.yunke.rpa.business.scripts.lazada.e.d(0, v6_2, v0_4)) {
            com.yunke.rpa.business.scripts.lazada.e.g();
            timber.log.Timber$b v0_7 = timber.log.Timber.a;
            Object[] v3_1 = new Object[0];
            v0_7.v("lazada").a("第一次开播失败，重试", v3_1);
            boolean v2_4 = new com.yunke.rpa.business.scripts.lazada.a();
            com.yunke.rpa.business.scripts.lazada.e.d = v2_4;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_4);
            if (!com.yunke.rpa.business.scripts.lazada.e.d(v5_1, v6_2, v2_4)) {
                com.yunke.rpa.business.scripts.lazada.e.b();
                com.yunke.rpa.business.scripts.lazada.e.g();
                Object[] v7_7 = new Object[0];
                v0_7.v("lazada").a("提交开播失败日志", v7_7);
            }
        }
        return;
    }
}
