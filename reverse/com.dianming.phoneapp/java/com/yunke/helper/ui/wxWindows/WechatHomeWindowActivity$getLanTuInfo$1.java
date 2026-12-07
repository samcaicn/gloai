package com.yunke.helper.ui.wxWindows;
public final class WechatHomeWindowActivity$getLanTuInfo$1 extends com.yunke.net.a {
    final synthetic String a;
    final synthetic com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity b;
    final synthetic String c;

    WechatHomeWindowActivity$getLanTuInfo$1(String p1, com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity p2, String p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p5)
    {
        int v5_1;
        super.onError(p5);
        com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity v0_4 = com.yunke.util.GsonUtils.a.d(p5);
        String v1_1 = this.a;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("--getLanTuInfo--onError--");
        v2_1.append(v0_4);
        v2_1.append("--friendWxNickname--");
        v2_1.append(v1_1);
        com.yunke.util.j.d(v2_1.toString());
        if (p5 == 0) {
            v5_1 = 0;
        } else {
            v5_1 = ((com.yunke.common.net.entity.LanTuInfoEntity) p5.getData());
        }
        this.b.p0(v5_1, this.c);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.j.d("--getLanTuInfo--onFailure");
        com.yunke.common.util.a.b(this.b, "网络异常");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        int v5_1;
        com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity v0_3 = com.yunke.util.GsonUtils.a.d(p5);
        String v1_1 = this.a;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("--getLanTuInfo--onSuccess--");
        v2_1.append(v0_3);
        v2_1.append("--friendWxNickname--");
        v2_1.append(v1_1);
        com.yunke.util.j.d(v2_1.toString());
        if (p5 == 0) {
            v5_1 = 0;
        } else {
            v5_1 = ((com.yunke.common.net.entity.LanTuInfoEntity) p5.getData());
        }
        this.b.p0(v5_1, this.c);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
