package com.yunke.helper.ui.materialHome;
final class HomeTaskDetailsActivity$initLiveData$8$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity a;

    HomeTaskDetailsActivity$initLiveData$8$1(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        int v2_2;
        com.yunke.repository.model.TiktokTaskConfigModel v1_1 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.N(this.a);
        int v2_1 = ((com.yunke.common.net.entity.TaskEntity) com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.R(this.a).o().getValue());
        if (v2_1 == 0) {
            v2_2 = 0;
        } else {
            v2_2 = v2_1.getTaskKey();
        }
        return Boolean.valueOf(com.yunke.helper.script.XhsExtensionGuestScript.T0(com.yunke.helper.script.XhsExtensionGuestScript.a, v1_1, v2_2, 0, 0, 0, 28, 0));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
