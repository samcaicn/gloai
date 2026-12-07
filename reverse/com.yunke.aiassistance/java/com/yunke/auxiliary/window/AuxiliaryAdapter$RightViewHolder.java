package com.yunke.auxiliary.window;
public final class AuxiliaryAdapter$RightViewHolder extends androidx.recyclerview.widget.RecyclerView$ViewHolder {
    private int lastTextLength;
    private final android.widget.TextView tvContent;

    public AuxiliaryAdapter$RightViewHolder(android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "itemView");
        super(p2);
        super.tvContent = ((android.widget.TextView) p2.findViewById(com.yunke.auxiliary.R$id.tvContent));
        return;
    }

    private final CharSequence buildAiPrefixText(android.content.Context p4, String p5)
    {
        int v5_8 = kotlin.text.StringsKt.trim(((CharSequence) p5)).toString();
        CharSequence v0_0 = new android.text.SpannableString(((CharSequence) new StringBuilder("  ").append(v5_8).toString()));
        int v1_4 = androidx.core.content.ContextCompat.getDrawable(p4, com.yunke.auxiliary.R$mipmap.iv_start_ai);
        if (v1_4 != 0) {
            v1_4.setBounds(0, 0, this.dpToPx(p4, 1097859072), this.dpToPx(p4, 1094713344));
            v0_0.setSpan(new android.text.style.ImageSpan(v1_4, 2), 0, 1, 33);
            return ((CharSequence) v0_0);
        } else {
            return ((CharSequence) v5_8);
        }
    }

    private final int dpToPx(android.content.Context p2, float p3)
    {
        return ((int) android.util.TypedValue.applyDimension(1, p3, p2.getResources().getDisplayMetrics()));
    }

    public final void bindData(com.yunke.auxiliary.bean.ChatBean p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        android.widget.TextView v3_3 = this.itemView.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "getContext(...)");
        int v2_1 = p2.getContent();
        if (v2_1 == 0) {
            v2_1 = "";
        }
        int v2_2 = this.buildAiPrefixText(v3_3, v2_1);
        this.tvContent.setText(v2_2);
        this.lastTextLength = v2_2.length();
        return;
    }

    public final android.widget.TextView getTvContent()
    {
        return this.tvContent;
    }

    public final void updateContent(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "content");
        android.widget.TextView v0_10 = this.itemView.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "getContext(...)");
        int v5_2 = this.buildAiPrefixText(v0_10, p5);
        if ((v5_2.length() <= this.lastTextLength) || (!kotlin.text.StringsKt.startsWith$default(v5_2, ((CharSequence) this.tvContent.getText().toString()), 0, 2, 0))) {
            this.tvContent.setText(v5_2);
        } else {
            this.tvContent.append(v5_2.subSequence(this.lastTextLength, v5_2.length()));
        }
        this.lastTextLength = v5_2.length();
        return;
    }
}
