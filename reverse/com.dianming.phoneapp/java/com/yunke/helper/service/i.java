package com.yunke.helper.service;
public final synthetic class i implements java.lang.Runnable {
    public final synthetic com.yunke.helper.service.WeChatFriendsOperationsService a;
    public final synthetic com.yunke.repository.db.table.WechatFriendInformationModel b;

    public synthetic i(com.yunke.helper.service.WeChatFriendsOperationsService p1, com.yunke.repository.db.table.WechatFriendInformationModel p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.service.WeChatFriendsOperationsService.a(this.a, this.b);
        return;
    }
}
