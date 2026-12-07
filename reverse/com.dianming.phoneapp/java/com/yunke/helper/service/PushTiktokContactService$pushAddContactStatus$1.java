package com.yunke.helper.service;
public final class PushTiktokContactService$pushAddContactStatus$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.service.PushTiktokContactService a;
    final synthetic com.yunke.repository.db.table.TaskTiktokAddFriendsModel b;

    PushTiktokContactService$pushAddContactStatus$1(com.yunke.helper.service.PushTiktokContactService p1, com.yunke.repository.db.table.TaskTiktokAddFriendsModel p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p6)
    {
        super.onError(p6);
        StringBuilder v0_0 = com.yunke.util.GsonUtils.a;
        String v1_0 = v0_0.d(p6);
        com.yunke.util.LogUtils v2_3 = new StringBuilder();
        v2_3.append("-----tiktok PushTiktokContactService  提交error ");
        v2_3.append(v1_0);
        v2_3.append(" ");
        com.yunke.util.j.c("wxz", v2_3.toString());
        String v6_1 = v0_0.d(p6);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("-----tiktok PushTiktokContactService  提交error ");
        v0_2.append(v6_1);
        v0_2.append(" ");
        com.yunke.util.LogUtils.a.c(v0_2.toString());
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "body");
        com.yunke.repository.db.AppDB.Companion.get(this.a).getTaskTiktokAddFriendsDao().taskTiktokDelete(this.b.getCustomerPhone());
        com.yunke.helper.service.PushTiktokContactService v5_1 = com.yunke.util.GsonUtils.a;
        String v0_3 = v5_1.d(this.b);
        com.yunke.util.LogUtils v1_1 = new StringBuilder();
        v1_1.append("-----tiktok PushTiktokContactService  提交成功 ");
        v1_1.append(v0_3);
        v1_1.append(" 删除状态");
        com.yunke.util.j.c("wxz", v1_1.toString());
        com.yunke.helper.service.PushTiktokContactService v5_3 = v5_1.d(this.b);
        StringBuilder v3_3 = new StringBuilder();
        v3_3.append("-----tiktok PushTiktokContactService  提交成功 ");
        v3_3.append(v5_3);
        v3_3.append(" 删除状态");
        com.yunke.util.LogUtils.a.c(v3_3.toString());
        com.yunke.helper.service.PushTiktokContactService.a(this.a);
        return;
    }

    public void netFail(retrofit2.Call p4, String p5)
    {
        super.netFail(p4, p5);
        com.yunke.util.LogUtils v4_3 = new StringBuilder();
        v4_3.append("-----tiktok PushTiktokContactService  提交netFail ");
        v4_3.append(p5);
        v4_3.append(" ");
        com.yunke.util.j.c("wxz", v4_3.toString());
        StringBuilder v2_2 = new StringBuilder();
        v2_2.append("-----tiktok PushTiktokContactService  提交netFail ");
        v2_2.append(p5);
        v2_2.append(" ");
        com.yunke.util.LogUtils.a.c(v2_2.toString());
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
