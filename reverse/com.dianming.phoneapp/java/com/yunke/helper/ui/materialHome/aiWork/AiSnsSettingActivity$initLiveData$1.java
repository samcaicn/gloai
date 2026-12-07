package com.yunke.helper.ui.materialHome.aiWork;
final class AiSnsSettingActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity a;

    AiSnsSettingActivity$initLiveData$1(com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity p1)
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

    public final void invoke(java.util.List p2)
    {
        if (p2 != null) {
            int v0_1 = com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity.N(this.a);
            if (v0_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v0_1 = 0;
            }
            v0_1.setNewInstance(p2);
        }
        com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity.Q(this.a).c();
        return;
    }
}
