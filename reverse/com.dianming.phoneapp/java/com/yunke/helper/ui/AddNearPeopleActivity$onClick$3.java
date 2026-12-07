package com.yunke.helper.ui;
public final class AddNearPeopleActivity$onClick$3 implements com.yunke.helper.ui.SelectStringEditDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.AddNearPeopleActivity a;

    AddNearPeopleActivity$onClick$3(com.yunke.helper.ui.AddNearPeopleActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "text");
        com.yunke.helper.ui.AddNearPeopleActivity.Q(this.a, p4);
        int v0_1 = 0;
        if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(p4).toString())) {
            android.widget.TextView v4_2 = com.yunke.helper.ui.AddNearPeopleActivity.N(this.a);
            if (v4_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_2 = 0;
            }
            v4_2.tvLabel.setText(com.yunke.helper.ui.AddNearPeopleActivity.O(this.a));
            android.widget.TextView v4_5 = com.yunke.helper.ui.AddNearPeopleActivity.N(this.a);
            if (v4_5 != null) {
                v0_1 = v4_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_1.tvLabel.setSelected(1);
            return;
        } else {
            android.widget.TextView v4_8 = com.yunke.helper.ui.AddNearPeopleActivity.N(this.a);
            if (v4_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_8 = 0;
            }
            v4_8.tvLabel.setText("填写标签");
            android.widget.TextView v4_11 = com.yunke.helper.ui.AddNearPeopleActivity.N(this.a);
            if (v4_11 != null) {
                v0_1 = v4_11;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_1.tvLabel.setSelected(0);
            return;
        }
    }

    public void onSelectCancel()
    {
        android.widget.TextView v0_1 = com.yunke.helper.ui.AddNearPeopleActivity.O(this.a);
        int v1_0 = (v0_1.length() - 1);
        int v4_1 = 0;
        String v5 = 0;
        while (v4_1 <= v1_0) {
            int v6_0;
            if (v5 != null) {
                v6_0 = v1_0;
            } else {
                v6_0 = v4_1;
            }
            int v6_3;
            if (kotlin.jvm.internal.Intrinsics.compare(v0_1.charAt(v6_0), 32) > 0) {
                v6_3 = 0;
            } else {
                v6_3 = 1;
            }
            if (v5 != null) {
                if (v6_3 == 0) {
                    break;
                }
                v1_0--;
            } else {
                if (v6_3 != 0) {
                    v4_1++;
                } else {
                    v5 = 1;
                }
            }
        }
        int v1_2 = 0;
        if (android.text.TextUtils.isEmpty(v0_1.subSequence(v4_1, (v1_0 + 1)).toString())) {
            com.yunke.helper.ui.AddNearPeopleActivity.Q(this.a, "");
            android.widget.TextView v0_7 = com.yunke.helper.ui.AddNearPeopleActivity.N(this.a);
            if (v0_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_7 = 0;
            }
            v0_7.tvLabel.setText("填写标签");
            android.widget.TextView v0_10 = com.yunke.helper.ui.AddNearPeopleActivity.N(this.a);
            if (v0_10 != null) {
                v1_2 = v0_10;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_2.tvLabel.setSelected(0);
            return;
        } else {
            android.widget.TextView v0_13 = com.yunke.helper.ui.AddNearPeopleActivity.N(this.a);
            if (v0_13 != null) {
                v1_2 = v0_13;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_2.tvLabel.setSelected(1);
            return;
        }
    }
}
