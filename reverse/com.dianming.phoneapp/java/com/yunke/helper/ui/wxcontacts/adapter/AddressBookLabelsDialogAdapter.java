package com.yunke.helper.ui.wxcontacts.adapter;
public final class AddressBookLabelsDialogAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static AddressBookLabelsDialogAdapter()
    {
        return;
    }

    public AddressBookLabelsDialogAdapter()
    {
        super(2131559516, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p3, com.yunke.helper.ui.wxcontacts.Entity.AddressBookLabelsEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        p3.setText(2131365449, p4.a());
        ((android.widget.TextView) p3.getView(2131365449)).setSelected(p4.b());
        p3.setVisible(2131363478, p4.b());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.helper.ui.wxcontacts.Entity.AddressBookLabelsEntity) p2));
        return;
    }
}
