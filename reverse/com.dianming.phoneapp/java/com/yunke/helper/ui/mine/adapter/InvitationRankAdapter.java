package com.yunke.helper.ui.mine.adapter;
public final class InvitationRankAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static InvitationRankAdapter()
    {
        return;
    }

    public InvitationRankAdapter()
    {
        super(2131559635, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p6, com.yunke.common.net.entity.InviteRankEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        p6.setText(2131365642, String.valueOf(p7.getNumber()));
        p6.setText(2131365595, p7.getUserName());
        com.yunke.common.h v0_4 = (((double) p7.getAmount()) / 4636737291354636288);
        int v2_2 = new StringBuilder();
        v2_2.append("¥");
        v2_2.append(v0_4);
        p6.setText(2131365549, v2_2.toString());
        android.content.Context v1_2 = this.getContext();
        int v2_3 = p7.getUserAvatar();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "item.userAvatar");
        com.yunke.common.util.GlideUtils.a.m(v1_2, v2_3, ((android.widget.ImageView) p6.getView(2131363571)));
        com.yunke.common.h.a().j(this.getContext(), p7.getUserAvatar(), ((android.widget.ImageView) p6.getView(2131363571)), 2131232044);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.InviteRankEntity) p2));
        return;
    }
}
