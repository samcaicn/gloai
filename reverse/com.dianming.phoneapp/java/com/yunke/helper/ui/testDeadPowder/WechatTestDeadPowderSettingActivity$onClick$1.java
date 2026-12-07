package com.yunke.helper.ui.testDeadPowder;
public final class WechatTestDeadPowderSettingActivity$onClick$1 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity a;

    WechatTestDeadPowderSettingActivity$onClick$1(com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "text");
        try {
            int v5_3;
            int v5_2 = kotlin.text.StringsKt.toIntOrNull(p5);
        } catch (Exception) {
            return;
        }
        if (v5_2 == 0) {
            v5_3 = 0;
        } else {
            v5_3 = v5_2.intValue();
        }
        int v5_1 = Math.min(v5_3, kotlin.ranges.RangesKt.coerceAtLeast(this.a.U(), 0));
        com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity v0_3 = com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.O(this.a);
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity v0_5 = v0_3.tvCount;
        String v1_2 = String.format("%s个", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v5_1)}), 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "format(format, *args)");
        v0_5.setText(v1_2);
        com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.Q(this.a, v5_1);
        return;
    }

    public void onSelectCancel()
    {
        return;
    }
}
