package com.yunke.helper.ui.materialHome.aiWork.viewModel;
public final class AutoReplyViewModel$deleteAutoReply$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel a;
    final synthetic int b;

    AutoReplyViewModel$deleteAutoReply$1(com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        super.onError(p2);
        this.a.q().postValue(Integer.valueOf(6));
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p3)
    {
        this.a.g(this.b, 1);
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
        this.a.q().postValue(Integer.valueOf(4));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
