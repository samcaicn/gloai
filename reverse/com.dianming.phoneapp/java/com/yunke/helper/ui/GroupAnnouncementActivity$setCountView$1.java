package com.yunke.helper.ui;
public final class GroupAnnouncementActivity$setCountView$1 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic android.widget.TextView a;

    GroupAnnouncementActivity$setCountView$1(android.widget.TextView p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        this.a.setSelected(1);
        this.a.setText(p3);
        return;
    }

    public void onSelectCancel()
    {
        this.a.setSelected(0);
        this.a.setText("1");
        return;
    }
}
