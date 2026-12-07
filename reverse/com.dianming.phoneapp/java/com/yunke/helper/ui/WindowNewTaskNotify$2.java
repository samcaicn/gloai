package com.yunke.helper.ui;
 class WindowNewTaskNotify$2 implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.ui.WindowNewTaskNotify a;

    WindowNewTaskNotify$2(com.yunke.helper.ui.WindowNewTaskNotify p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p3)
    {
        if (com.yunke.helper.ui.WindowNewTaskNotify.b(this.a).getTaskType() != null) {
            com.yunke.common.net.d.with().X0(new com.yunke.common.net.request.TaskKeyBody().taskKey(com.yunke.helper.ui.WindowNewTaskNotify.b(this.a).getTaskKey())).enqueue(new com.yunke.helper.ui.WindowNewTaskNotify$2$1(this));
            return;
        } else {
            com.yunke.helper.ui.WindowNewTaskNotify.f(this.a);
            return;
        }
    }
}
