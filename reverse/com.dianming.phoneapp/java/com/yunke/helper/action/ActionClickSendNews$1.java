package com.yunke.helper.action;
 class ActionClickSendNews$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.action.ActionClickSendNews a;

    ActionClickSendNews$1(com.yunke.helper.action.ActionClickSendNews p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p3)
    {
        super.onError(p3);
        String v0_2 = new StringBuilder();
        v0_2.append("手机号关联微信error, ");
        v0_2.append(p3.getMessage());
        com.yunke.util.j.c("wxz", v0_2.toString());
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p1)
    {
        return;
    }

    public void netFail(retrofit2.Call p2, String p3)
    {
        super.netFail(p2, p3);
        String v2_2 = new StringBuilder();
        v2_2.append("手机号关联微信fail, ");
        v2_2.append(p3);
        com.yunke.util.j.c("wxz", v2_2.toString());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
