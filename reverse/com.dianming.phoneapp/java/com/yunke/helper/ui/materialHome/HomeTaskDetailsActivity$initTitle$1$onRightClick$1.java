package com.yunke.helper.ui.materialHome;
public final class HomeTaskDetailsActivity$initTitle$1$onRightClick$1 implements com.yunke.helper.dialog.DeleteDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity a;

    HomeTaskDetailsActivity$initTitle$1$onRightClick$1(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a()
    {
        com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity v0_3 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.P(this.a);
        String v1_0 = 0;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("task_key");
            v0_3 = 0;
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, "default_add_task")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, "default_task")) {
                com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity v0_2 = this.a;
                String v3_2 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.P(v0_2);
                if (v3_2 != null) {
                    v1_0 = v3_2;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("task_key");
                }
                v0_2.s0(v1_0, this.a);
                return;
            } else {
                com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.R(this.a).B("sns", "2");
                this.a.finish();
                return;
            }
        } else {
            com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.R(this.a).B("add", "2");
            this.a.finish();
            return;
        }
    }

    public void b()
    {
        return;
    }
}
