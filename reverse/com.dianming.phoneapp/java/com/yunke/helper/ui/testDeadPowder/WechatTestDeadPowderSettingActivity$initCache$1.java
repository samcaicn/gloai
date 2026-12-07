package com.yunke.helper.ui.testDeadPowder;
public final class WechatTestDeadPowderSettingActivity$initCache$1 implements com.yunke.helper.dialog.OperationCacheDialog$OnClickListener {
    final synthetic com.yunke.common.net.entity.OperationCacheEntity a;
    final synthetic com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity b;
    final synthetic java.util.List c;

    WechatTestDeadPowderSettingActivity$initCache$1(com.yunke.common.net.entity.OperationCacheEntity p1, com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity p2, java.util.List p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a()
    {
        com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity v0_4 = new com.google.gson.Gson().toJson(this.a);
        java.util.List v1_4 = new StringBuilder();
        v1_4.append("检测死粉数据1111： ");
        v1_4.append(v0_4);
        com.yunke.util.j.c("wxz", v1_4.toString());
        com.yunke.helper.ui.testDeadPowder.WechatTestDeadPowderSettingActivity.T(this.b, this.c);
        return;
    }

    public void b()
    {
        return;
    }
}
