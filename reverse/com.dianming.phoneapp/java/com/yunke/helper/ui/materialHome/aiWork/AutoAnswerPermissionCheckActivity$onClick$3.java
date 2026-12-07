package com.yunke.helper.ui.materialHome.aiWork;
public final class AutoAnswerPermissionCheckActivity$onClick$3 implements com.hjq.permissions.e {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AutoAnswerPermissionCheckActivity a;

    AutoAnswerPermissionCheckActivity$onClick$3(com.yunke.helper.ui.materialHome.aiWork.AutoAnswerPermissionCheckActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.List p14, boolean p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "permissions");
        super.a(p14, p15);
        com.yunke.helper.ui.materialHome.aiWork.AutoAnswerPermissionCheckActivity v2 = this.a;
        new com.lxj.xpopup.XPopup$Builder(this.a).r(new com.yunke.common.dialog.DialogCommonText(v2, "请求优化电池白名单", "开启电池白名单,确保信息显示功能稳定", "取消", "去开启", 0, 0, 0, 0, 0, new com.yunke.helper.ui.materialHome.aiWork.AutoAnswerPermissionCheckActivity$onClick$3$onDenied$1(v2, p14))).P();
        return;
    }

    public void b(java.util.List p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "permissions");
        android.widget.TextView v3_6 = com.yunke.helper.ui.materialHome.aiWork.AutoAnswerPermissionCheckActivity.J(this.a);
        int v4_1 = 0;
        if (v3_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_6 = 0;
        }
        v3_6.tvRunOpen.setVisibility(8);
        android.widget.TextView v3_3 = com.yunke.helper.ui.materialHome.aiWork.AutoAnswerPermissionCheckActivity.J(this.a);
        if (v3_3 != null) {
            v4_1 = v3_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v4_1.tvRunRun.setVisibility(0);
        return;
    }
}
