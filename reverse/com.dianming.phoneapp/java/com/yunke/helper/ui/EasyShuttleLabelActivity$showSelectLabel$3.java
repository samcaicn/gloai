package com.yunke.helper.ui;
public final class EasyShuttleLabelActivity$showSelectLabel$3 implements com.yunke.helper.dialog.GroupLabelDialog$OnSelectLabelBtnClickListener {
    final synthetic android.widget.TextView a;
    final synthetic com.yunke.helper.ui.EasyShuttleLabelActivity b;

    EasyShuttleLabelActivity$showSelectLabel$3(android.widget.TextView p1, com.yunke.helper.ui.EasyShuttleLabelActivity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p2)
    {
        this.a.setText(p2);
        return;
    }

    public void b()
    {
        if (com.yunke.helper.task.m4.r3(this.b, "EasyShuttleLabelActivity", 1)) {
            this.b.finish();
        }
        return;
    }

    public void c()
    {
        this.a.setText("");
        return;
    }

    public void onSelectCancel()
    {
        return;
    }
}
