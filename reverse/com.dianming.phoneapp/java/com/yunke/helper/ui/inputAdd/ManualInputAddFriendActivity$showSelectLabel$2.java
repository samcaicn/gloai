package com.yunke.helper.ui.inputAdd;
public final class ManualInputAddFriendActivity$showSelectLabel$2 implements com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener {
    final synthetic android.widget.TextView a;
    final synthetic com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity b;

    ManualInputAddFriendActivity$showSelectLabel$2(android.widget.TextView p1, com.yunke.helper.ui.inputAdd.ManualInputAddFriendActivity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "labels");
        this.a.setText(p2);
        this.a.setSelected(1);
        return;
    }

    public void b()
    {
        if (com.yunke.helper.task.m4.A3(this.b, "inputAdd.ManualInputAddFriendActivity")) {
            this.b.finish();
        }
        return;
    }

    public void c()
    {
        this.a.setText("");
        this.a.setSelected(0);
        return;
    }

    public void onSelectCancel()
    {
        android.widget.TextView v0 = this.a;
        v0.setSelected((android.text.TextUtils.isEmpty(v0.getText().toString()) ^ 1));
        return;
    }
}
