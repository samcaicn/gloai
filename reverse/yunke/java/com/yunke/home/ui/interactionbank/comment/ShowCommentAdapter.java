package com.yunke.home.ui.interactionbank.comment;
public final class ShowCommentAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;

    public ShowCommentAdapter()
    {
        this(0, 0, 3, 0);
        return;
    }

    public ShowCommentAdapter(j4.l p3, j4.l p4)
    {
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        return;
    }

    public synthetic ShowCommentAdapter(j4.l p2, j4.l p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = 0;
        }
        if ((p4 & 2) != 0) {
            p3 = 0;
        }
        this(p2, p3);
        return;
    }

    public static synthetic void u(com.yunke.home.ui.interactionbank.comment.ShowCommentAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.interactionbank.comment.ShowCommentAdapter.y(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.interactionbank.comment.ShowCommentAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.interactionbank.comment.ShowCommentAdapter.x(p0, p1, p2);
        return;
    }

    public static final void x(com.yunke.home.ui.interactionbank.comment.ShowCommentAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.b;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static final void y(com.yunke.home.ui.interactionbank.comment.ShowCommentAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.w(p1, ((com.yunke.home.model.db.table.CommentMaterialEntity) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.z(p1, p2);
    }

    public void w(com.android.lib.base.adapter.recycler.BindingViewHolder p10, com.yunke.home.model.db.table.CommentMaterialEntity p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "item");
        com.yunke.home.ui.interactionbank.comment.b v0_5 = ((com.yunke.home.databinding.ItemShowCommenBinding) p10.a());
        v0_5.tvName.setText(p11.getName());
        androidx.constraintlayout.widget.ConstraintLayout v11_2 = kotlin.text.StringsKt__StringsKt.z0(p11.getKeyword(), new String[] {","}), 0, 0, 6, 0);
        v0_5.tvKeywordValue.setText(String.valueOf(v11_2.size()));
        v0_5.tvCommentWords.setAdapter(new com.yunke.home.ui.interactionbank.comment.ShowCommentAdapter$a(v11_2, v0_5));
        v0_5.ivMore.setOnClickListener(new com.yunke.home.ui.interactionbank.comment.a(this, p10));
        v0_5.getRoot().setOnClickListener(new com.yunke.home.ui.interactionbank.comment.b(this, p10));
        return;
    }

    public com.yunke.home.databinding.ItemShowCommenBinding z(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemShowCommenBinding v0_1 = com.yunke.home.databinding.ItemShowCommenBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }
}
