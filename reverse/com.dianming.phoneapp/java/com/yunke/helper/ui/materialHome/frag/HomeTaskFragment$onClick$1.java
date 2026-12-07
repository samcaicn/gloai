package com.yunke.helper.ui.materialHome.frag;
public final class HomeTaskFragment$onClick$1 implements com.yunke.helper.dialog.AiPointReminderDialog$OnViewClickListener {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeTaskFragment a;

    HomeTaskFragment$onClick$1(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment p1)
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
        androidx.fragment.app.FragmentActivity v0_1 = this.a.requireActivity();
        android.content.Intent v1_1 = new android.content.Intent();
        androidx.fragment.app.FragmentActivity v2_1 = this.a;
        v1_1.putExtra("type", "2");
        v1_1.setClass(v2_1.requireActivity(), com.yunke.helper.ui.web.PayVipWebView);
        v0_1.startActivity(v1_1);
        return;
    }
}
