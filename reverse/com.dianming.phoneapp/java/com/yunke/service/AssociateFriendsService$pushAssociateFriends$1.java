package com.yunke.service;
public final class AssociateFriendsService$pushAssociateFriends$1 extends com.yunke.net.a {
    final synthetic com.yunke.repository.db.table.AssociateFriendsModel a;
    final synthetic com.yunke.service.AssociateFriendsService b;
    final synthetic com.yunke.common.net.request.wechat.SaveRefTaskBody c;

    AssociateFriendsService$pushAssociateFriends$1(com.yunke.repository.db.table.AssociateFriendsModel p1, com.yunke.service.AssociateFriendsService p2, com.yunke.common.net.request.wechat.SaveRefTaskBody p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(com.yunke.common.net.entity.SaveRefTaskEntity p3)
    {
        com.yunke.repository.db.table.AssociateFriendsModel v3_1;
        super.onError(p3);
        com.yunke.util.GsonUtils.a.d(p3);
        com.yunke.service.AssociateFriendsService v0_4 = new StringBuilder();
        v0_4.append("微信关联上传失败 PushTaskDataService 。。。。。。。: ");
        if (p3 == null) {
            v3_1 = "";
        } else {
            v3_1 = p3.toString();
            if (v3_1 == null) {
            }
        }
        v0_4.append(v3_1);
        com.yunke.util.j.c("wxz", v0_4.toString());
        com.yunke.repository.db.table.AssociateFriendsModel v3_3 = this.a;
        if (v3_3 != null) {
            com.yunke.service.AssociateFriendsService.a(this.b, v3_3);
        }
        return;
    }

    public void b(com.yunke.common.net.entity.SaveRefTaskEntity p3)
    {
        com.yunke.util.GsonUtils.a.d(p3);
        com.yunke.service.AssociateFriendsService v0_4 = new StringBuilder();
        v0_4.append("微信关联上传成功 PushTaskDataService。。。。。。。: ");
        com.google.gson.Gson v1_2 = new com.google.gson.Gson();
        if (p3 == null) {
            p3 = "body--nuLL";
        }
        v0_4.append(v1_2.toJson(p3));
        com.yunke.util.j.c("wxz", v0_4.toString());
        com.yunke.repository.db.table.AssociateFriendsModel v3_3 = this.a;
        if (v3_3 != null) {
            com.yunke.service.AssociateFriendsService.a(this.b, v3_3);
        }
        return;
    }

    public void netFail(retrofit2.Call p8, String p9)
    {
        super.netFail(p8, p9);
        com.yunke.repository.db.AppDB.Companion.get(this.b).getAssociateFriendsDao().associateFriendsInsert(new com.yunke.repository.db.table.AssociateFriendsModel(0, com.yunke.util.GsonUtils.a.d(this.c), 0, 0, 13, 0));
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.common.net.entity.SaveRefTaskEntity) p1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.SaveRefTaskEntity) p1));
        return;
    }
}
