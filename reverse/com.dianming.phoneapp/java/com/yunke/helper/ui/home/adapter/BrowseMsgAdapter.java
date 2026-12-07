package com.yunke.helper.ui.home.adapter;
public final class BrowseMsgAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static BrowseMsgAdapter()
    {
        return;
    }

    public BrowseMsgAdapter()
    {
        super(2131559722, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p5, com.yunke.common.net.entity.MsgEntity$MsgDetailsEntity p6)
    {
        String v0_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "item");
        p5.setText(2131366050, "浏览提示");
        p5.setText(2131366034, com.yunke.common.utils.e.L(p6.getBrowseStartTime()));
        if (p6.getForwardType() != 2) {
            v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        p5.setGone(2131363285, v0_3);
        if (p6.getForwardType() != 2) {
            String v0_6 = p6.getNickName();
            String v6_1 = p6.getTitle();
            StringBuilder v1_3 = new StringBuilder();
            v1_3.append("好友");
            v1_3.append(v0_6);
            v1_3.append("浏览了您转发的文章【");
            v1_3.append(v6_1);
            v1_3.append("】");
            p5.setText(2131365517, v1_3.toString());
            return;
        } else {
            String v6_4 = p6.getNickName();
            String v0_10 = new StringBuilder();
            v0_10.append("好友");
            v0_10.append(v6_4);
            v0_10.append("浏览了您转发的【 免费领会员 】");
            p5.setText(2131365517, v0_10.toString());
            return;
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.MsgEntity$MsgDetailsEntity) p2));
        return;
    }
}
