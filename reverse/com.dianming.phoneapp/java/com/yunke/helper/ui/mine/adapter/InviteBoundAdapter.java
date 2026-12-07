package com.yunke.helper.ui.mine.adapter;
public final class InviteBoundAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static InviteBoundAdapter()
    {
        return;
    }

    public InviteBoundAdapter()
    {
        super(2131559636, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p3, com.yunke.common.net.entity.InvitationBoundEntity p4)
    {
        int v4_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        p3.setText(2131365595, p4.getInviteesName());
        p3.setText(2131365247, p4.getInviteesPhone());
        if (!android.text.TextUtils.isEmpty(p4.getRegisterTime())) {
            v4_2 = com.yunke.common.utils.e.H(p4.getRegisterTime());
        } else {
            v4_2 = "";
        }
        p3.setText(2131365549, v4_2);
        p3.setTextColor(2131365549, android.graphics.Color.parseColor("#333333"));
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.InvitationBoundEntity) p2));
        return;
    }
}
