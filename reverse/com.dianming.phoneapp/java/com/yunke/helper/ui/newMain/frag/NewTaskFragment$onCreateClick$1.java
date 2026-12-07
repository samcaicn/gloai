package com.yunke.helper.ui.newMain.frag;
public final class NewTaskFragment$onCreateClick$1 implements com.yunke.helper.dialog.AiPointReminderDialog$OnViewClickListener {
    final synthetic com.yunke.helper.ui.newMain.frag.NewTaskFragment a;

    NewTaskFragment$onCreateClick$1(com.yunke.helper.ui.newMain.frag.NewTaskFragment p1)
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
        this.a.startActivity(new android.content.Intent(this.a.requireActivity(), com.yunke.helper.ui.web.PayVipWebView).putExtra("type", "2"));
        return;
    }
}
