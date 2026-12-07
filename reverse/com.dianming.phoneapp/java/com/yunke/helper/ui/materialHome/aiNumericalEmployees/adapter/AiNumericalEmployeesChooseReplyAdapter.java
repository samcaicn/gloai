package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter;
public final class AiNumericalEmployeesChooseReplyAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static AiNumericalEmployeesChooseReplyAdapter()
    {
        return;
    }

    public AiNumericalEmployeesChooseReplyAdapter()
    {
        super(2131559537, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p3, com.yunke.repository.model.GetNumberChooseReplyModel p4)
    {
        com.bumptech.glide.l v4_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        p3.setText(2131365595, p4.getName());
        com.bumptech.glide.b.F(this.getContext()).M(Integer.valueOf(p4.getLogo())).p1(((android.widget.ImageView) p3.getView(2131363481)));
        int v0_5 = com.bumptech.glide.b.F(this.getContext());
        if (!p4.isChoose()) {
            v4_2 = -1;
        } else {
            v4_2 = 2131232104;
        }
        v0_5.M(Integer.valueOf(v4_2)).p1(((android.widget.ImageView) p3.getView(2131363487)));
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.repository.model.GetNumberChooseReplyModel) p2));
        return;
    }
}
