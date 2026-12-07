package com.yunke.helper.ui.wxcontacts.viewmodel;
public final class AddressBookSearchViewModel$updateFriendsalesProgress$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookSearchViewModel a;
    final synthetic String b;
    final synthetic String c;
    final synthetic String d;
    final synthetic String e;

    AddressBookSearchViewModel$updateFriendsalesProgress$2(com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookSearchViewModel p1, String p2, String p3, String p4, String p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        super.onError(p2);
        this.a.c().setValue(Boolean.FALSE);
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p5)
    {
        com.yunke.repository.db.AppDB.Companion.get(this.a.getApplication()).getWechatFriendInformationDao().wechatFriendInformationUpdateSalesProgress(this.b, this.c, this.d, this.e);
        this.a.c().setValue(Boolean.TRUE);
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        this.a.c().setValue(Boolean.FALSE);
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
