package com.yunke.helper.ui.home.viewmodel;
public final class MainViewModel$fetchFallbackMenu$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.home.viewmodel.MainViewModel a;

    MainViewModel$fetchFallbackMenu$1(com.yunke.helper.ui.home.viewmodel.MainViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p1)
    {
        super.onError(p1);
        com.yunke.helper.ui.home.viewmodel.MainViewModel.a(this.a);
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        String v0_3 = p3.getData();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "body.data");
        if (v0_3.isEmpty()) {
            com.yunke.helper.ui.home.viewmodel.MainViewModel.a(this.a);
            return;
        } else {
            com.yunke.common.utils.b0.s("KEY_NEW_FUNCTION_SETTING", com.yunke.util.GsonUtils.a.d(p3.getData()));
            com.yunke.helper.utils.j.c(p3.getData());
            return;
        }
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
        com.yunke.helper.ui.home.viewmodel.MainViewModel.a(this.a);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
