package com.yunke.helper.ui.materialHome.aiWork;
public final class BaseAutomaticFriendVerificationActivity$showAddMaterialDialog$5$invoke$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity a;
    final synthetic String b;

    public BaseAutomaticFriendVerificationActivity$showAddMaterialDialog$5$invoke$$inlined$forActivityResult$default$1(com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p5)
    {
        String v1_1;
        com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity v5_1 = p5.getData();
        com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity v0 = "";
        if (v5_1 == null) {
            v1_1 = "";
        } else {
            v1_1 = v5_1.getStringExtra("path");
            if (v1_1 == null) {
            }
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "it?.getStringExtra(\"path\") ?: \"\"");
        if (v5_1 != null) {
            com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity v5_2 = v5_1.getStringExtra("length");
            if (v5_2 != null) {
                v0 = v5_2;
            }
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0, "it?.getStringExtra(\"length\") ?: \"\"");
        String v2_2 = new StringBuilder();
        v2_2.append("--voicePath--");
        v2_2.append(v1_1);
        v2_2.append("---");
        v2_2.append(v0);
        com.yunke.util.LogUtils.a.c(v2_2.toString());
        this.a.addVoiceItem(v1_1, v0, this.b);
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
