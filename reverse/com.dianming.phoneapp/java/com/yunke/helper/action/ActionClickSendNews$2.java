package com.yunke.helper.action;
 class ActionClickSendNews$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.action.ActionClickSendNews a;

    ActionClickSendNews$2(com.yunke.helper.action.ActionClickSendNews p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p4)
    {
        String v4_0 = com.yunke.helper.task.data.h0.B();
        if (v4_0 > null) {
            com.yunke.helper.a0$i v0_1 = com.yunke.helper.a0.n().p();
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("正在同步好友请勿操作微信！\n已成功同步");
            v1_1.append(v4_0);
            v1_1.append("个好友，请耐心等待");
            v0_1.c0(v1_1.toString());
        }
        com.yunke.helper.task.data.n.e();
        com.yunke.helper.task.data.h0.f();
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
