package com.yunke.helper.ui.wxcontacts.adapter;
public final class AddressBookDialogAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static AddressBookDialogAdapter()
    {
        return;
    }

    public AddressBookDialogAdapter()
    {
        super(2131559504, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p4, Object p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        if (!(p5 instanceof com.yunke.common.net.entity.SalesProgressEntity)) {
            if ((p5 instanceof com.yunke.common.net.entity.ContactResultsEntity)) {
                p4.setText(2131365595, ((com.yunke.common.net.entity.ContactResultsEntity) p5).getName());
                p4.setVisible(2131363478, ((com.yunke.common.net.entity.ContactResultsEntity) p5).isFlag());
            }
            return;
        } else {
            p4.setText(2131365595, ((com.yunke.common.net.entity.SalesProgressEntity) p5).getName());
            p4.setVisible(2131363478, ((com.yunke.common.net.entity.SalesProgressEntity) p5).isFlag());
            return;
        }
    }
}
