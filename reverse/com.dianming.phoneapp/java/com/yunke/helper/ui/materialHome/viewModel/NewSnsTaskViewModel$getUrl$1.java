package com.yunke.helper.ui.materialHome.viewModel;
public final class NewSnsTaskViewModel$getUrl$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel a;

    NewSnsTaskViewModel$getUrl$1(com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p2)
    {
        super.onError(p2);
        this.a.c().setValue(0);
        com.yunke.helper.util.f.a("上传失败，请稍后重试！");
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p2)
    {
        if ((p2 != null) && ((p2.getData() != null) && (p2.getData().size() > 0))) {
            this.a.c().setValue(p2.getData());
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        this.a.c().setValue(0);
        com.yunke.helper.util.f.a("网络异常！");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
