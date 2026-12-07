package com.yunke.helper.ui.contacts.adapter;
public final class ContactsLabelAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static ContactsLabelAdapter()
    {
        return;
    }

    public ContactsLabelAdapter()
    {
        super(2131559575, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p2, com.yunke.common.net.entity.ContactsEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        p2.setText(2131365595, p3.getCustomerName());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.ContactsEntity) p2));
        return;
    }
}
