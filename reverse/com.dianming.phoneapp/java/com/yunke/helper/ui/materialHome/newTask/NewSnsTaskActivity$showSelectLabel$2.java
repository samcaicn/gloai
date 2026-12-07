package com.yunke.helper.ui.materialHome.newTask;
public final class NewSnsTaskActivity$showSelectLabel$2 implements com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener {
    final synthetic com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity a;

    NewSnsTaskActivity$showSelectLabel$2(com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "labels");
        String v1_1 = new StringBuilder();
        v1_1.append("哈哈哈哈--");
        v1_1.append(p4);
        com.yunke.util.LogUtils.a.c(v1_1.toString());
        android.widget.TextView v0_2 = com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity.L(this.a);
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.tvVisibility.setText(p4);
        return;
    }

    public void b()
    {
        if (com.yunke.helper.task.m4.r3(this.a, "materialHome.newTask.NewSnsTaskActivity", 1)) {
            this.a.finish();
        }
        return;
    }

    public void c()
    {
        com.yunke.util.LogUtils.a.c("---onNullLabels---");
        android.widget.TextView v0_3 = com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity.L(this.a);
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvVisibility.setText("");
        return;
    }

    public void onSelectCancel()
    {
        com.yunke.util.LogUtils.a.c("---onSelectCancel---");
        return;
    }
}
