package com.yunke.helper.ui.materialHome.aiWork;
public final class AiWeChatGrowUpNewActivity$initView$1 implements com.hjq.bar.b {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowUpNewActivity a;

    AiWeChatGrowUpNewActivity$initView$1(com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowUpNewActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.hjq.bar.TitleBar p4)
    {
        this.a.startActivity(new android.content.Intent(this.a, com.yunke.helper.ui.materialHome.aiWork.AiWechatGrowUpSettingNewActivity));
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p1)
    {
        this.a.finish();
        return;
    }
}
