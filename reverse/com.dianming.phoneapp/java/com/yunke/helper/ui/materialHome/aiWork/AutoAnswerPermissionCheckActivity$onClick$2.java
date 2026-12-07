package com.yunke.helper.ui.materialHome.aiWork;
public final class AutoAnswerPermissionCheckActivity$onClick$2 implements com.hjq.permissions.e {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AutoAnswerPermissionCheckActivity a;

    AutoAnswerPermissionCheckActivity$onClick$2(com.yunke.helper.ui.materialHome.aiWork.AutoAnswerPermissionCheckActivity p1)
    {
        this.a = p1;
        return;
    }

    public void b(java.util.List p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "permissions");
        android.widget.ImageView v3_9 = com.yunke.helper.ui.materialHome.aiWork.AutoAnswerPermissionCheckActivity.J(this.a);
        int v4_1 = 0;
        if (v3_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_9 = 0;
        }
        v3_9.tvSdCardOpen.setVisibility(8);
        android.widget.ImageView v3_3 = com.yunke.helper.ui.materialHome.aiWork.AutoAnswerPermissionCheckActivity.J(this.a);
        if (v3_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_3 = 0;
        }
        v3_3.tvSdCardRun.setVisibility(0);
        android.widget.ImageView v3_7 = com.yunke.helper.ui.materialHome.aiWork.AutoAnswerPermissionCheckActivity.J(this.a);
        if (v3_7 != null) {
            v4_1 = v3_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v4_1.ivSdCard.setSelected(1);
        return;
    }
}
