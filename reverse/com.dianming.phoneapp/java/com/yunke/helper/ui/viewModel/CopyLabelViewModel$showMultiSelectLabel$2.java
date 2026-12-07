package com.yunke.helper.ui.viewModel;
public final class CopyLabelViewModel$showMultiSelectLabel$2 implements com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener {
    final synthetic com.yunke.helper.ui.viewModel.CopyLabelViewModel a;
    final synthetic android.app.Activity b;

    CopyLabelViewModel$showMultiSelectLabel$2(com.yunke.helper.ui.viewModel.CopyLabelViewModel p1, android.app.Activity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "labels");
        this.a.b().setValue(p2);
        return;
    }

    public void b()
    {
        com.yunke.helper.task.m4.r3(this.b, "CopyMoveLabelActivity", 1);
        return;
    }

    public void c()
    {
        return;
    }

    public void onSelectCancel()
    {
        return;
    }
}
