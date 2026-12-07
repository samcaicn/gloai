package com.yunke.rpa.business;
final class RPAManager$startLive$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic boolean $choosePhoto;
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    final synthetic String $title;

    public RPAManager$startLive$1(com.yunke.api.live.model.LiveInfo p1, String p2, boolean p3)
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
        boolean v1_1 = this.$liveInfo.getTaskInfo().getTaskId();
        timber.log.Timber$b v0_1 = this.$liveInfo.getLiveTaskId();
        if (v0_1 == null) {
            v0_1 = "";
        }
        boolean v4_2;
        String v3 = this.$title;
        boolean v4_1 = this.$liveInfo.getShopCarRule();
        if (!v4_1) {
            v4_2 = -1;
        } else {
            v4_2 = v4_1.getType();
        }
        timber.log.Timber$a v5_0 = v4_2;
        boolean v4_3 = this.$choosePhoto;
        com.yunke.rpa.business.RPAManager$startLive$1$2 v6_2 = this.$liveInfo.getTaskInfo().getRatioType();
        com.yunke.rpa.business.RPAManager$startLive$1$1 v10_1 = new com.yunke.rpa.business.RPAManager$startLive$1$1(this.$liveInfo);
        com.yunke.rpa.business.RPAManager$startLive$1$2 v8_1 = new com.yunke.rpa.business.RPAManager$startLive$1$2(this.$liveInfo);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_1, "liveTaskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v3, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v6_2, "ratioType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v8_1, "onSuccess");
        com.yunke.rpa.business.scripts.douyin.m.u();
        com.yunke.rpa.business.scripts.douyin.m.j = 0;
        com.yunke.rpa.business.scripts.douyin.m.h = Long.valueOf(v1_1);
        com.yunke.rpa.business.scripts.douyin.m.i = v0_1;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.rpa.business.scripts.douyin.m.r(), "com.ss.android.ugc.aweme")) {
            timber.log.Timber$b v0_8 = v10_1;
            com.yunke.rpa.business.scripts.douyin.a v7_7 = new com.yunke.rpa.business.scripts.douyin.a(com.yunke.rpa.business.scripts.douyin.m.r());
            com.yunke.rpa.business.scripts.douyin.m.e = v7_7;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_7);
            if (!com.yunke.rpa.business.scripts.douyin.m.k(v1_1, v3, v4_3, 0, v8_1, v7_7)) {
                timber.log.Timber$a v9_3 = timber.log.Timber.a;
                com.yunke.rpa.business.RPAManager$startLive$1$2 v6_4 = new Object[0];
                v9_3.v("DY").a("第一次开播失败，重试", v6_4);
                com.yunke.rpa.business.scripts.douyin.m.v();
                com.yunke.rpa.business.scripts.douyin.a v7_9 = new com.yunke.rpa.business.scripts.douyin.a(com.yunke.rpa.business.scripts.douyin.m.r());
                com.yunke.rpa.business.scripts.douyin.m.e = v7_9;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v7_9);
                if (!com.yunke.rpa.business.scripts.douyin.m.k(v1_1, v3, v4_3, v0_8, v8_1, v7_9)) {
                    com.yunke.rpa.business.scripts.douyin.m.u();
                    com.yunke.rpa.business.scripts.douyin.m.v();
                    Object[] v14_8 = new Object[0];
                    v9_3.v("DY").a("提交开播失败日志", v14_8);
                }
            }
        } else {
            com.yunke.rpa.business.scripts.douyin.m.t();
            timber.log.Timber$a v9_5 = new com.yunke.rpa.business.scripts.douyin.a(com.yunke.rpa.business.scripts.douyin.m.r());
            com.yunke.rpa.business.scripts.douyin.m.e = v9_5;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v9_5);
            if (!com.yunke.rpa.business.scripts.douyin.m.j(v1_1, v3, v4_3, v5_0, v6_2, 0, v8_1, v9_5)) {
                com.yunke.rpa.business.scripts.douyin.m.v();
                timber.log.Timber$b v0_3 = timber.log.Timber.a;
                timber.log.Timber$a v9_0 = new Object[0];
                v0_3.v("DY").a("第一次开播失败，重试", v9_0);
                timber.log.Timber$a v9_2 = new com.yunke.rpa.business.scripts.douyin.a(com.yunke.rpa.business.scripts.douyin.m.r());
                com.yunke.rpa.business.scripts.douyin.m.e = v9_2;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v9_2);
                if (!com.yunke.rpa.business.scripts.douyin.m.j(v1_1, v3, v4_3, v5_0, v6_2, v10_1, v8_1, v9_2)) {
                    com.yunke.rpa.business.scripts.douyin.m.u();
                    com.yunke.rpa.business.scripts.douyin.m.v();
                    Object[] v14_1 = new Object[0];
                    v0_3.v("DY").a("提交开播失败日志", v14_1);
                    return;
                }
            }
        }
        return;
    }
}
