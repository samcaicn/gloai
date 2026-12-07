package com.yunke.helper.ui.wxcontacts.viewmodel;
public final class AddressBookImportViewModel extends com.yunke.helper.ui.base.BaseAndroidViewModel {
    public static final int c = 8;
    private final androidx.lifecycle.LiveData b;

    static AddressBookImportViewModel()
    {
        return;
    }

    public AddressBookImportViewModel(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        super(p2);
        super.b = com.yunke.repository.db.AppDB.Companion.get(super.getApplication()).getAddressBookFriendDao().addressBookFriendQueryAll();
        return;
    }

    public final androidx.lifecycle.LiveData a()
    {
        return this.b;
    }
}
