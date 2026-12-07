package com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel;
public final class AiTaskQueueListViewModel$postWxVideoCommentSetting$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiTaskQueueListViewModel a;

    AiTaskQueueListViewModel$postWxVideoCommentSetting$1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiTaskQueueListViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        super.onError(p2);
        if (p2 != null) {
            this.a.e().setValue(p2.getMessage());
            return;
        } else {
            return;
        }
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        if (p2 != null) {
            this.a.e().setValue("");
        }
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
        this.a.e().setValue("失败");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
