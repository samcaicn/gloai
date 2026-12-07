package com.yunke.helper.ui.home.frag;
public final class FunctionMenuNewFragment$showAiDialog$1 implements com.yunke.helper.dialog.AiPointReminderDialog$OnViewClickListener {
    final synthetic com.yunke.helper.ui.home.frag.FunctionMenuNewFragment a;

    FunctionMenuNewFragment$showAiDialog$1(com.yunke.helper.ui.home.frag.FunctionMenuNewFragment p1)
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
        com.yunke.helper.ui.home.frag.FunctionMenuNewFragment v0 = this.a;
        android.content.Intent v1_1 = new android.content.Intent();
        androidx.fragment.app.FragmentActivity v2_0 = this.a;
        v1_1.putExtra("type", "2");
        v1_1.setClass(v2_0.requireActivity(), com.yunke.helper.ui.web.PayVipWebView);
        v0.startActivity(v1_1);
        return;
    }
}
