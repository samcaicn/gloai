package com.yunke.helper.ui.wxcontacts.adapter;
public final class AddressBookPageAdapterKt$USER_COMPARATOR$1 extends androidx.recyclerview.widget.DiffUtil$ItemCallback {

    AddressBookPageAdapterKt$USER_COMPARATOR$1()
    {
        return;
    }

    public boolean a(com.yunke.repository.db.table.WechatFriendInformationModel p2, com.yunke.repository.db.table.WechatFriendInformationModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "oldItem");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "newItem");
        return 1;
    }

    public bridge synthetic boolean areContentsTheSame(Object p1, Object p2)
    {
        return this.a(((com.yunke.repository.db.table.WechatFriendInformationModel) p1), ((com.yunke.repository.db.table.WechatFriendInformationModel) p2));
    }

    public bridge synthetic boolean areItemsTheSame(Object p1, Object p2)
    {
        return this.b(((com.yunke.repository.db.table.WechatFriendInformationModel) p1), ((com.yunke.repository.db.table.WechatFriendInformationModel) p2));
    }

    public boolean b(com.yunke.repository.db.table.WechatFriendInformationModel p2, com.yunke.repository.db.table.WechatFriendInformationModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "oldItem");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "newItem");
        return 1;
    }
}
