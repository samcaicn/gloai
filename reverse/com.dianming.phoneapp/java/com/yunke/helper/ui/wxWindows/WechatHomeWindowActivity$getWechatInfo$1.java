package com.yunke.helper.ui.wxWindows;
public final class WechatHomeWindowActivity$getWechatInfo$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity a;
    final synthetic String b;

    WechatHomeWindowActivity$getWechatInfo$1(com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        super.onError(p2);
        com.yunke.common.util.a.b(this.a, "获取异常");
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
        com.yunke.common.util.a.b(this.a, "网络异常");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p8)
    {
        String v1_1;
        String v0_2 = com.yunke.util.GsonUtils.a.d(p8);
        String v1_6 = new StringBuilder();
        v1_6.append("entity:  ");
        v1_6.append(v0_2);
        com.yunke.util.j.c("getWxInfoByNickName", v1_6.toString());
        if (p8 == null) {
            v1_1 = 0;
        } else {
            v1_1 = ((com.yunke.common.net.entity.ShenLanWxInfoEntity) p8.getData());
        }
        if (v1_1 == null) {
            this.a.q0(this.b, "");
            return;
        } else {
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$getWechatInfo$1$onSuccess$1(((com.yunke.common.net.entity.ShenLanWxInfoEntity) p8.getData()), this.a, this.b, 0), 3, 0);
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
