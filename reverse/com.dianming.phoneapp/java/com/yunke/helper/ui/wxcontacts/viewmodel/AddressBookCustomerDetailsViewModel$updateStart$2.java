package com.yunke.helper.ui.wxcontacts.viewmodel;
public final class AddressBookCustomerDetailsViewModel$updateStart$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel a;
    final synthetic boolean b;

    AddressBookCustomerDetailsViewModel$updateStart$2(com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel p1, boolean p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p7)
    {
        super.onError(p7);
        com.yunke.repository.db.AppDB.Companion.get(this.a.getApplication()).getWechatFriendInformationDao().wechatFriendInfoUpdateStart((this.b ^ 1), new java.util.Date(), this.a.g(), this.a.h(), this.a.f());
        this.a.i().setValue(Boolean.valueOf((this.b ^ 1)));
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p5)
    {
        com.yunke.repository.db.AppDB.Companion.get(this.a.getApplication()).getWechatFriendInformationDao().wechatFriendInfoUpdateStart((this.b ^ 1), this.a.g(), this.a.h(), this.a.f());
        this.a.i().setValue(Boolean.valueOf((this.b ^ 1)));
        return;
    }

    public void netFail(retrofit2.Call p7, String p8)
    {
        super.netFail(p7, p8);
        com.yunke.repository.db.AppDB.Companion.get(this.a.getApplication()).getWechatFriendInformationDao().wechatFriendInfoUpdateStart((this.b ^ 1), new java.util.Date(), this.a.g(), this.a.h(), this.a.f());
        this.a.i().setValue(Boolean.valueOf((this.b ^ 1)));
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
