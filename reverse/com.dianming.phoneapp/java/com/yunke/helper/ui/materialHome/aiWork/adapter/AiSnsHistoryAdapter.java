package com.yunke.helper.ui.materialHome.aiWork.adapter;
public final class AiSnsHistoryAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static AiSnsHistoryAdapter()
    {
        return;
    }

    public AiSnsHistoryAdapter()
    {
        super(2131559543, 0, 2, 0);
        return;
    }

    private final void setTextColor(String p9, android.widget.TextView p10)
    {
        android.text.style.ForegroundColorSpan v0_1 = android.graphics.Color.parseColor("#FCB848");
        int v1_2 = android.graphics.Color.parseColor("#333333");
        int v9_1 = kotlin.text.StringsKt.indexOf$default(p9, "：", 0, 0, 6, 0);
        if (v9_1 == -1) {
            p10.setText(p9);
            return;
        } else {
            android.text.SpannableStringBuilder v3_2 = new android.text.SpannableStringBuilder(p9);
            int v9_2 = (v9_1 + 1);
            v3_2.setSpan(new android.text.style.ForegroundColorSpan(v0_1), 0, v9_2, 33);
            v3_2.setSpan(new android.text.style.StyleSpan(1), 0, v9_2, 33);
            v3_2.setSpan(new android.text.style.ForegroundColorSpan(v1_2), v9_2, p9.length(), 33);
            p10.setText(v3_2);
            return;
        }
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p3, com.yunke.common.net.entity.SnsInteractionHistoryEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        p3.setGone(2131363924, kotlin.jvm.internal.Intrinsics.areEqual(p4.getIsLike(), "0"));
        p3.setText(2131365595, p4.getWxNickName());
        p3.setText(2131365914, p4.getContent());
        p3.setText(2131366034, p4.getSendTime());
        p3.setText(2131365247, p4.getCreateTime());
        android.widget.TextView v3_2 = ((android.widget.TextView) p3.getView(2131365148));
        if (android.text.TextUtils.isEmpty(p4.getReply())) {
            v3_2.setText("");
            return;
        } else {
            String v4_2 = p4.getReply();
            StringBuilder v0_10 = new StringBuilder();
            v0_10.append("     AI智能回复：");
            v0_10.append(v4_2);
            this.setTextColor(v0_10.toString(), v3_2);
            return;
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.SnsInteractionHistoryEntity) p2));
        return;
    }
}
