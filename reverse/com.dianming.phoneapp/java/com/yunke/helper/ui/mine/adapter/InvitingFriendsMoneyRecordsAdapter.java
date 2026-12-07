package com.yunke.helper.ui.mine.adapter;
public final class InvitingFriendsMoneyRecordsAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static InvitingFriendsMoneyRecordsAdapter()
    {
        return;
    }

    public InvitingFriendsMoneyRecordsAdapter()
    {
        super(2131559637, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p5, com.yunke.common.net.entity.CashRecordsEntity p6)
    {
        int v0_8;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "item");
        p5.setText(2131365558, com.yunke.common.utils.e.I(p6.getCreateTime(), "MM-dd"));
        p5.setText(2131366034, com.yunke.common.utils.e.I(p6.getCreateTime(), "HH:mm"));
        p5.setGone(2131365320, kotlin.jvm.internal.Intrinsics.areEqual(p6.getWxStatus(), "FAIL"));
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p6.getWxStatus(), "FAIL")) {
            v0_8 = "#56C265";
        } else {
            v0_8 = "#F95F5E";
        }
        int v0_14;
        p5.setTextColor(2131365944, android.graphics.Color.parseColor(v0_8));
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p6.getWxStatus(), "FAIL")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p6.getWxStatus(), "SUCCESS")) {
                v0_14 = "提现中";
            } else {
                v0_14 = "提现成功";
            }
        } else {
            v0_14 = "提现失败";
        }
        p5.setText(2131365944, v0_14);
        int v0_16 = p6.getWxErrorMsg();
        if (v0_16 == 0) {
            v0_16 = "";
        }
        p5.setText(2131365320, v0_16);
        p5.setText(2131365549, String.valueOf((((double) p6.getAmount()) / 4636737291354636288)));
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.CashRecordsEntity) p2));
        return;
    }
}
