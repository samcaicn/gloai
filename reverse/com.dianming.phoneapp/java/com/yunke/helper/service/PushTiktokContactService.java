package com.yunke.helper.service;
public final class PushTiktokContactService extends android.app.IntentService {
    public static final int a;

    static PushTiktokContactService()
    {
        return;
    }

    public PushTiktokContactService()
    {
        super(com.yunke.helper.service.PushTiktokContactService.getName());
        return;
    }

    public static final synthetic void a(com.yunke.helper.service.PushTiktokContactService p0)
    {
        p0.b();
        return;
    }

    private final void b()
    {
        String v0_3 = com.yunke.repository.db.AppDB.Companion.get(this).getTaskTiktokAddFriendsDao().taskTiktokAddFriendPushState();
        if (v0_3 == null) {
            com.yunke.util.j.c("wxz", "-----tiktok PushTiktokContactService  本地数据库已没有");
            com.yunke.util.LogUtils.a.c("-----tiktok PushTiktokContactService  本地数据库已没有");
            return;
        } else {
            StringBuilder v3_0 = com.yunke.util.GsonUtils.a;
            String v4_0 = v3_0.d(v0_3);
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append("-----tiktok PushTiktokContactService  本地数据库");
            v5_1.append(v4_0);
            com.yunke.util.LogUtils.a.c(v5_1.toString());
            String v2_1 = v3_0.d(v0_3);
            StringBuilder v3_2 = new StringBuilder();
            v3_2.append("-----tiktok PushTiktokContactService 本地数据库");
            v3_2.append(v2_1);
            com.yunke.util.j.c("wxz", v3_2.toString());
            this.c(v0_3);
            return;
        }
    }

    private final void c(com.yunke.repository.db.table.TaskTiktokAddFriendsModel p4)
    {
        retrofit2.Call v0_4 = com.yunke.util.GsonUtils.a.d(p4);
        com.yunke.helper.service.PushTiktokContactService$pushAddContactStatus$1 v1_4 = new StringBuilder();
        v1_4.append("-----tiktok PushTiktokContactService  提交数据 ");
        v1_4.append(v0_4);
        v1_4.append(" ");
        com.yunke.util.j.c("wxz", v1_4.toString());
        com.yunke.common.net.d.with().E(p4).enqueue(new com.yunke.helper.service.PushTiktokContactService$pushAddContactStatus$1(this, p4));
        return;
    }

    protected void onHandleIntent(android.content.Intent p7)
    {
        com.yunke.util.j.c("wxz", "-----tiktok PushTiktokContactService ");
        com.yunke.util.LogUtils v2 = com.yunke.util.LogUtils.a;
        v2.c("-----tiktok PushTiktokContactService ");
        if (p7 != null) {
            String v7_3 = p7.getSerializableExtra("tiktok");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_3, "null cannot be cast to non-null type com.yunke.repository.db.table.TaskTiktokAddFriendsModel");
            String v7_1 = ((com.yunke.repository.db.table.TaskTiktokAddFriendsModel) v7_3);
            boolean v1_1 = com.yunke.util.GsonUtils.a;
            StringBuilder v3_0 = v1_1.d(v7_1);
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append("-----tiktok PushTiktokContactService 数据");
            v4_1.append(v3_0);
            com.yunke.util.j.c("wxz", v4_1.toString());
            boolean v1_2 = v1_1.d(v7_1);
            StringBuilder v3_3 = new StringBuilder();
            v3_3.append("-----tiktok PushTiktokContactService 数据");
            v3_3.append(v1_2);
            v2.c(v3_3.toString());
            if ((android.text.TextUtils.isEmpty(v7_1.getTikTokId())) || (android.text.TextUtils.isEmpty(v7_1.getTikTokName()))) {
                com.yunke.util.j.c("wxz", "-----tiktok PushTiktokContactService tiktokContactId 、userTiktokId ==null ");
                v2.c("-----tiktok PushTiktokContactService tiktokContactId 、userTiktokId ==null ");
            } else {
                this.c(v7_1);
                return;
            }
        }
        return;
    }
}
