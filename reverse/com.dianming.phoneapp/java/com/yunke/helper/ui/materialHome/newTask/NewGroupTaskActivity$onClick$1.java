package com.yunke.helper.ui.materialHome.newTask;
public final class NewGroupTaskActivity$onClick$1 implements com.yunke.helper.dialog.dialogInterface.AddTypeDialogListener {
    final synthetic com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity a;

    NewGroupTaskActivity$onClick$1(com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a()
    {
        com.yunke.helper.dialog.dialogInterface.AddTypeDialogListener$DefaultImpls.e(this);
        return;
    }

    public void b()
    {
        com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity.S(this.a, "2");
        return;
    }

    public void c()
    {
        com.yunke.helper.dialog.dialogInterface.AddTypeDialogListener$DefaultImpls.f(this);
        return;
    }

    public void d()
    {
        com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity.S(this.a, "1");
        return;
    }

    public void e()
    {
        com.yunke.helper.dialog.dialogInterface.AddTypeDialogListener$DefaultImpls.a(this);
        return;
    }

    public void f()
    {
        android.content.Intent v0_1 = new android.content.Intent(this.a, com.yunke.helper.ui.materialHome.newTask.AddTaskTextTypeActivity);
        v0_1.putExtra("title", "新建文本消息");
        int v1_3 = this.a;
        com.demon.core.DeMonActivityResult v2_2 = com.demon.corektx.ActivityResultApiKt.getActivityResult(v1_3);
        if (v2_2 != null) {
            v2_2.c(v0_1, 0, new com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity$onClick$1$addText$$inlined$forActivityResult$default$1(v1_3));
            return;
        } else {
            return;
        }
    }
}
