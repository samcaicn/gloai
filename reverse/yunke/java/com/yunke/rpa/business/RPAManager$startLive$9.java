package com.yunke.rpa.business;
final class RPAManager$startLive$9 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic boolean $choosePhoto;
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    final synthetic String $title;

    public RPAManager$startLive$9(com.yunke.api.live.model.LiveInfo p1, String p2, boolean p3)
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
        timber.log.Timber$b v0_1 = com.yunke.base.YKAppContext.Companion.getContext();
        long v2 = this.$liveInfo.getTaskInfo().getTaskId();
        String v1_0 = this.$liveInfo.getLiveTaskId();
        if (v1_0 == null) {
            v1_0 = "";
        }
        String v1_3;
        String v4 = v1_0;
        String v5 = this.$title;
        boolean v6 = this.$choosePhoto;
        String v1_2 = this.$liveInfo.getShopCarRule();
        if (v1_2 == null) {
            v1_3 = -1;
        } else {
            v1_3 = v1_2.getType();
        }
        int v7 = v1_3;
        String v1_5 = new com.yunke.rpa.business.RPAManager$startLive$9$1(this.$liveInfo);
        com.yunke.rpa.business.RPAManager$startLive$9$2 v9_1 = new com.yunke.rpa.business.RPAManager$startLive$9$2(this.$liveInfo);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v4, "liveTaskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v5, "title");
        com.yunke.rpa.business.scripts.xhs.f.k();
        com.yunke.rpa.business.scripts.xhs.f.j = 0;
        com.yunke.rpa.business.scripts.xhs.f.e = v4;
        com.yunke.rpa.business.scripts.xhs.e v10_1 = new com.yunke.rpa.business.scripts.xhs.e();
        com.yunke.rpa.business.scripts.xhs.f.g = v10_1;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v10_1);
        if (!com.yunke.rpa.business.scripts.xhs.f.f(v2, v4, v5, v6, v7, 0, v9_1, v10_1)) {
            com.yunke.rpa.business.scripts.xhs.f.l();
            timber.log.Timber$b v0_3 = timber.log.Timber.a;
            com.yunke.rpa.business.scripts.xhs.e v10_2 = new Object[0];
            v0_3.v("XHS").a("第一次开播失败，重试", v10_2);
            com.yunke.rpa.business.scripts.xhs.e v10_4 = new com.yunke.rpa.business.scripts.xhs.e();
            com.yunke.rpa.business.scripts.xhs.f.g = v10_4;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v10_4);
            if (!com.yunke.rpa.business.scripts.xhs.f.f(v2, v4, v5, v6, v7, v1_5, v9_1, v10_4)) {
                Object[] v13_6 = new Object[0];
                v0_3.v("XHS").a("第二次开播失败，重试", v13_6);
                com.yunke.rpa.business.scripts.xhs.f.l();
                com.yunke.rpa.business.scripts.xhs.f.k();
            }
        }
        return;
    }
}
