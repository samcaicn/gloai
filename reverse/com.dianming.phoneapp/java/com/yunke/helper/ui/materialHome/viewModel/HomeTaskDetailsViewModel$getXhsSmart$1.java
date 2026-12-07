package com.yunke.helper.ui.materialHome.viewModel;
public final class HomeTaskDetailsViewModel$getXhsSmart$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeTaskDetailsViewModel a;

    HomeTaskDetailsViewModel$getXhsSmart$1(com.yunke.helper.ui.materialHome.viewModel.HomeTaskDetailsViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p3)
    {
        super.onError(p3);
        com.yunke.helper.utils.MutableLiveDataStatus v3_4 = com.yunke.util.GsonUtils.a.d(p3);
        Integer v0_5 = new StringBuilder();
        v0_5.append("----onError---");
        v0_5.append(v3_4);
        v0_5.append("-");
        com.yunke.util.j.c("小红书配图", v0_5.toString());
        this.a.w().setValue(Integer.valueOf(-1));
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p4)
    {
        Integer v0_3 = com.yunke.util.GsonUtils.a.d(p4);
        String v1_2 = new StringBuilder();
        v1_2.append("----onSuccess---");
        v1_2.append(v0_3);
        v1_2.append("-");
        com.yunke.util.j.c("小红书配图", v1_2.toString());
        if (p4 == null) {
            this.a.w().setValue(Integer.valueOf(3));
            return;
        } else {
            this.a.w().setValue(Integer.valueOf(1));
            return;
        }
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
        com.yunke.util.j.c("小红书配图", "----onFailure---");
        this.a.w().setValue(Integer.valueOf(-2));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
