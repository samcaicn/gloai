package com.yunke.helper.ui.materialHome.frag;
public final class HomeIntelligentAssistantFragment$showAiDialog$1 implements com.yunke.helper.dialog.AiPointReminderDialog$OnViewClickListener {
    final synthetic android.app.Activity a;

    HomeIntelligentAssistantFragment$showAiDialog$1(android.app.Activity p1)
    {
        this.a = p1;
        return;
    }

    public void a()
    {
        return;
    }

    public void onClick()
    {
        android.app.Activity v0 = this.a;
        android.content.Intent v1_1 = new android.content.Intent();
        android.app.Activity v2 = this.a;
        v1_1.putExtra("type", "2");
        v1_1.setClass(v2, com.yunke.helper.ui.web.PayVipWebView);
        v0.startActivity(v1_1);
        return;
    }
}
