package com.yunke.helper;
 class j$a$c implements com.umeng.message.IUmengRegisterCallback {
    final synthetic com.yunke.helper.j$a a;

    j$a$c(com.yunke.helper.j$a p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void a(com.yunke.helper.j$a$c p1, boolean p2, String p3)
    {
        com.yunke.helper.j.a(p1.a.a).setAlias(com.yunke.common.i.d().getUserId(), "YunKeUserId", new com.yunke.helper.p());
        return;
    }

    public static synthetic void b(boolean p0, String p1)
    {
        return;
    }

    public void onFailure(String p3, String p4)
    {
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("register device fail ,");
        v0_1.append(p3);
        v0_1.append(",");
        v0_1.append(p4);
        com.yunke.util.j.d(v0_1.toString());
        return;
    }

    public void onSuccess(String p4)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("register device success ,device token: ");
        v0_1.append(p4);
        com.yunke.util.j.d(v0_1.toString());
        if ((com.yunke.helper.j.a(this.a.a) != null) && (!android.text.TextUtils.isEmpty(com.yunke.common.i.d().getUserId()))) {
            com.yunke.helper.j.a(this.a.a).deleteAlias(com.yunke.common.i.d().getUserId(), "YunKeUserId", new com.yunke.helper.o(this));
        }
        return;
    }
}
