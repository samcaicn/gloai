package com.yunke.helper.ui.wxWindows.chatGpt.adapter;
public final class GptChattingHistoryAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static GptChattingHistoryAdapter()
    {
        return;
    }

    public GptChattingHistoryAdapter()
    {
        super(2131559590, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p6, com.yunke.common.net.entity.gpt.GptChattingHistoryEntity p7)
    {
        String v0_15;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        if (p7.isRead() != 0) {
            v0_15 = 0;
        } else {
            v0_15 = 1;
        }
        String v0_2;
        p6.setVisible(2131363650, v0_15);
        if (p7.isRead() != 0) {
            v0_2 = "";
        } else {
            v0_2 = "           ";
        }
        String v0_9;
        int v2_1 = p7.getThirdFriendNickName();
        int v3_0 = p7.getCreateTime();
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append(v0_2);
        v4_1.append("以下是您与 ");
        v4_1.append(v2_1);
        v4_1.append(" ");
        v4_1.append(v3_0);
        v4_1.append("进行的智能沟通分析");
        p6.setText(2131365517, v4_1.toString());
        if (p7.getStatus() != 2) {
            v0_9 = 2131232220;
        } else {
            v0_9 = 2131232224;
        }
        String v0_13;
        p6.setImageResource(2131363459, v0_9);
        if (p7.getStatus() != 0) {
            if (p7.getStatus() != 1) {
                v0_13 = "智能分析生成失败，请重新尝试";
            } else {
                v0_13 = "智能分析已生成，点击查看";
            }
        } else {
            v0_13 = "生成中";
        }
        int v7_2;
        p6.setText(2131365790, v0_13);
        String v0_14 = this.getContext();
        if (p7.getStatus() != 2) {
            v7_2 = 2131099765;
        } else {
            v7_2 = 2131099807;
        }
        p6.setTextColor(2131365790, androidx.core.content.ContextCompat.getColor(v0_14, v7_2));
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.gpt.GptChattingHistoryEntity) p2));
        return;
    }
}
