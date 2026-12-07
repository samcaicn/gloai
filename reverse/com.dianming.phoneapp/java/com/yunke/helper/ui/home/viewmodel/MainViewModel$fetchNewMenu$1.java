package com.yunke.helper.ui.home.viewmodel;
public final class MainViewModel$fetchNewMenu$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.home.viewmodel.MainViewModel a;

    MainViewModel$fetchNewMenu$1(com.yunke.helper.ui.home.viewmodel.MainViewModel p1)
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
        if (p3 != null) {
            com.yunke.helper.utils.FunctionConfigHelper v0_1 = p3.getData();
            if ((v0_1 != null) && ((v0_1.isEmpty() ^ 1) == 1)) {
                java.util.List v3_1 = p3.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "body.data");
                com.yunke.helper.utils.FunctionConfigHelper.a.o(v3_1);
                return;
            }
        }
        com.yunke.helper.ui.home.viewmodel.MainViewModel.a(this.a);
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
        com.yunke.helper.ui.home.viewmodel.MainViewModel.a(this.a);
        return;
    }

    public void onResponse(retrofit2.Call p2, retrofit2.Response p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "response");
        super.onResponse(p2, p3);
        if (p3.code() == 404) {
            com.yunke.helper.ui.home.viewmodel.MainViewModel.b(this.a);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
