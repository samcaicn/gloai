package com.yunke.auxiliary.window;
public final class AuxiliaryAdapter$LeftViewHolder extends androidx.recyclerview.widget.RecyclerView$ViewHolder {
    private final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    private final android.view.ViewGroup parent;
    private final android.widget.TextView tvAIReply;
    private final android.widget.TextView tvContent;

    public AuxiliaryAdapter$LeftViewHolder(android.view.ViewGroup p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "itemView");
        super(p3);
        super.parent = p2;
        super.tvContent = ((android.widget.TextView) p3.findViewById(com.yunke.auxiliary.R$id.tvContent));
        super.tvAIReply = ((android.widget.TextView) p3.findViewById(com.yunke.auxiliary.R$id.tvAIReply));
        super.contentLayout = ((androidx.constraintlayout.widget.ConstraintLayout) p3.findViewById(com.yunke.auxiliary.R$id.contentLayout));
        return;
    }

    public final void bindData(com.yunke.auxiliary.bean.ChatBean p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "data");
        int v5_2 = this.tvContent;
        CharSequence v0_4 = this.parent.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "getContext(...)");
        String v1_0 = p4.getContent();
        if (v1_0 == null) {
            v1_0 = "";
        }
        v5_2.setText(this.highlightKeywords$module_auxiliary_release(v0_4, v1_0, p4.getKeywords()));
        this.tvAIReply.setText(((CharSequence) "你好，我们云客是中国企业级 AI 工作手机第一14000 + 客户认可，280 + 人团队产研实力雄厚，创新迭代快，全天响应客户而且我们现在有活动，买2送1哦！"));
        if (!p4.isNew()) {
            this.tvContent.setBackgroundResource(com.yunke.auxiliary.R$drawable.shape_left_bg);
            return;
        } else {
            this.tvContent.setBackgroundResource(com.yunke.auxiliary.R$drawable.shape_left_bg_new);
            return;
        }
    }

    public final androidx.constraintlayout.widget.ConstraintLayout getContentLayout()
    {
        return this.contentLayout;
    }

    public final android.view.ViewGroup getParent()
    {
        return this.parent;
    }

    public final android.widget.TextView getTvAIReply()
    {
        return this.tvAIReply;
    }

    public final android.widget.TextView getTvContent()
    {
        return this.tvContent;
    }

    public final CharSequence highlightKeywords$module_auxiliary_release(android.content.Context p8, String p9, java.util.List p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "content");
        if ((com.yunke.auxiliary.AuxiliaryUtil.isKeywordHighlightEnabled()) && ((((java.util.Collection) p10) != null) && ((!((java.util.Collection) p10).isEmpty()) && (((CharSequence) p9).length() != 0)))) {
            CharSequence v1_2 = new android.text.SpannableString(((CharSequence) p9));
            int v0_6 = androidx.core.content.ContextCompat.getColor(p8, com.yunke.auxiliary.R$color.color_FF3042);
            int v8_4 = ((int) android.util.TypedValue.applyDimension(2, 1098907648, p8.getResources().getDisplayMetrics()));
            java.util.Iterator v10_2 = ((Iterable) p10).iterator();
            while (v10_2.hasNext()) {
                int v2_3 = ((com.yunke.auxiliary.bean.KeywordBean) v10_2.next());
                if ((v2_3.getStart() >= 0) && ((v2_3.getEnd() <= p9.length()) && (v2_3.getEnd() > v2_3.getStart()))) {
                    v1_2.setSpan(new android.text.style.ForegroundColorSpan(v0_6), v2_3.getStart(), v2_3.getEnd(), 33);
                    v1_2.setSpan(new android.text.style.AbsoluteSizeSpan(v8_4), v2_3.getStart(), v2_3.getEnd(), 33);
                }
            }
            return ((CharSequence) v1_2);
        } else {
            return ((CharSequence) p9);
        }
    }
}
