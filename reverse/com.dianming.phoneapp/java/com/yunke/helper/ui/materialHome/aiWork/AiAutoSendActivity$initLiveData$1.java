package com.yunke.helper.ui.materialHome.aiWork;
final class AiAutoSendActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity a;

    AiAutoSendActivity$initLiveData$1(com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Boolean p4)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity$initLiveData$1$1 v1_1 = new StringBuilder();
        v1_1.append("--syncLiveData--");
        v1_1.append(p4);
        com.yunke.util.LogUtils.a.c(v1_1.toString());
        com.yunke.helper.dialog.AutoSendSyncTipsDialog v0_6 = Boolean.TRUE;
        if ((kotlin.jvm.internal.Intrinsics.areEqual(p4, v0_6)) && (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity.N(this.a).g().getValue(), v0_6))) {
            com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity.N(this.a).g().setValue(v0_6);
            com.yunke.helper.dialog.AutoSendSyncTipsDialog v0_2 = Boolean.FALSE;
            com.lxj.xpopup.core.BasePopupView v4_13 = new com.lxj.xpopup.XPopup$Builder(this.a).M(v0_2).N(v0_2);
            com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity$initLiveData$1$1 v1_2 = this.a;
            com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity v2_4 = ((Integer) com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity.N(v1_2).h().getValue());
            if (v2_4 == null) {
                v2_4 = Integer.valueOf(0);
            }
            v4_13.r(new com.yunke.helper.dialog.AutoSendSyncTipsDialog(v1_2, v2_4.intValue()).a0(new com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity$initLiveData$1$1(this.a))).P();
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1));
        return kotlin.Unit.INSTANCE;
    }
}
