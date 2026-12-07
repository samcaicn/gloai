package com.yunke.helper.ui.wxWindows.viewModel;
public final class AwtCustomersViewModel$getCustomersUrl$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.wxWindows.viewModel.AwtCustomersViewModel a;
    final synthetic android.content.Context b;

    AwtCustomersViewModel$getCustomersUrl$1(com.yunke.helper.ui.wxWindows.viewModel.AwtCustomersViewModel p1, android.content.Context p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p3)
    {
        super.onError(p3);
        this.a.b().setValue(0);
        com.yunke.common.util.a.b(this.b, "失败，请稍后重试！");
        String v3_1 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("WindowContactInfo--getAwtUrl onError");
        v0_2.append(v3_1);
        com.yunke.util.j.d(v0_2.toString());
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
        com.yunke.util.LogUtils.a.c("---getCustomersUrl333");
        com.yunke.util.j.c("wxz", "WindowContactInfo--getAwtUrl 网络错误");
        this.a.b().setValue(0);
        com.yunke.common.util.a.b(this.b, "网络异常，请检查网络设置");
        this.a.c().setValue(Boolean.FALSE);
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        if ((p4 == null) || (p4.getData() == null)) {
            com.yunke.util.LogUtils.a.c("---getCustomersUrl1111111");
            return;
        } else {
            androidx.lifecycle.MutableLiveData v0_0 = com.yunke.util.GsonUtils.a.d(p4.getData());
            String v1_2 = new StringBuilder();
            v1_2.append("getCustomersUrl--onSuccess ");
            v1_2.append(v0_0);
            com.yunke.util.j.c("wxz", v1_2.toString());
            this.a.b().setValue(((com.yunke.common.net.entity.AwtPhonesEntity) p4.getData()).getList());
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
