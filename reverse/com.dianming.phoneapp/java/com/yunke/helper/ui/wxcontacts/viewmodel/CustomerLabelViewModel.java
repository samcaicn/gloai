package com.yunke.helper.ui.wxcontacts.viewmodel;
public final class CustomerLabelViewModel extends com.yunke.helper.ui.base.BaseAndroidViewModel {
    public static final int c = 8;
    private final androidx.lifecycle.MutableLiveData b;

    static CustomerLabelViewModel()
    {
        return;
    }

    public CustomerLabelViewModel(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        super(p2);
        super.b = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final androidx.lifecycle.MutableLiveData a()
    {
        return this.b;
    }

    public final void b(String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "userWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "friendWxId");
        com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getWechatFriendLabelDao().wechatFriendLabelQueryFriendsLabels(p3, p4, p5);
        return;
    }
}
