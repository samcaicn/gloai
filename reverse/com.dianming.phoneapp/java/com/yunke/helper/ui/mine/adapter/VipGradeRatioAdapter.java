package com.yunke.helper.ui.mine.adapter;
public final class VipGradeRatioAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static VipGradeRatioAdapter()
    {
        return;
    }

    public VipGradeRatioAdapter()
    {
        super(2131559738, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p3, com.yunke.common.net.entity.InvitationInformationEntity$MemberPercent p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        p3.setText(2131365798, p4.getName());
        p3.setText(2131365799, p4.getPercent());
        if (!p4.isEvenNumber()) {
            p3.setBackgroundResource(2131362535, 2131099988);
            return;
        } else {
            p3.setBackgroundResource(2131362535, 2131100721);
            return;
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.InvitationInformationEntity$MemberPercent) p2));
        return;
    }
}
