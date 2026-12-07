package com.yunke.helper.ui.home.frag;
public final class FunctionToolAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable = 8;
    private kotlin.jvm.functions.Function1 onToolClickListener;

    static FunctionToolAdapter()
    {
        return;
    }

    public FunctionToolAdapter()
    {
        super(2131559587, 0, 2, 0);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.home.frag.FunctionToolAdapter p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.home.frag.FunctionToolAdapter.setOnToolClickListener$lambda$0(p0, p1, p2, p3);
        return;
    }

    private static final void setOnToolClickListener$lambda$0(com.yunke.helper.ui.home.frag.FunctionToolAdapter p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        com.yunke.repository.model.HomeFunctionItem v2_2 = p1.getItem(p4);
        kotlin.jvm.functions.Function1 v1_1 = p1.onToolClickListener;
        if (v1_1 != null) {
            v1_1.invoke(((com.yunke.repository.model.HomeFunctionItem) v2_2));
        }
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p3, com.yunke.repository.model.HomeFunctionItem p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        p3.setText(2131366074, p4.getName());
        com.bumptech.glide.b.F(this.getContext()).X(((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i())).M(Integer.valueOf(p4.getIconId())).p1(((android.widget.ImageView) p3.getView(2131363807)));
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.repository.model.HomeFunctionItem) p2));
        return;
    }

    public final void setOnToolClickListener(kotlin.jvm.functions.Function1 p1)
    {
        this.onToolClickListener = p1;
        this.setOnItemClickListener(new com.yunke.helper.ui.home.frag.o(this));
        return;
    }
}
