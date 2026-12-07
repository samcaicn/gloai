package com.yunke.helper.ui;
public final class LabelExtractCommonFriendsActivity$showSelectLabel$3 implements com.yunke.helper.dialog.GroupLabelDialog$OnSelectLabelBtnClickListener {
    final synthetic com.yunke.helper.ui.LabelExtractCommonFriendsActivity a;

    LabelExtractCommonFriendsActivity$showSelectLabel$3(com.yunke.helper.ui.LabelExtractCommonFriendsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p2)
    {
        android.widget.TextView v0_1 = com.yunke.helper.ui.LabelExtractCommonFriendsActivity.J(this.a);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvLabel.setText(p2);
        return;
    }

    public void b()
    {
        if (com.yunke.helper.task.m4.r3(this.a, "LabelExtractCommonFriendsActivity", 1)) {
            this.a.finish();
        }
        return;
    }

    public void c()
    {
        android.widget.TextView v0_1 = com.yunke.helper.ui.LabelExtractCommonFriendsActivity.J(this.a);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvLabel.setText("");
        return;
    }

    public void onSelectCancel()
    {
        return;
    }
}
