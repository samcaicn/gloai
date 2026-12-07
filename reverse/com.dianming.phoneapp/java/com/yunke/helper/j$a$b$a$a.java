package com.yunke.helper;
 class j$a$b$a$a extends com.yunke.net.a {
    final synthetic com.yunke.helper.j$a$b$a a;

    j$a$b$a$a(com.yunke.helper.j$a$b$a p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.DataStringEntity p3)
    {
        com.yunke.helper.j$a v0_1 = new StringBuilder();
        v0_1.append("获取赚钱模块配置异常...");
        v0_1.append(p3.getMessage());
        com.yunke.util.j.c("wxz", v0_1.toString());
        android.app.Activity v3_2 = this.a.a;
        com.yunke.helper.j$a.y(v3_2.b, v3_2.a);
        return;
    }

    public void b(com.yunke.common.net.entity.DataStringEntity p3)
    {
        com.yunke.common.utils.b0.s("key_make_money_setting", p3.getData());
        p3.getData();
        com.yunke.helper.j$a v0_4 = new StringBuilder();
        v0_4.append("获取赚钱模块配置成功...");
        v0_4.append(p3.getData());
        com.yunke.util.j.c("wxz", v0_4.toString());
        android.app.Activity v3_4 = this.a.a;
        com.yunke.helper.j$a.y(v3_4.b, v3_4.a);
        return;
    }

    public void netFail(retrofit2.Call p2, String p3)
    {
        android.app.Activity v2_1 = new StringBuilder();
        v2_1.append("获取赚钱模块配置失败...");
        v2_1.append(p3);
        com.yunke.util.j.c("wxz", v2_1.toString());
        android.app.Activity v2_2 = this.a.a;
        com.yunke.helper.j$a.y(v2_2.b, v2_2.a);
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
