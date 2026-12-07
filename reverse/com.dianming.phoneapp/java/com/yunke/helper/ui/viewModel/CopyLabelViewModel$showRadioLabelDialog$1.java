package com.yunke.helper.ui.viewModel;
public final class CopyLabelViewModel$showRadioLabelDialog$1 implements com.yunke.helper.dialog.BreakUpLabelDialogFragment$OnSelectedListener {
    final synthetic android.app.Activity a;
    final synthetic com.yunke.helper.ui.viewModel.CopyLabelViewModel b;

    CopyLabelViewModel$showRadioLabelDialog$1(android.app.Activity p1, com.yunke.helper.ui.viewModel.CopyLabelViewModel p2)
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
        this.b.a().setValue(p4);
        return;
    }

    public void b()
    {
        com.yunke.helper.task.m4.r3(this.a, "CopyMoveLabelActivity", 1);
        return;
    }
}
