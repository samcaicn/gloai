package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter;
public final class AiNumericalEmployeesChooseReplyWindowAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static AiNumericalEmployeesChooseReplyWindowAdapter()
    {
        return;
    }

    public AiNumericalEmployeesChooseReplyWindowAdapter()
    {
        super(2131559538, 0, 2, 0);
        super.addChildClickViewIds(new int[] {2131363745}));
        return;
    }

    private final boolean isSupportReplySetting(String p2)
    {
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p2, "wechat")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p2, "qw"))) {
            return 0;
        } else {
            return 1;
        }
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p3, com.yunke.repository.model.GetNumberChooseReplyModel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        p3.setText(2131365595, p4.getName());
        com.bumptech.glide.b.F(this.getContext()).M(Integer.valueOf(p4.getLogo())).p1(((android.widget.ImageView) p3.getView(2131363481)));
        p3.setVisible(2131363745, this.isSupportReplySetting(p4.getType()));
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.repository.model.GetNumberChooseReplyModel) p2));
        return;
    }

    public final void swapItems(int p2, int p3)
    {
        java.util.Collections.swap(this.getData(), p2, p3);
        this.notifyItemMoved(p2, p3);
        return;
    }
}
