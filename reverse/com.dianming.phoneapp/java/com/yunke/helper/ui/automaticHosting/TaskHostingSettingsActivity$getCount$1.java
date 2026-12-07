package com.yunke.helper.ui.automaticHosting;
public final class TaskHostingSettingsActivity$getCount$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity a;

    TaskHostingSettingsActivity$getCount$1(com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeMapDataEntity p5)
    {
        if ((p5 != null) && ((p5.getData() != null) && (p5.getData() != null))) {
            android.widget.RadioButton v5_2 = ((String) p5.getData().get("personal_daily_ai_quota"));
            if (v5_2 == null) {
                v5_2 = "0";
            }
            com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity.L(this.a, v5_2);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity.K(this.a), "-1")) {
                android.widget.RadioButton v5_7 = com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity.J(this.a);
                com.yunke.helper.ui.databinding.ActivityTaskHostingSettingsBinding v0_2 = 0;
                if (v5_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v5_7 = 0;
                }
                v5_7.aiTRadio.setChecked(1);
                android.widget.RadioButton v5_10 = com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity.J(this.a);
                if (v5_10 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v5_10 = 0;
                }
                v5_10.slEdit.setVisibility(0);
                android.widget.RadioButton v5_13 = com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity.J(this.a);
                if (v5_13 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v5_13 = 0;
                }
                v5_13.edit.setText(com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity.K(this.a));
                android.widget.RadioButton v5_16 = com.yunke.helper.ui.automaticHosting.TaskHostingSettingsActivity.J(this.a);
                if (v5_16 != null) {
                    v0_2 = v5_16;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_2.aiFRadio.setChecked(0);
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeMapDataEntity) p1));
        return;
    }
}
