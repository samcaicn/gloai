package com.yunke.helper.ui.materialHome.viewModel;
public final class HomeTaskDetailsViewModel$loadTaskData$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeTaskDetailsViewModel a;

    HomeTaskDetailsViewModel$loadTaskData$1(com.yunke.helper.ui.materialHome.viewModel.HomeTaskDetailsViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p3)
    {
        com.yunke.util.GsonUtils.a.d(p3);
        if ((p3 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(p3.getCode(), "10000"))) {
            this.a.o().setError("任务已删除");
        }
        super.onError(p3);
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
        this.a.o().setError("加载异常");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        com.yunke.helper.ui.materialHome.viewModel.HomeTaskDetailsViewModel v0_3 = this.a.o();
        x2.b v1 = p4.getData();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "body.data");
        v0_3.setValueState(v1);
        com.yunke.helper.ui.materialHome.viewModel.HomeTaskDetailsViewModel v0_1 = this.a;
        com.yunke.common.net.entity.TaskEntity v4_1 = p4.getData();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "body.data");
        v0_1.p(((com.yunke.common.net.entity.TaskEntity) v4_1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
