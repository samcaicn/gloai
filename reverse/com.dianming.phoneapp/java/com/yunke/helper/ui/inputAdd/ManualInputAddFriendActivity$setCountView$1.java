package com.yunke.helper.ui.inputAdd;
public final class ManualInputAddFriendActivity$setCountView$1 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic android.widget.TextView a;
    final synthetic boolean b;

    ManualInputAddFriendActivity$setCountView$1(android.widget.TextView p1, boolean p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "text");
        this.a.setSelected(1);
        int vtmp1 = Integer.parseInt(p4);
        if (!this.b) {
            if (kotlin.jvm.internal.Intrinsics.areEqual("0", p4)) {
                p4 = "1";
            }
            this.a.setText(p4);
            return;
        } else {
            if (vtmp1 > 50) {
                p4 = "50";
            }
            this.a.setText(p4);
            return;
        }
    }

    public void onSelectCancel()
    {
        this.a.setSelected(0);
        this.a.setText("1");
        return;
    }
}
