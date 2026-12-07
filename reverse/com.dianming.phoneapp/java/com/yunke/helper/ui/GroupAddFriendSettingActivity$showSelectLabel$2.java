package com.yunke.helper.ui;
public final class GroupAddFriendSettingActivity$showSelectLabel$2 implements com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener {
    final synthetic com.yunke.helper.ui.GroupAddFriendSettingActivity a;
    final synthetic android.widget.TextView b;

    GroupAddFriendSettingActivity$showSelectLabel$2(com.yunke.helper.ui.GroupAddFriendSettingActivity p1, android.widget.TextView p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "labels");
        com.yunke.helper.ui.GroupAddFriendSettingActivity.S(this.a, p2);
        this.b.setText(p2);
        this.b.setSelected(1);
        return;
    }

    public void b()
    {
        if (com.yunke.helper.task.m4.A3(this.a, "GroupAddFriendSettingActivity")) {
            this.a.finish();
        }
        return;
    }

    public void c()
    {
        com.yunke.helper.ui.GroupAddFriendSettingActivity.S(this.a, "");
        this.b.setText("设置标签");
        this.b.setSelected(0);
        return;
    }

    public void onSelectCancel()
    {
        android.widget.TextView v0 = this.b;
        v0.setSelected((kotlin.jvm.internal.Intrinsics.areEqual("设置标签", v0.getText().toString()) ^ 1));
        return;
    }
}
