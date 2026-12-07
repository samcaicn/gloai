package com.yunke.rpa.business;
final class RPAManager$startLive$3 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic boolean $choosePhoto;
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    final synthetic String $title;

    public RPAManager$startLive$3(com.yunke.api.live.model.LiveInfo p1, String p2, boolean p3)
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
        timber.log.Timber$b v0_1 = this.$liveInfo.getPlatformPackage();
        if (v0_1 == null) {
            v0_1 = "com.shopee.id";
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
        String v6_2 = this.$liveInfo.getTaskInfo().getRatioType();
        com.yunke.rpa.business.RPAManager$startLive$3$1 v7_1 = new com.yunke.rpa.business.RPAManager$startLive$3$1(this.$liveInfo);
        com.yunke.rpa.business.RPAManager$startLive$3$2 v8_2 = new com.yunke.rpa.business.RPAManager$startLive$3$2(this.$liveInfo);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_1, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v3_1, "liveTaskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v4, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v6_2, "ratioType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v8_2, "onSuccess");
        com.yunke.rpa.business.scripts.shopee.f.b = v0_1;
        com.yunke.rpa.business.scripts.shopee.f.b();
        com.yunke.rpa.business.scripts.shopee.f.i = 0;
        com.yunke.rpa.business.scripts.shopee.f.g = Long.valueOf(v1_0);
        com.yunke.rpa.business.scripts.shopee.f.h = v3_1;
        timber.log.Timber$b v0_4 = new com.yunke.rpa.business.scripts.shopee.a(com.yunke.rpa.business.scripts.shopee.f.b);
        com.yunke.rpa.business.scripts.shopee.f.e = v0_4;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4);
        if (!com.yunke.rpa.business.scripts.shopee.f.f(v4, v5_2, 0, v8_2, v0_4)) {
            com.yunke.rpa.business.scripts.shopee.f.g();
            timber.log.Timber$b v0_6 = timber.log.Timber.a;
            String v3_2 = new Object[0];
            v0_6.v("DY").a("第一次开播失败，重试", v3_2);
            boolean v2_2 = new com.yunke.rpa.business.scripts.shopee.a(com.yunke.rpa.business.scripts.shopee.f.b);
            com.yunke.rpa.business.scripts.shopee.f.e = v2_2;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_2);
            if (!com.yunke.rpa.business.scripts.shopee.f.f(v4, v5_2, v7_1, v8_2, v2_2)) {
                com.yunke.rpa.business.scripts.shopee.f.b();
                com.yunke.rpa.business.scripts.shopee.f.g();
                Object[] v9_8 = new Object[0];
                v0_6.v("DY").a("提交开播失败日志", v9_8);
            }
        }
        return;
    }
}
