package com.yunke.helper;
 class j$a$a extends com.yunke.net.a {
    final synthetic android.app.Activity a;
    final synthetic com.yunke.helper.j$a b;

    j$a$a(com.yunke.helper.j$a p1, android.app.Activity p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void a(com.yunke.common.net.entity.DataStringEntity p3)
    {
        android.app.Activity v0_1 = new StringBuilder();
        v0_1.append("获取赚钱模块配置异常...");
        v0_1.append(p3.getMessage());
        com.yunke.util.j.c("wxz", v0_1.toString());
        this.b.m(this.a);
        return;
    }

    public void b(com.yunke.common.net.entity.DataStringEntity p3)
    {
        new com.google.gson.Gson().toJson(p3.getData());
        com.yunke.common.utils.b0.s("key_make_money_setting", p3.getData());
        android.app.Activity v0_2 = new StringBuilder();
        v0_2.append("获取赚钱模块配置成功...");
        v0_2.append(p3.getData());
        com.yunke.util.j.c("wxz", v0_2.toString());
        this.b.m(this.a);
        return;
    }

    public void netFail(retrofit2.Call p2, String p3)
    {
        com.yunke.helper.j$a v2_1 = new StringBuilder();
        v2_1.append("获取赚钱模块配置失败...");
        v2_1.append(p3);
        com.yunke.util.j.c("wxz", v2_1.toString());
        this.b.m(this.a);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.common.net.entity.DataStringEntity) p1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.DataStringEntity) p1));
        return;
    }
}
