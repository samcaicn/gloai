package com.yunke.helper.service;
public final class WeChatFriendsOperationsService$updateFriendCompanyWechat$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.service.WeChatFriendsOperationsService a;
    final synthetic String b;
    final synthetic String c;
    final synthetic Integer d;

    WeChatFriendsOperationsService$updateFriendCompanyWechat$2(com.yunke.helper.service.WeChatFriendsOperationsService p1, String p2, String p3, Integer p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p4)
    {
        super.onError(p4);
        com.yunke.helper.service.WeChatFriendsOperationsService.c(this.a, this.b, this.c, this.d);
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p1)
    {
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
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
