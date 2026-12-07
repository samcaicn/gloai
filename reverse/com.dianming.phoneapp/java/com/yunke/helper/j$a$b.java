package com.yunke.helper;
 class j$a$b extends com.yunke.net.a {
    final synthetic android.app.Activity a;
    final synthetic com.yunke.helper.j$a b;

    j$a$b(com.yunke.helper.j$a p1, android.app.Activity p2)
    {
        this.b = p1;
        this.a = p2;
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

    public void c(com.yunke.entity.YunkeDataListEntity p3)
    {
        super.onError(p3);
        com.yunke.common.utils.f.a();
        android.app.Activity v0_2 = this.a;
        if ((v0_2 != null) && ((!v0_2.isFinishing()) && (!this.a.isDestroyed()))) {
            new androidx.appcompat.app.AlertDialog$Builder(this.a).setMessage(String.format("同步用户失败。%s\ngetUserInfo", new Object[] {new com.google.gson.Gson().toJson(p3)}))).setOnCancelListener(new com.yunke.helper.l(this.a)).show();
        }
        return;
    }

    public void d(com.yunke.entity.YunkeDataListEntity p4)
    {
        com.yunke.helper.j$a$b$a v0_1 = new StringBuilder();
        v0_1.append("get userInfo : ");
        v0_1.append(new com.google.gson.Gson().toJson(p4.getData()));
        com.yunke.util.j.c("wxz", v0_1.toString());
        new com.google.gson.Gson().toJson(p4.getData());
        com.yunke.common.net.d.with().V0(p4.getData()).enqueue(new com.yunke.helper.j$a$b$a(this));
        return;
    }

    public void netFail(retrofit2.Call p2, String p3)
    {
        super.netFail(p2, p3);
        com.yunke.common.utils.f.a();
        androidx.appcompat.app.AlertDialog$Builder v2_3 = this.a;
        if ((v2_3 != null) && ((!v2_3.isFinishing()) && (!this.a.isDestroyed()))) {
            new androidx.appcompat.app.AlertDialog$Builder(this.a).setMessage(String.format("同步用户失败。%s\ngetUserInfo", new Object[] {p3}))).setOnCancelListener(new com.yunke.helper.k(this.a)).show();
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.c(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.d(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
