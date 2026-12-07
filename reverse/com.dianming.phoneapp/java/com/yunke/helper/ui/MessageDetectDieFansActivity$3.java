package com.yunke.helper.ui;
 class MessageDetectDieFansActivity$3 implements com.yunke.helper.dialog.OperationCacheDialog$OnClickListener {
    final synthetic com.yunke.common.net.entity.OperationCacheEntity a;
    final synthetic java.util.List b;
    final synthetic com.yunke.helper.ui.MessageDetectDieFansActivity c;

    MessageDetectDieFansActivity$3(com.yunke.helper.ui.MessageDetectDieFansActivity p1, com.yunke.common.net.entity.OperationCacheEntity p2, java.util.List p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public void a()
    {
        com.yunke.helper.ui.MessageDetectDieFansActivity v0_1 = new StringBuilder();
        v0_1.append("检测死粉数据1111： ");
        v0_1.append(new com.google.gson.Gson().toJson(this.a));
        com.yunke.util.j.c("wxz", v0_1.toString());
        com.yunke.helper.ui.MessageDetectDieFansActivity.Y(this.c, this.b);
        return;
    }

    public void b()
    {
        return;
    }
}
