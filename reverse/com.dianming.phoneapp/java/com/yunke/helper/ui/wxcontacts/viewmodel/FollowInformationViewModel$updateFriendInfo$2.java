package com.yunke.helper.ui.wxcontacts.viewmodel;
public final class FollowInformationViewModel$updateFriendInfo$2 extends com.yunke.net.a {
    final synthetic int a;
    final synthetic com.yunke.helper.ui.wxcontacts.viewmodel.FollowInformationViewModel b;
    final synthetic String c;
    final synthetic String d;
    final synthetic String e;
    final synthetic String f;
    final synthetic String g;
    final synthetic String h;

    FollowInformationViewModel$updateFriendInfo$2(int p1, com.yunke.helper.ui.wxcontacts.viewmodel.FollowInformationViewModel p2, String p3, String p4, String p5, String p6, String p7, String p8)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        super.onError(p2);
        this.b.a().setValue(Boolean.FALSE);
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p5)
    {
        com.yunke.repository.db.dao.WechatFriendInformationDao v5_0 = this.a;
        if (v5_0 == 1) {
            com.yunke.repository.db.AppDB.Companion.get(this.b.getApplication()).getWechatFriendInformationDao().wechatFriendInformationUpdateSalesProgress(this.c, this.d, this.e, this.f);
            org.greenrobot.eventbus.EventBus.getDefault().postSticky(new com.yunke.helper.event.AddressBookGroupEvent());
        } else {
            if (v5_0 == 2) {
                com.yunke.repository.db.AppDB.Companion.get(this.b.getApplication()).getWechatFriendInformationDao().wechatFriendInformationUpdateContactResults(this.g, this.d, this.e, this.f);
            } else {
                if (v5_0 == 3) {
                    com.yunke.repository.db.AppDB.Companion.get(this.b.getApplication()).getWechatFriendInformationDao().wechatFriendInformationUpdateRemark(this.h, this.d, this.e, this.f);
                }
            }
        }
        this.b.a().setValue(Boolean.TRUE);
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        this.b.a().setValue(Boolean.FALSE);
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
