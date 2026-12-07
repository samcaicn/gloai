package com.yunke.helper.ui.task.view;
 class TaskDetailsLinkView$1 implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.ui.task.view.TaskDetailsLinkView a;

    TaskDetailsLinkView$1(com.yunke.helper.ui.task.view.TaskDetailsLinkView p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p2)
    {
        if (!android.text.TextUtils.isEmpty(com.yunke.helper.ui.task.view.TaskDetailsLinkView.b(this.a).getContent())) {
            com.yunke.helper.ui.task.view.TaskDetailsLinkView v2_4 = this.a;
            com.yunke.helper.ui.task.view.TaskDetailsLinkView.c(v2_4, com.yunke.helper.ui.task.view.TaskDetailsLinkView.b(v2_4).getContent());
        }
        return;
    }
}
