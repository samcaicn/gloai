package com.yunke.helper.ui.tiktok.viewmodel;
public final class TiktokTokerVideoVM$taskConfigUpdate$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM a;

    TiktokTokerVideoVM$taskConfigUpdate$1(com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        super.onError(p2);
        this.a.k().setValue(Boolean.FALSE);
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        this.a.k().setValue(Boolean.TRUE);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        this.a.k().setValue(Boolean.FALSE);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
