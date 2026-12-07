package com.yunke.helper.ui;
 class FloatWindowUtils$2 implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.ui.FloatWindowUtils a;

    FloatWindowUtils$2(com.yunke.helper.ui.FloatWindowUtils p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p2)
    {
        this.a.R("fl_window_chat_gpt_count");
        com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.ui.chatting.ChattingUI");
        return;
    }
}
