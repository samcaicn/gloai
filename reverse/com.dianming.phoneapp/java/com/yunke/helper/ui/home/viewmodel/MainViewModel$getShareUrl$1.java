package com.yunke.helper.ui.home.viewmodel;
public final class MainViewModel$getShareUrl$1 extends com.yunke.net.a {

    MainViewModel$getShareUrl$1()
    {
        return;
    }

    public void a(com.yunke.common.net.entity.DataStringEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        String v2_2 = p2.getData();
        String v0_3 = new StringBuilder();
        v0_3.append(v2_2);
        v0_3.append("?phone=");
        com.yunke.common.utils.b0.s("key_share_app_url", v0_3.toString());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.DataStringEntity) p1));
        return;
    }
}
