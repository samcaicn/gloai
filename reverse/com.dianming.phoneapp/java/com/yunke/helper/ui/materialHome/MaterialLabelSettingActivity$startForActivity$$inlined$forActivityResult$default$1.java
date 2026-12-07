package com.yunke.helper.ui.materialHome;
public final class MaterialLabelSettingActivity$startForActivity$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity a;

    public MaterialLabelSettingActivity$startForActivity$$inlined$forActivityResult$default$1(com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p6)
    {
        String v1_3;
        String v6_1 = p6.getData();
        com.yunke.util.LogUtils v0_0 = "";
        if (v6_1 == null) {
            v1_3 = "";
        } else {
            v1_3 = v6_1.getStringExtra("name");
            if (v1_3 == null) {
            }
        }
        String v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "it?.getStringExtra(\"name\") ?: \"\"");
        if (v6_1 == null) {
            v2_1 = "";
        } else {
            v2_1 = v6_1.getStringExtra("label");
            if (v2_1 == null) {
            }
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "it?.getStringExtra(\"label\") ?: \"\"");
        if (v6_1 != null) {
            StringBuilder v3_2 = v6_1.getStringExtra("id");
            if (v3_2 != null) {
                v0_0 = v3_2;
            }
        }
        String v6_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "it?.getStringExtra(\"id\") ?: \"\"");
        if (v6_1 == null) {
            v6_2 = 0;
        } else {
            v6_2 = Integer.valueOf(v6_1.getIntExtra("type", 0));
        }
        if ((v6_2 == null) || (v6_2.intValue() != 1)) {
            com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity.L(this.a).a(v1_3, v2_1);
        } else {
            com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity.L(this.a).k(v0_0, v1_3);
        }
        StringBuilder v3_9 = new StringBuilder();
        v3_9.append("name: ");
        v3_9.append(v1_3);
        v3_9.append("  label:");
        v3_9.append(v2_1);
        v3_9.append("  type:");
        v3_9.append(v6_2);
        com.yunke.util.LogUtils.a.c(v3_9.toString());
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
