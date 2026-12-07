package com.yunke.helper.ui.tiktok.viewmodel;
public final class TiktokTokerVideoVM$getWebViewUrl$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM a;

    TiktokTokerVideoVM$getWebViewUrl$1(com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM p1)
    {
        this.a = p1;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p1)
    {
        super.onError(p1);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        androidx.lifecycle.MutableLiveData v0_3 = com.yunke.util.LogUtils.a;
        v0_3.c("--111");
        if (p3.getData() == null) {
            v0_3.c("--333");
            return;
        } else {
            v0_3.c("--222");
            this.a.m().setValue(p3.getData());
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
