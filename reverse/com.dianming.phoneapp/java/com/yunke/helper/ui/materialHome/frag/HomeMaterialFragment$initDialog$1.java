package com.yunke.helper.ui.materialHome.frag;
public final class HomeMaterialFragment$initDialog$1 implements com.yunke.helper.dialog.HomeMaterialLabelDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment a;

    HomeMaterialFragment$initDialog$1(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(int p4)
    {
        int v4_1;
        android.content.Intent v0_1 = new android.content.Intent(this.a.getContext(), com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity);
        v0_1.putExtra("identity_type", p4);
        if (p4 != 1) {
            v4_1 = "企业分组管理";
        } else {
            v4_1 = "个人分组管理";
        }
        v0_1.putExtra("title", v4_1);
        int v4_2 = this.a;
        com.demon.core.DeMonActivityResult v1_2 = com.demon.corektx.ActivityResultApiKt.getActivityResult(v4_2);
        if (v1_2 != null) {
            v1_2.c(v0_1, 0, new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$initDialog$1$onSetting$$inlined$forActivityResult$default$1(v4_2));
            return;
        } else {
            return;
        }
    }

    public void b(com.yunke.common.net.request.MaterialLabelSettingBody p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.w(this.a).h(p3, 1);
        return;
    }
}
