package com.yunke.helper.ui.materialHome.aiWork;
public final class AiCustomerProfileInfoActivity$initView$1 implements com.hjq.bar.b {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity a;

    AiCustomerProfileInfoActivity$initView$1(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.hjq.bar.TitleBar p5)
    {
        p5 = this.a;
        android.content.Intent v0_1 = new android.content.Intent();
        com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity v1 = this.a;
        v0_1.putExtra("wxid", com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity.L(v1));
        v0_1.putExtra("count", com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity.K(v1));
        v0_1.setClass(v1, com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileHistoryActivity);
        p5.startActivity(v0_1);
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p1)
    {
        this.a.finish();
        return;
    }
}
