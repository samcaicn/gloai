package com.yunke.helper.ui.newMain;
public final class HomeFunctionRouter$showAiDialog$1 implements com.yunke.helper.dialog.AiPointReminderDialog$OnViewClickListener {
    final synthetic androidx.fragment.app.Fragment a;

    HomeFunctionRouter$showAiDialog$1(androidx.fragment.app.Fragment p1)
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
        androidx.fragment.app.Fragment v0 = this.a;
        android.content.Intent v1_1 = new android.content.Intent();
        androidx.fragment.app.FragmentActivity v2_0 = this.a;
        v1_1.putExtra("type", "2");
        v1_1.setClass(v2_0.requireActivity(), com.yunke.helper.ui.web.PayVipWebView);
        v0.startActivity(v1_1);
        return;
    }
}
