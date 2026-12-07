package com.yunke.helper.ui.materialHome;
final class HomeTaskDetailsActivity$initLiveData$10 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity a;

    HomeTaskDetailsActivity$initLiveData$10(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p11)
    {
        if (p11 != null) {
            android.widget.TextView v0_0 = this.a;
            java.util.List v1_2 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.M(v0_0);
            String v2_0 = 0;
            if (v1_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_2 = 0;
            }
            v1_2.tvTaskTypeL.setVisibility(0);
            java.util.List v1_0 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.M(v0_0);
            if (v1_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_0 = 0;
            }
            v1_0.tvTaskInfo.setVisibility(0);
            android.widget.TextView v0_1 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.M(v0_0);
            if (v0_1 != null) {
                v2_0 = v0_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2_0.tvTaskInfo.setText(kotlin.collections.CollectionsKt.joinToString$default(p11, ",", 0, 0, 0, 0, com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initLiveData$10$1$1.a, 30, 0));
        }
        return;
    }
}
