package com.yunke.helper.ui.mine.adapter;
public final class InvitationRecordAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static InvitationRecordAdapter()
    {
        return;
    }

    public InvitationRecordAdapter()
    {
        super(2131559636, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p5, com.yunke.common.net.entity.InvitationInfoEntity p6)
    {
        String v0_6;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "item");
        p5.setText(2131365595, p6.getInviteesName());
        if (android.text.TextUtils.isEmpty(p6.getCreateTime())) {
            if (!android.text.TextUtils.isEmpty(p6.getBindTime())) {
                v0_6 = com.yunke.common.utils.e.H(p6.getBindTime());
            } else {
                v0_6 = "";
            }
        } else {
            v0_6 = com.yunke.common.utils.e.H(p6.getCreateTime());
        }
        p5.setText(2131365247, v0_6);
        p5.setText(2131365549, String.valueOf((((double) p6.getAmount()) / 4636737291354636288)));
        if (!p6.isEvenNumber()) {
            p5.setBackgroundResource(2131362535, 2131100721);
            return;
        } else {
            p5.setBackgroundResource(2131362535, 2131099988);
            return;
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.InvitationInfoEntity) p2));
        return;
    }
}
