package com.yunke.helper.service;
public final class WeChatFriendsSyncService$uploadAvatars$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.service.WeChatFriendsSyncService a;

    WeChatFriendsSyncService$uploadAvatars$1(com.yunke.helper.service.WeChatFriendsSyncService p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "body");
        if ((p9.getData() != null) && (p9.getData().size() > 0)) {
            com.yunke.helper.service.WeChatFriendsSyncService v9_2 = p9.getData().iterator();
            while (v9_2.hasNext()) {
                com.yunke.repository.db.table.WechatFriendInformationModel v0_3 = ((com.yunke.repository.db.table.WechatFriendInformationModel) v9_2.next());
                com.yunke.repository.db.AppDB.Companion.get(this.a).getWechatFriendInformationDao().wechatFriendInformationUpdateAvatarUrl(v0_3.getFriendHeaderUrl(), new java.util.Date(), v0_3.getUserId(), v0_3.getUserWxId(), v0_3.getFriendWxId());
            }
            com.yunke.helper.service.WeChatFriendsSyncService.b(this.a);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
