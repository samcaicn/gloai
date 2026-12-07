package com.yunke.helper.ui.testDeadPowder;
public final class WechatTestDeadPowderSettingActivity$showSelectLabel$1 implements com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener {
    final synthetic com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity a;

    WechatTestDeadPowderSettingActivity$showSelectLabel$1(com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "labels");
        android.widget.TextView v0_6 = com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.O(this.a);
        com.yunke.helper.ui.databinding.ActivityWechatTestDeadPowderSettingBinding v1 = 0;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.rlChooseLabel.setVisibility(0);
        android.widget.TextView v0_3 = com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.O(this.a);
        if (v0_3 != null) {
            v1 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.textView9.setText(p5);
        return;
    }

    public void b()
    {
        com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity v0_1 = com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.O(this.a);
        String v1_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity v0_5 = v0_1.switch2;
        com.yunke.helper.ui.databinding.ActivityWechatTestDeadPowderSettingBinding v3_0 = com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.O(this.a);
        if (v3_0 != null) {
            v1_0 = v3_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0_5.setChecked((android.text.TextUtils.isEmpty(v1_0.textView9.getText()) ^ 1));
        if (com.yunke.helper.task.m4.A3(this.a, "WechatTestDeadPowderSettingActivity")) {
            this.a.finish();
        }
        return;
    }

    public void c()
    {
        android.widget.RelativeLayout v0_4 = com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.O(this.a);
        int v1_0 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.switch2.setChecked(0);
        android.widget.RelativeLayout v0_2 = com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.O(this.a);
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.textView9.setText("");
        android.widget.RelativeLayout v0_6 = com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.O(this.a);
        if (v0_6 != null) {
            v1_0 = v0_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.rlChooseLabel.setVisibility(8);
        return;
    }

    public void onSelectCancel()
    {
        android.widget.RelativeLayout v0_6 = com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.O(this.a);
        int v1_0 = 0;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        if (android.text.TextUtils.isEmpty(v0_6.textView9.getText().toString())) {
            android.widget.RelativeLayout v0_5 = com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.O(this.a);
            if (v0_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_5 = 0;
            }
            v0_5.switch2.setChecked(0);
            android.widget.RelativeLayout v0_9 = com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.O(this.a);
            if (v0_9 != null) {
                v1_0 = v0_9;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_0.rlChooseLabel.setVisibility(8);
        }
        return;
    }
}
