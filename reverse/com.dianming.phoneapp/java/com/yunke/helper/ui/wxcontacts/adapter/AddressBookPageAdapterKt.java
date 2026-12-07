package com.yunke.helper.ui.wxcontacts.adapter;
public final class AddressBookPageAdapterKt {
    private static final androidx.recyclerview.widget.DiffUtil$ItemCallback USER_COMPARATOR;

    static AddressBookPageAdapterKt()
    {
        com.yunke.helper.ui.wxcontacts.adapter.AddressBookPageAdapterKt.USER_COMPARATOR = new com.yunke.helper.ui.wxcontacts.adapter.AddressBookPageAdapterKt$USER_COMPARATOR$1();
        return;
    }

    public static final androidx.recyclerview.widget.DiffUtil$ItemCallback getUSER_COMPARATOR()
    {
        return com.yunke.helper.ui.wxcontacts.adapter.AddressBookPageAdapterKt.USER_COMPARATOR;
    }
}
