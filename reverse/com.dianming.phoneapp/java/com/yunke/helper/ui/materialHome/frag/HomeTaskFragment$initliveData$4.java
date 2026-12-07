package com.yunke.helper.ui.materialHome.frag;
final class HomeTaskFragment$initliveData$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeTaskFragment a;

    HomeTaskFragment$initliveData$4(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.TaskStatsInfoEntity p5)
    {
        if (p5 != 0) {
            com.yunke.view.YunkeNumberTextView v0_4 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.o(this.a);
            String v1_0 = 0;
            if (v0_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_4 = 0;
            }
            v0_4.tvCurrentCount.setText(String.valueOf(p5.getUnfinished()));
            com.yunke.view.YunkeNumberTextView v0_2 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.o(this.a);
            if (v0_2 != null) {
                v1_0 = v0_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_0.tvAccumulateCount.setText(String.valueOf(p5.getCompleted()));
            if (p5.getUnfinished() == 0) {
                com.yunke.helper.autoTask.FailedTaskCacheManager.i();
            }
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.TaskStatsInfoEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
