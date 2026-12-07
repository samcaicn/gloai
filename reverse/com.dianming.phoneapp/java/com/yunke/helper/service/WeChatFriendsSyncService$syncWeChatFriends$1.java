package com.yunke.helper.service;
public final class WeChatFriendsSyncService$syncWeChatFriends$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.service.WeChatFriendsSyncService a;

    WeChatFriendsSyncService$syncWeChatFriends$1(com.yunke.helper.service.WeChatFriendsSyncService p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.SyncTimeFriendDataListEntity p1)
    {
        super.onError(p1);
        return;
    }

    public void b(com.yunke.common.net.entity.SyncTimeFriendDataListEntity p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "body");
        if ((p10.getData() != null) && (p10.getData().size() > 0)) {
            com.yunke.helper.service.WeChatFriendsSyncService v10_2 = p10.getData().iterator();
            while (v10_2.hasNext()) {
                String v0_3 = ((com.yunke.repository.db.table.WechatFriendInformationModel) v10_2.next());
                String v1_2 = com.yunke.repository.db.AppDB.Companion.get(this.a).getWechatFriendInformationDao().wechatFriendInformationUpdateSyncInfo(v0_3.getId(), v0_3.getSource(), new java.util.Date(), v0_3.getUserId(), v0_3.getUserWxId(), v0_3.getFriendWxId());
                String v0_5 = com.yunke.util.GsonUtils.a.d(v0_3);
                StringBuilder v3_3 = new StringBuilder();
                v3_3.append("-----同步后的状态 ");
                v3_3.append(v1_2);
                v3_3.append(" 数据");
                v3_3.append(v0_5);
                com.yunke.util.LogUtils.a.c(v3_3.toString());
            }
            com.yunke.helper.service.WeChatFriendsSyncService.a(this.a);
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.common.net.entity.SyncTimeFriendDataListEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.SyncTimeFriendDataListEntity) p1));
        return;
    }
}
