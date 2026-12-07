package com.yunke.home.ui.interactionbank.add;
public final class AddInteractionCommentTextAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public int b;
    public final j4.l c;
    public android.text.InputFilter$LengthFilter[] d;

    public AddInteractionCommentTextAdapter(int p3, j4.l p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onRemoveListener");
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        super.d = new android.text.InputFilter$LengthFilter[] {new android.text.InputFilter$LengthFilter(super.b)});
        return;
    }

    public static synthetic void u(com.yunke.home.ui.interactionbank.add.AddInteractionCommentTextAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.interactionbank.add.AddInteractionCommentTextAdapter.w(p0, p1, p2);
        return;
    }

    public static final void w(com.yunke.home.ui.interactionbank.add.AddInteractionCommentTextAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        p0.c.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.v(p1, ((com.yunke.home.ui.interactionbank.add.m) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.x(p1, p2);
    }

    public void v(com.android.lib.base.adapter.recycler.BindingViewHolder p6, com.yunke.home.ui.interactionbank.add.m p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        com.yunke.home.ui.interactionbank.add.i v0_5 = ((com.yunke.home.databinding.LayoutAddInteractionTextItemBinding) p6.a());
        android.text.TextWatcher v1_7 = v0_5.tvReplyMaxNum;
        String v2_7 = this.b;
        StringBuilder v3_0 = new StringBuilder();
        v3_0.append("/");
        v3_0.append(v2_7);
        v1_7.setText(v3_0.toString());
        v0_5.tvReplyInputNum.setText(String.valueOf(p7.a().length()));
        v0_5.etReplayContent.setFilters(((android.text.InputFilter[]) this.d));
        v0_5.etReplayContent.setText(p7.a());
        if ((v0_5.etReplayContent.getTag() != null) && ((v0_5.etReplayContent.getTag() instanceof android.text.TextWatcher))) {
            android.widget.EditText v7_7 = v0_5.etReplayContent;
            android.text.TextWatcher v1_3 = v7_7.getTag();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3, "null cannot be cast to non-null type android.text.TextWatcher");
            v7_7.removeTextChangedListener(((android.text.TextWatcher) v1_3));
        }
        android.widget.EditText v7_9 = new com.yunke.home.ui.interactionbank.add.AddInteractionCommentTextAdapter$a(v0_5, this, p6);
        v0_5.etReplayContent.addTextChangedListener(v7_9);
        v0_5.etReplayContent.setTag(v7_9);
        v0_5.ivDelete.setOnClickListener(new com.yunke.home.ui.interactionbank.add.i(this, p6));
        return;
    }

    public com.yunke.home.databinding.LayoutAddInteractionTextItemBinding x(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.LayoutAddInteractionTextItemBinding v0_3 = com.yunke.home.databinding.LayoutAddInteractionTextItemBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }

    public final void y(int p2)
    {
        this.b = p2;
        this.d = new android.text.InputFilter$LengthFilter[] {new android.text.InputFilter$LengthFilter(this.b)});
        this.notifyDataSetChanged();
        return;
    }
}
