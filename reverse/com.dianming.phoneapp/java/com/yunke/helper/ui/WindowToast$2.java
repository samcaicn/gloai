package com.yunke.helper.ui;
 class WindowToast$2 implements android.view.View$OnClickListener {
    final synthetic android.widget.TextView a;
    final synthetic android.content.Context b;
    final synthetic com.yunke.helper.ui.WindowToast c;

    WindowToast$2(com.yunke.helper.ui.WindowToast p1, android.widget.TextView p2, android.content.Context p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public void onClick(android.view.View p3)
    {
        com.yunke.helper.ui.WindowToast.e(this.c);
        com.yunke.helper.ui.FloatWindowUtils.Q().P("fl_toast");
        if (!"任务无法完成，请查看下方解决方案".equals(this.a.getText().toString())) {
            android.content.Intent v3_4 = new android.content.Intent(this.b, com.yunke.helper.ui.mine.ProblemFeedbackActivity);
            v3_4.putExtra("setting", 1);
            com.yunke.util.ActivityUtil.a.a(this.b, v3_4);
            return;
        } else {
            com.yunke.util.ActivityUtil.a.a(this.b, new android.content.Intent(this.b, com.yunke.helper.ui.ResolventActivity));
            return;
        }
    }
}
