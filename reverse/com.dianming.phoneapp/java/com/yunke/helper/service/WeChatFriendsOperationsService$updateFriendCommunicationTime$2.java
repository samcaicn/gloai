package com.yunke.helper.service;
public final class WeChatFriendsOperationsService$updateFriendCommunicationTime$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.service.WeChatFriendsOperationsService a;
    final synthetic com.yunke.repository.db.table.WechatFriendOperationRecordModel b;

    WeChatFriendsOperationsService$updateFriendCommunicationTime$2(com.yunke.helper.service.WeChatFriendsOperationsService p1, com.yunke.repository.db.table.WechatFriendOperationRecordModel p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        super.onError(p2);
        com.yunke.helper.service.WeChatFriendsOperationsService.b(this.a, this.b);
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p1)
    {
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        com.yunke.helper.service.WeChatFriendsOperationsService.b(this.a, this.b);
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
