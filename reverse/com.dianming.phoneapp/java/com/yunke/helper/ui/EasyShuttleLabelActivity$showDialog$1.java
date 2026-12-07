package com.yunke.helper.ui;
public final class EasyShuttleLabelActivity$showDialog$1 implements com.yunke.helper.dialog.BreakUpLabelDialogFragment$OnSelectedListener {
    final synthetic com.yunke.helper.ui.EasyShuttleLabelActivity a;
    final synthetic android.widget.TextView b;

    EasyShuttleLabelActivity$showDialog$1(com.yunke.helper.ui.EasyShuttleLabelActivity p1, android.widget.TextView p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "s");
        String v1_1 = new StringBuilder();
        v1_1.append("----------");
        v1_1.append(p4);
        com.yunke.util.LogUtils.a.c(v1_1.toString());
        this.b.setText(p4);
        return;
    }

    public void b()
    {
        com.yunke.helper.task.m4.r3(this.a, "EasyShuttleLabelActivity", 1);
        return;
    }
}
