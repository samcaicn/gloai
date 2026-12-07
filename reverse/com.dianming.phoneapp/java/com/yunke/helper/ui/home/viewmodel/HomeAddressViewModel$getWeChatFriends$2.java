package com.yunke.helper.ui.home.viewmodel;
public final class HomeAddressViewModel$getWeChatFriends$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.home.viewmodel.HomeAddressViewModel a;
    final synthetic boolean b;

    HomeAddressViewModel$getWeChatFriends$2(com.yunke.helper.ui.home.viewmodel.HomeAddressViewModel p1, boolean p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        return;
    }

    public void onError(com.yunke.entity.DataEntity p3)
    {
        super.onError(p3);
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        String v0_3 = new StringBuilder();
        v0_3.append("-------");
        v0_3.append(v3_2);
        com.yunke.util.j.c("wxz", v0_3.toString());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        boolean v0_7 = com.yunke.util.GsonUtils.a.d(p4);
        Boolean v1_3 = new StringBuilder();
        v1_3.append("-------");
        v1_3.append(v0_7);
        com.yunke.util.j.c("wxz", v1_3.toString());
        if (p4.getData() != null) {
            String v4_4;
            if (((com.yunke.entity.YunkePageListCountEntity) p4.getData()).getCount() <= 0) {
                v4_4 = 0;
            } else {
                v4_4 = 1;
            }
            this.a.h().setValue(Boolean.valueOf(v4_4));
            if ((this.b) && (v4_4 == null)) {
                com.yunke.helper.util.f.a("暂无数据");
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
