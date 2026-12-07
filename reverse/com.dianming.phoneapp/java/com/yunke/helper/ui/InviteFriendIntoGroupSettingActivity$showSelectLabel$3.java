package com.yunke.helper.ui;
public final class InviteFriendIntoGroupSettingActivity$showSelectLabel$3 implements com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener {
    final synthetic com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity a;

    InviteFriendIntoGroupSettingActivity$showSelectLabel$3(com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "labels");
        int v0_10 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.P(this.a);
        com.yunke.helper.ui.databinding.ActivityInviteFriendIntoGroupSettingBinding v2 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual("1", v0_10)) {
            if (kotlin.jvm.internal.Intrinsics.areEqual("2", v0_10)) {
                int v0_3 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
                if (v0_3 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_3 = 0;
                }
                v0_3.textView31.setText(p5);
            }
        } else {
            int v0_7 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
            if (v0_7 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_7 = 0;
            }
            v0_7.textView32.setText(p5);
        }
        android.widget.RelativeLayout v5_2 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
        if (v5_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        v5_2.textView33.setVisibility(8);
        android.widget.RelativeLayout v5_5 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
        if (v5_5 != null) {
            v2 = v5_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.settingLabel.setVisibility(0);
        return;
    }

    public void b()
    {
        if (com.yunke.helper.task.m4.A3(this.a, "InviteFriendIntoGroupSettingActivity")) {
            this.a.finish();
        }
        return;
    }

    public void c()
    {
        android.widget.LinearLayout v0_4 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.P(this.a);
        android.widget.RelativeLayout v5 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual("1", v0_4)) {
            if (kotlin.jvm.internal.Intrinsics.areEqual("2", v0_4)) {
                android.widget.LinearLayout v0_3 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
                if (v0_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_3 = 0;
                }
                v0_3.textView31.setText("");
                android.widget.LinearLayout v0_7 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
                if (v0_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_7 = 0;
                }
                v0_7.textView33.setVisibility(0);
                android.widget.LinearLayout v0_10 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
                if (v0_10 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_10 = 0;
                }
                v0_10.settingLabel.setVisibility(8);
            }
        } else {
            android.widget.LinearLayout v0_13 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
            if (v0_13 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_13 = 0;
            }
            v0_13.textView32.setText("");
            android.widget.LinearLayout v0_16 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
            if (v0_16 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_16 = 0;
            }
            v0_16.textView33.setVisibility(0);
            android.widget.LinearLayout v0_19 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
            if (v0_19 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_19 = 0;
            }
            v0_19.settingLabel.setVisibility(8);
        }
        android.widget.LinearLayout v0_22 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
        if (v0_22 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_22 = 0;
        }
        v0_22.tvFriendAll.setSelected(1);
        android.widget.LinearLayout v0_25 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
        if (v0_25 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_25 = 0;
        }
        v0_25.tvFriendLabel.setSelected(0);
        android.widget.LinearLayout v0_28 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
        if (v0_28 != null) {
            v5 = v0_28;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v5.tvNoFriendLabel.setSelected(0);
        return;
    }

    public void onSelectCancel()
    {
        android.widget.LinearLayout v0_20 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.P(this.a);
        android.widget.LinearLayout v6 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual("1", v0_20)) {
            if (kotlin.jvm.internal.Intrinsics.areEqual("2", v0_20)) {
                android.widget.LinearLayout v0_19 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
                if (v0_19 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_19 = 0;
                }
                if (android.text.TextUtils.isEmpty(v0_19.textView31.getText().toString())) {
                    android.widget.LinearLayout v0_26 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
                    if (v0_26 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_26 = 0;
                    }
                    v0_26.textView31.setText("");
                    android.widget.LinearLayout v0_29 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
                    if (v0_29 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_29 = 0;
                    }
                    v0_29.textView33.setVisibility(0);
                    android.widget.LinearLayout v0_32 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
                    if (v0_32 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_32 = 0;
                    }
                    v0_32.settingLabel.setVisibility(8);
                    android.widget.LinearLayout v0_35 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
                    if (v0_35 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_35 = 0;
                    }
                    v0_35.tvFriendAll.setSelected(1);
                    android.widget.LinearLayout v0_38 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
                    if (v0_38 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_38 = 0;
                    }
                    v0_38.tvFriendLabel.setSelected(0);
                    android.widget.LinearLayout v0_41 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
                    if (v0_41 != null) {
                        v6 = v0_41;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v6.tvNoFriendLabel.setSelected(0);
                }
            }
        } else {
            android.widget.LinearLayout v0_44 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
            if (v0_44 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_44 = 0;
            }
            if (android.text.TextUtils.isEmpty(v0_44.textView32.getText().toString())) {
                android.widget.LinearLayout v0_50 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
                if (v0_50 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_50 = 0;
                }
                v0_50.textView32.setText("");
                android.widget.LinearLayout v0_3 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
                if (v0_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_3 = 0;
                }
                v0_3.textView33.setVisibility(0);
                android.widget.LinearLayout v0_6 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
                if (v0_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_6 = 0;
                }
                v0_6.settingLabel.setVisibility(8);
                android.widget.LinearLayout v0_9 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
                if (v0_9 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_9 = 0;
                }
                v0_9.tvFriendAll.setSelected(1);
                android.widget.LinearLayout v0_12 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
                if (v0_12 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_12 = 0;
                }
                v0_12.tvFriendLabel.setSelected(0);
                android.widget.LinearLayout v0_15 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
                if (v0_15 != null) {
                    v6 = v0_15;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v6.tvNoFriendLabel.setSelected(0);
                return;
            }
        }
        return;
    }
}
