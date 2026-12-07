package com.yunke.helper.ui;
 class WindowNewWwTaskNotify$1 implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.ui.WindowNewWwTaskNotify a;

    WindowNewWwTaskNotify$1(com.yunke.helper.ui.WindowNewWwTaskNotify p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p3)
    {
        com.yunke.helper.ui.WindowNewWwTaskNotify.c(this.a);
        com.yunke.helper.OperationInfoService.a(this.a.getContext(), "200");
        com.yunke.helper.ui.task.TaskDataUtils.a.a0(com.yunke.helper.ui.WindowNewWwTaskNotify.b(this.a), 0);
        return;
    }
}
