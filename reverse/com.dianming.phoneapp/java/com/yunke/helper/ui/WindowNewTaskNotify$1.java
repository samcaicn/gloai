package com.yunke.helper.ui;
 class WindowNewTaskNotify$1 implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.ui.WindowNewTaskNotify a;

    WindowNewTaskNotify$1(com.yunke.helper.ui.WindowNewTaskNotify p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p2)
    {
        com.yunke.helper.ui.WindowNewTaskNotify.c(this.a).removeCallbacksAndMessages(0);
        com.yunke.helper.ui.WindowNewTaskNotify.e(this.a).setVisibility(8);
        com.yunke.helper.ui.WindowNewTaskNotify.d(this.a).setVisibility(0);
        return;
    }
}
