package com.yunke.helper.ui;
public final class LabelMergeActivity$onClick$1 implements com.yunke.helper.dialog.BreakUpLabelDialogFragment$OnSelectedListener {
    final synthetic com.yunke.helper.ui.LabelMergeActivity a;

    LabelMergeActivity$onClick$1(com.yunke.helper.ui.LabelMergeActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "s");
        String v1_1 = new StringBuilder();
        v1_1.append("----------");
        v1_1.append(p4);
        com.yunke.util.LogUtils.a.c(v1_1.toString());
        android.widget.TextView v0_2 = com.yunke.helper.ui.LabelMergeActivity.J(this.a);
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.tvMergeLabel.setText(p4);
        return;
    }

    public void b()
    {
        com.yunke.helper.task.m4.r3(this.a, "LabelMergeActivity", 1);
        return;
    }
}
