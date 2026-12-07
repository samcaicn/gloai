package com.yunke.helper.ui.home.frag;
public final class FunctionGroupAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable = 8;
    private kotlin.jvm.functions.Function1 onClickListener;
    private kotlin.jvm.functions.Function1 onToolClickListener;

    static FunctionGroupAdapter()
    {
        return;
    }

    public FunctionGroupAdapter()
    {
        super(2131559585, 0, 2, 0);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.home.frag.FunctionGroupAdapter p0, com.yunke.repository.model.FunctionGroup p1, android.view.View p2)
    {
        com.yunke.helper.ui.home.frag.FunctionGroupAdapter.convert$lambda$0(p0, p1, p2);
        return;
    }

    private static final void convert$lambda$0(com.yunke.helper.ui.home.frag.FunctionGroupAdapter p0, com.yunke.repository.model.FunctionGroup p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        kotlin.jvm.functions.Function1 v0_1 = p0.onClickListener;
        if (v0_1 != null) {
            v0_1.invoke(p1);
        }
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p6, com.yunke.repository.model.FunctionGroup p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        p6.setText(2131365390, p7.getModuleName());
        if (!p7.getFunctions().isEmpty()) {
            com.yunke.helper.ui.home.frag.FunctionToolAdapter v1_2;
            p6.setGone(2131363939, 0);
            if (p6.getBindingAdapterPosition() == 0) {
                v1_2 = 0;
            } else {
                v1_2 = 1;
            }
            p6.setGone(2131363457, v1_2);
            ((android.widget.ImageView) p6.getView(2131363457)).setOnClickListener(new com.yunke.helper.ui.home.frag.d(this, p7));
            com.yunke.helper.ui.home.frag.FunctionToolAdapter v6_2 = ((androidx.recyclerview.widget.RecyclerView) p6.getView(2131364403));
            if (v6_2.getLayoutManager() == null) {
                v6_2.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(v6_2.getContext(), 4));
            }
            if (v6_2.getAdapter() == null) {
                v6_2.setAdapter(new com.yunke.helper.ui.home.frag.FunctionToolAdapter());
            }
            v6_2.setNestedScrollingEnabled(0);
            v6_2.setHasFixedSize(1);
            com.yunke.helper.ui.home.frag.FunctionToolAdapter v6_3 = v6_2.getAdapter();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_3, "null cannot be cast to non-null type com.yunke.helper.ui.home.frag.FunctionToolAdapter");
            com.yunke.helper.ui.home.frag.FunctionToolAdapter v6_4 = ((com.yunke.helper.ui.home.frag.FunctionToolAdapter) v6_3);
            v6_4.setOnToolClickListener(this.onToolClickListener);
            v6_4.setNewInstance(p7.getFunctions());
            return;
        } else {
            p6.setGone(2131363939, 1);
            return;
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.repository.model.FunctionGroup) p2));
        return;
    }

    public final void setOnClickListener(kotlin.jvm.functions.Function1 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.onClickListener = p2;
        return;
    }

    public final void setOnToolClickListener(kotlin.jvm.functions.Function1 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.onToolClickListener = p2;
        return;
    }
}
