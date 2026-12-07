package com.yunke.helper.ui.materialHome.aiWork;
final class BaseAutomaticFriendVerificationActivity$showAddMaterialDialog$5 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity a;

    BaseAutomaticFriendVerificationActivity$showAddMaterialDialog$5(com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        int v0_0 = System.currentTimeMillis();
        com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity v2_5 = new StringBuilder();
        v2_5.append("recorded_audio");
        v2_5.append(v0_0);
        v2_5.append(".3gp");
        int v0_1 = v2_5.toString();
        android.content.Intent v1_1 = new android.content.Intent(this.a.getCurrentActivity(), com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity);
        v1_1.putExtra("fileName", v0_1);
        com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity v2_3 = this.a;
        com.demon.core.DeMonActivityResult v3_1 = com.demon.corektx.ActivityResultApiKt.getActivityResult(v2_3);
        if (v3_1 != null) {
            v3_1.c(v1_1, 0, new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$showAddMaterialDialog$5$invoke$$inlined$forActivityResult$default$1(v2_3, v0_1));
            return;
        } else {
            return;
        }
    }
}
