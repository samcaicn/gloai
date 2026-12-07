package com.yunke.helper.dialog;
public final class TaskAddFriendIntervalTimeDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final int z = 8;
    private com.yunke.helper.dialog.TaskAddFriendIntervalTimeDialog$OnClickListener y;

    static TaskAddFriendIntervalTimeDialog()
    {
        return;
    }

    public TaskAddFriendIntervalTimeDialog(android.app.Activity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    public static synthetic void W(com.kyleduo.switchbutton.SwitchButton p0, com.yunke.helper.dialog.TaskAddFriendIntervalTimeDialog p1, android.widget.EditText p2, android.view.View p3)
    {
        com.yunke.helper.dialog.TaskAddFriendIntervalTimeDialog.Z(p0, p1, p2, p3);
        return;
    }

    public static synthetic void X(com.kyleduo.switchbutton.SwitchButton p0, com.yunke.helper.dialog.TaskAddFriendIntervalTimeDialog p1, android.view.View p2)
    {
        com.yunke.helper.dialog.TaskAddFriendIntervalTimeDialog.Y(p0, p1, p2);
        return;
    }

    private static final void Y(com.kyleduo.switchbutton.SwitchButton p0, com.yunke.helper.dialog.TaskAddFriendIntervalTimeDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.common.utils.b0.p("key_task_add_friend_interval_setting", p0.isChecked());
        com.yunke.helper.dialog.TaskAddFriendIntervalTimeDialog$OnClickListener v0_2 = p1.y;
        if (v0_2 != null) {
            v0_2.b();
        }
        p1.t();
        return;
    }

    private static final void Z(com.kyleduo.switchbutton.SwitchButton p0, com.yunke.helper.dialog.TaskAddFriendIntervalTimeDialog p1, android.widget.EditText p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.common.utils.b0.p("key_task_add_friend_interval_setting", p0.isChecked());
        com.yunke.helper.dialog.TaskAddFriendIntervalTimeDialog$OnClickListener v0_2 = p1.y;
        if (v0_2 != null) {
            String v2_1;
            if (android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(p2.getText().toString()).toString())) {
                v2_1 = "0";
            } else {
                v2_1 = p2.getText().toString();
            }
            v0_2.a(v2_1);
        }
        p1.t();
        return;
    }

    protected void J()
    {
        super.J();
        android.widget.EditText v0_2 = ((android.widget.EditText) this.findViewById(2131362946));
        com.kyleduo.switchbutton.SwitchButton v1_2 = ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(2131364738));
        v1_2.setChecked(1);
        android.widget.TextView v2_1 = com.yunke.common.utils.b0.e("key_task_add_friend_interval", 0);
        if (v2_1 > null) {
            v0_2.setText(String.valueOf(v2_1));
        }
        ((android.widget.TextView) this.findViewById(2131365114)).setOnClickListener(new com.yunke.helper.dialog.e3(v1_2, this));
        ((android.widget.TextView) this.findViewById(2131364967)).setOnClickListener(new com.yunke.helper.dialog.f3(v1_2, this, v0_2));
        return;
    }

    public final com.yunke.helper.dialog.TaskAddFriendIntervalTimeDialog a0(com.yunke.helper.dialog.TaskAddFriendIntervalTimeDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.y = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559139;
    }

    protected int getMaxHeight()
    {
        return super.getMaxHeight();
    }

    protected int getMaxWidth()
    {
        return -1;
    }
}
