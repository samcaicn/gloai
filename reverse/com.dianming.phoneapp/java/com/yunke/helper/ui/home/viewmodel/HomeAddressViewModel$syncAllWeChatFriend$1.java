package com.yunke.helper.ui.home.viewmodel;
public final class HomeAddressViewModel$syncAllWeChatFriend$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.home.viewmodel.HomeAddressViewModel a;
    final synthetic boolean b;

    HomeAddressViewModel$syncAllWeChatFriend$1(com.yunke.helper.ui.home.viewmodel.HomeAddressViewModel p1, boolean p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.common.net.entity.SyncTimeFriendDataListEntity p3)
    {
        super.onError(p3);
        com.yunke.util.LogUtils v3_7 = com.yunke.util.GsonUtils.a.d(p3);
        String v0_6 = new StringBuilder();
        v0_6.append("奥利给---同步微信好友列表");
        v0_6.append(v3_7);
        com.yunke.util.j.c("wxz", v0_6.toString());
        if (this.a.f()) {
            com.yunke.util.LogUtils.a.c("---重复进入222");
            return;
        } else {
            this.a.j(this.b);
            this.a.p(1);
            return;
        }
    }

    public void b(com.yunke.common.net.entity.SyncTimeFriendDataListEntity p3)
    {
        com.yunke.util.LogUtils v3_4 = com.yunke.util.GsonUtils.a.d(p3);
        String v0_6 = new StringBuilder();
        v0_6.append("奥利给---同步微信好友列表");
        v0_6.append(v3_4);
        com.yunke.util.j.c("wxz", v0_6.toString());
        if (this.a.f()) {
            com.yunke.util.LogUtils.a.c("---重复进入111");
            return;
        } else {
            this.a.j(this.b);
            this.a.p(1);
            return;
        }
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.common.net.entity.SyncTimeFriendDataListEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.LogUtils v2_8 = com.yunke.util.GsonUtils.a.d(p3.getMessage());
        String v3_2 = new StringBuilder();
        v3_2.append("奥利给---同步微信好友列表");
        v3_2.append(v2_8);
        com.yunke.util.j.c("wxz", v3_2.toString());
        if (this.a.f()) {
            com.yunke.util.LogUtils.a.c("---重复进入333");
            return;
        } else {
            this.a.j(this.b);
            this.a.p(1);
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.SyncTimeFriendDataListEntity) p1));
        return;
    }
}
