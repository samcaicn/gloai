package com.yunke.helper.ui.materialHome.viewModel;
public final class NewGroupTaskViewModel$newTask$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.NewGroupTaskViewModel a;

    NewGroupTaskViewModel$newTask$1(com.yunke.helper.ui.materialHome.viewModel.NewGroupTaskViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        androidx.lifecycle.MediatorLiveData v2_1;
        if (p2 == null) {
            v2_1 = 0;
        } else {
            v2_1 = p2.getMessage();
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_1, "操作成功")) {
            this.a.b().setValue(Integer.valueOf(-1));
            return;
        } else {
            this.a.b().setValue(Integer.valueOf(1));
            return;
        }
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        this.a.b().setValue(Integer.valueOf(1));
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
        this.a.b().setValue(Integer.valueOf(0));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
