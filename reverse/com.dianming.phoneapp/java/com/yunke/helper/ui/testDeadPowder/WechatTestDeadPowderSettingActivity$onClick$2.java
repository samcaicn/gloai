package com.yunke.helper.ui.testDeadPowder;
public final class WechatTestDeadPowderSettingActivity$onClick$2 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity a;

    WechatTestDeadPowderSettingActivity$onClick$2(com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "text");
        android.widget.TextView v0_9 = com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.O(this.a);
        String v1_0 = 0;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.textView26.setSelected((kotlin.jvm.internal.Intrinsics.areEqual("1", p6) ^ 1));
        com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.R(this.a, Integer.parseInt(p6));
        com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity v6_3 = com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.O(this.a);
        if (v6_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_3 = 0;
        }
        com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity v6_4 = v6_3.textView26;
        android.widget.TextView v0_10 = String.format("从第%s个微信好友开始检测", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.P(this.a))}), 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "format(format, *args)");
        v6_4.setText(v0_10);
        com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity v6_5 = this.a;
        android.widget.TextView v0_11 = com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.O(v6_5);
        if (v0_11 != null) {
            v1_0 = v0_11;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        android.widget.TextView v0_12 = v1_0.textView26;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "binding.textView26");
        com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.S(v6_5, v0_12);
        return;
    }

    public void onSelectCancel()
    {
        String v1_0 = 0;
        if (com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.P(this.a) <= 1) {
            android.widget.TextView v0_1 = com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.O(this.a);
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_1 = 0;
            }
            v0_1.textView26.setSelected(0);
            com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.R(this.a, 1);
            android.widget.TextView v0_6 = com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.O(this.a);
            if (v0_6 != null) {
                v1_0 = v0_6;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            android.widget.TextView v0_7 = v1_0.textView26;
            String v1_6 = String.format("从第%s个微信好友开始检测", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.P(this.a))}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "format(format, *args)");
            v0_7.setText(v1_6);
            return;
        } else {
            android.widget.TextView v0_9 = com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.O(this.a);
            if (v0_9 != null) {
                v1_0 = v0_9;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_0.textView26.setSelected(1);
            return;
        }
    }
}
