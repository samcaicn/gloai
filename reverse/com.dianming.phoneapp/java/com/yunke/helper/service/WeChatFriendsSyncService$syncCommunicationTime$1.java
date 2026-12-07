package com.yunke.helper.service;
public final class WeChatFriendsSyncService$syncCommunicationTime$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.service.WeChatFriendsSyncService a;
    final synthetic java.util.List b;

    WeChatFriendsSyncService$syncCommunicationTime$1(com.yunke.helper.service.WeChatFriendsSyncService p1, java.util.List p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p3)
    {
        int v1_2 = new com.yunke.repository.db.table.WechatFriendOperationRecordModel[0];
        com.yunke.repository.db.table.WechatFriendOperationRecordModel[] v0_2 = ((com.yunke.repository.db.table.WechatFriendOperationRecordModel[]) this.b.toArray(v1_2));
        com.yunke.repository.db.AppDB.Companion.get(this.a).getWechatFriendOperationDao().wechatFriendOperationDelete(((com.yunke.repository.db.table.WechatFriendOperationRecordModel[]) java.util.Arrays.copyOf(v0_2, v0_2.length)));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
