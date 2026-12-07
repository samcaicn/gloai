package com.yunke.service;
public final class AssociateFriendsService extends android.app.IntentService {

    public AssociateFriendsService()
    {
        super(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.service.AssociateFriendsService).getSimpleName());
        return;
    }

    public static final synthetic void a(com.yunke.service.AssociateFriendsService p0, com.yunke.repository.db.table.AssociateFriendsModel p1)
    {
        p0.c(p1);
        return;
    }

    private final void b()
    {
        com.yunke.repository.db.table.AssociateFriendsModel v0_3 = com.yunke.repository.db.AppDB.Companion.get(this).getAssociateFriendsDao().associateFriendsQueryNotPush();
        if (v0_3 != null) {
            if (android.text.TextUtils.isEmpty(v0_3.getResult())) {
                this.c(v0_3);
            } else {
                com.yunke.common.net.request.wechat.SaveRefTaskBody v1_3 = ((com.yunke.common.net.request.wechat.SaveRefTaskBody) com.yunke.util.GsonUtils.a.a(v0_3.getResult(), com.yunke.common.net.request.wechat.SaveRefTaskBody));
                if (v1_3 == null) {
                    this.c(v0_3);
                    return;
                } else {
                    this.d(v1_3, v0_3);
                    return;
                }
            }
        }
        return;
    }

    private final void c(com.yunke.repository.db.table.AssociateFriendsModel p2)
    {
        com.yunke.repository.db.AppDB.Companion.get(this).getAssociateFriendsDao().associateFriendsDelete(p2);
        this.b();
        return;
    }

    private final void d(com.yunke.common.net.request.wechat.SaveRefTaskBody p3, com.yunke.repository.db.table.AssociateFriendsModel p4)
    {
        com.yunke.common.net.d.H().f(p3).enqueue(new com.yunke.service.AssociateFriendsService$pushAssociateFriends$1(p4, this, p3));
        return;
    }

    static synthetic void e(com.yunke.service.AssociateFriendsService p0, com.yunke.common.net.request.wechat.SaveRefTaskBody p1, com.yunke.repository.db.table.AssociateFriendsModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.d(p1, p2);
        return;
    }

    protected void onHandleIntent(android.content.Intent p3)
    {
        if (p3 != null) {
            com.yunke.common.net.request.wechat.SaveRefTaskBody v3_1 = p3.getSerializableExtra("data");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1, "null cannot be cast to non-null type com.yunke.common.net.request.wechat.SaveRefTaskBody");
            com.yunke.service.AssociateFriendsService.e(this, ((com.yunke.common.net.request.wechat.SaveRefTaskBody) v3_1), 0, 2, 0);
        }
        return;
    }
}
