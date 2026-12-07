package com.yunke.helper.task.data;
 class f0$a extends com.yunke.net.a {
    final synthetic boolean a;

    f0$a(boolean p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.DataIntEntity p3)
    {
        super.onError(p3);
        p3.getMessage();
        String v0_2 = new StringBuilder();
        v0_2.append("重复好友结果----onError: ");
        v0_2.append(p3.getMessage());
        com.yunke.util.j.c("wxz", v0_2.toString());
        return;
    }

    public void b(com.yunke.common.net.entity.DataIntEntity p3)
    {
        if (p3 != null) {
            int v0_3 = new StringBuilder();
            v0_3.append("重复好友结果：");
            v0_3.append(com.yunke.util.GsonUtils.a.d(p3));
            com.yunke.util.j.c("wxz", v0_3.toString());
        }
        if ((p3 != null) && (p3.getData() == 1)) {
            p3.getData();
            if (!this.a) {
                com.yunke.helper.task.data.f0.d().b = 1;
            } else {
                com.yunke.helper.task.data.f0.a();
                return;
            }
        }
        return;
    }

    public void netFail(retrofit2.Call p2, String p3)
    {
        super.netFail(p2, p3);
        String v2_2 = new StringBuilder();
        v2_2.append("重复好友结果----netFail: ");
        v2_2.append(p3);
        com.yunke.util.j.c("wxz", v2_2.toString());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.common.net.entity.DataIntEntity) p1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.DataIntEntity) p1));
        return;
    }
}
