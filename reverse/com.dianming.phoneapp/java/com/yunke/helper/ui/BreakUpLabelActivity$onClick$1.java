package com.yunke.helper.ui;
public final class BreakUpLabelActivity$onClick$1 implements com.yunke.helper.dialog.BreakUpLabelDialogFragment$OnSelectedListener {
    final synthetic com.yunke.helper.ui.BreakUpLabelActivity a;

    BreakUpLabelActivity$onClick$1(com.yunke.helper.ui.BreakUpLabelActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "s");
        boolean v1_3 = new StringBuilder();
        v1_3.append("----------");
        v1_3.append(p5);
        com.yunke.util.LogUtils.a.c(v1_3.toString());
        android.widget.TextView v0_2 = com.yunke.helper.ui.BreakUpLabelActivity.M(this.a);
        boolean v1_0 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.tvLabel.setSelected((android.text.TextUtils.isEmpty(p5) ^ 1));
        android.widget.TextView v0_6 = com.yunke.helper.ui.BreakUpLabelActivity.M(this.a);
        if (v0_6 != null) {
            v1_0 = v0_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (android.text.TextUtils.isEmpty(p5)) {
            p5 = "点击选择标签";
        }
        v1_0.tvLabel.setText(p5);
        return;
    }

    public void b()
    {
        com.yunke.helper.task.m4.r3(this.a, "BreakUpLabelActivity", 1);
        return;
    }
}
