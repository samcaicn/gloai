package com.yunke.helper;
 class a0$a implements com.yunke.view.dialog.SelectRunTaskDialog$a {
    final synthetic Runnable a;
    final synthetic com.yunke.helper.a0 b;

    a0$a(com.yunke.helper.a0 p1, Runnable p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public boolean a()
    {
        if (com.yunke.helper.a0.j(this.b) != null) {
            com.yunke.helper.a0.j(this.b).t0(-1, this.a);
        }
        com.yunke.helper.task.TaskId.get().mCurrentId = 0;
        com.yunke.helper.task.data.n.t("", "", "");
        com.yunke.helper.util.g.T(com.yunke.helper.a0.n().p().a());
        com.yunke.helper.task.TaskId.get().mTaskToggle = 0;
        com.yunke.helper.BackToWeWorkMainUiService.c(com.yunke.helper.a0.n().p().a());
        return 1;
    }
}
