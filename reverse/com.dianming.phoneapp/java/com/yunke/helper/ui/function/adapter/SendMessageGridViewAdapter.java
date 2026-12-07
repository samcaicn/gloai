package com.yunke.helper.ui.function.adapter;
public final class SendMessageGridViewAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static SendMessageGridViewAdapter()
    {
        return;
    }

    public SendMessageGridViewAdapter()
    {
        super(2131559701, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p3, com.luck.picture.lib.entity.LocalMedia p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        p3.setGone(2131363534, android.text.TextUtils.isEmpty(p4.getPath()));
        android.widget.ImageView v3_2 = ((android.widget.ImageView) p3.getView(2131363392));
        if (!android.text.TextUtils.isEmpty(p4.getPath())) {
            com.bumptech.glide.b.F(this.getContext()).O(p4.getPath()).p1(v3_2);
            return;
        } else {
            v3_2.setImageResource(2131231713);
            return;
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.luck.picture.lib.entity.LocalMedia) p2));
        return;
    }
}
