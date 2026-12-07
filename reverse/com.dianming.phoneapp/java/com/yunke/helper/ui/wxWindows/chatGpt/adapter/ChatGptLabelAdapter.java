package com.yunke.helper.ui.wxWindows.chatGpt.adapter;
public final class ChatGptLabelAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static ChatGptLabelAdapter()
    {
        return;
    }

    public ChatGptLabelAdapter()
    {
        super(2131559567, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p4, com.yunke.common.net.entity.gpt.GptQuestionEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        p4.setText(2131365595, p5.e());
        ((androidx.constraintlayout.widget.ConstraintLayout) p4.getView(2131363389)).setSelected(p5.f());
        android.widget.TextView v4_2 = ((android.widget.TextView) p4.getView(2131365595));
        v4_2.setSelected(p5.f());
        if (!p5.f()) {
            v4_2.setCompoundDrawablesRelativeWithIntrinsicBounds(2131232223, 0, 0, 0);
            return;
        } else {
            v4_2.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
            return;
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.gpt.GptQuestionEntity) p2));
        return;
    }
}
