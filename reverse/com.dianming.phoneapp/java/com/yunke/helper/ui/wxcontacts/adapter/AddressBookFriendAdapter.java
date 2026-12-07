package com.yunke.helper.ui.wxcontacts.adapter;
public final class AddressBookFriendAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static AddressBookFriendAdapter()
    {
        return;
    }

    public AddressBookFriendAdapter()
    {
        super(2131559508, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p5, com.yunke.repository.db.table.AddressBookFriendModel p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "item");
        if (android.text.TextUtils.isEmpty(p6.getAvatarLocalPath())) {
            p5.setImageResource(2131363452, 2131232545);
        } else {
            com.bumptech.glide.b.F(this.getContext()).L(new java.io.File(p6.getAvatarLocalPath())).p1(((android.widget.ImageView) p5.getView(2131363452)));
        }
        p5.setText(2131365595, p6.getFriendPhoneRemark());
        p5.setImageResource(2131363831, 2131231197);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.repository.db.table.AddressBookFriendModel) p2));
        return;
    }
}
