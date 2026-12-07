package com.yunke.home.ui.keyword;
public final class KeywordAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;

    public KeywordAdapter(j4.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onDeleteClick");
        super(0, 1, 0);
        super.b = p3;
        return;
    }

    public static final synthetic j4.l u(com.yunke.home.ui.keyword.KeywordAdapter p0)
    {
        return p0.b;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.v(p1, ((com.yunke.home.model.db.table.KeywordEntity) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.w(p1, p2);
    }

    public void v(com.android.lib.base.adapter.recycler.BindingViewHolder p7, com.yunke.home.model.db.table.KeywordEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "item");
        ((com.yunke.home.databinding.ItemKeywordManageBinding) p7.a()).tvName.setText(p8.getName());
        androidx.appcompat.widget.AppCompatImageView v0_1 = ((com.yunke.home.databinding.ItemKeywordManageBinding) p7.a()).ivDel;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "ivDel");
        x.c.n(v0_1, 0, new com.yunke.home.ui.keyword.KeywordAdapter$bindItem$1(this, p8), 1, 0);
        return;
    }

    public com.yunke.home.databinding.ItemKeywordManageBinding w(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemKeywordManageBinding v0_1 = com.yunke.home.databinding.ItemKeywordManageBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }
}
