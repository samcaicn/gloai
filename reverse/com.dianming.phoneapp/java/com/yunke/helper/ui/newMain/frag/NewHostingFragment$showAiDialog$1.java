package com.yunke.helper.ui.newMain.frag;
public final class NewHostingFragment$showAiDialog$1 implements com.yunke.helper.dialog.AiPointReminderDialog$OnViewClickListener {
    final synthetic com.yunke.helper.ui.newMain.frag.NewHostingFragment a;

    NewHostingFragment$showAiDialog$1(com.yunke.helper.ui.newMain.frag.NewHostingFragment p1)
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
        com.yunke.helper.ui.newMain.frag.NewHostingFragment v0 = this.a;
        android.content.Intent v1_1 = new android.content.Intent();
        androidx.fragment.app.FragmentActivity v2_0 = this.a;
        v1_1.putExtra("type", "2");
        v1_1.setClass(v2_0.requireActivity(), com.yunke.helper.ui.web.PayVipWebView);
        v0.startActivity(v1_1);
        return;
    }
}
