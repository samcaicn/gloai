package com.yunke.helper;
 class j$a$b$a extends com.yunke.net.a {
    final synthetic com.yunke.helper.j$a$b a;

    j$a$b$a(com.yunke.helper.j$a$b p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void a(android.app.Activity p0, android.content.DialogInterface p1)
    {
        p0.finish();
        return;
    }

    public static synthetic void b(android.app.Activity p0, android.content.DialogInterface p1)
    {
        p0.finish();
        return;
    }

    public void c(com.yunke.entity.YunkeStatusEntity p3)
    {
        super.onError(p3);
        com.yunke.common.utils.f.a();
        android.app.Activity v0_6 = this.a.a;
        if ((v0_6 != null) && ((!v0_6.isFinishing()) && (!this.a.a.isDestroyed()))) {
            new androidx.appcompat.app.AlertDialog$Builder(this.a.a).setMessage(String.format("同步用户失败。%s\nsyncUserInfo", new Object[] {new com.google.gson.Gson().toJson(p3)}))).setOnCancelListener(new com.yunke.helper.m(this.a.a)).show();
        }
        return;
    }

    public void d(com.yunke.entity.YunkeStatusEntity p2)
    {
        com.yunke.util.j.c("wxz", "sync userInfo success");
        com.yunke.common.utils.b0.p("sync_user_flag", 1);
        retrofit2.Call v2_9 = com.yunke.common.utils.b0.h("key_make_money_setting", 0);
        if ((com.yunke.login.l0.A().x()) && (v2_9 == null)) {
            com.yunke.common.net.d.with().q1().enqueue(new com.yunke.helper.j$a$b$a$a(this));
            return;
        } else {
            com.yunke.helper.ui.RequestMakeMoneySettingService.a(this.a.a);
            retrofit2.Call v2_5 = this.a;
            com.yunke.helper.j$a.y(v2_5.b, v2_5.a);
            return;
        }
    }

    public void netFail(retrofit2.Call p2, String p3)
    {
        super.netFail(p2, p3);
        com.yunke.common.utils.f.a();
        androidx.appcompat.app.AlertDialog$Builder v2_7 = this.a.a;
        if ((v2_7 != null) && ((!v2_7.isFinishing()) && (!this.a.a.isDestroyed()))) {
            new androidx.appcompat.app.AlertDialog$Builder(this.a.a).setMessage(String.format("同步用户失败。%s\nsyncUserInfo", new Object[] {p3}))).setOnCancelListener(new com.yunke.helper.n(this.a.a)).show();
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.c(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.d(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
