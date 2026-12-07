package com.yunke.helper.ui.materialHome.aiWork;
public final class BaseAutomaticFriendVerificationActivity$showAddMaterialDialog$1$invoke$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity a;

    public BaseAutomaticFriendVerificationActivity$showAddMaterialDialog$1$invoke$$inlined$forActivityResult$default$1(com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p8)
    {
        com.yunke.util.LogUtils v8_3;
        com.yunke.util.LogUtils v8_1 = p8.getData();
        if (v8_1 == null) {
            v8_3 = "";
        } else {
            v8_3 = v8_1.getStringExtra("message");
            if (v8_3 == null) {
            }
        }
        String v2 = v8_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "it?.getStringExtra(\"message\") ?: \"\"");
        com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity v0_1 = new StringBuilder();
        v0_1.append("跳转页面返回值0000：");
        v0_1.append(v2);
        com.yunke.util.LogUtils.a.c(v0_1.toString());
        com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity.addAdapter$default(this.a, "1", v2, "", 0, 8, 0);
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
