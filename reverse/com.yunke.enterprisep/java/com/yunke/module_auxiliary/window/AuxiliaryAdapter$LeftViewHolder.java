package com.yunke.module_auxiliary.window;
public final class AuxiliaryAdapter$LeftViewHolder extends androidx.recyclerview.widget.RecyclerView$ViewHolder {
    private final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    private final android.view.View hLine;
    private final android.view.ViewGroup parent;
    private final android.widget.TextView tvAIReply;
    private final android.widget.TextView tvContent;
    private final android.widget.TextView tvSuggestion;
    private final android.view.View vLine;

    public AuxiliaryAdapter$LeftViewHolder(android.view.ViewGroup p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "itemView");
        super(p3);
        super.parent = p2;
        super.tvContent = ((android.widget.TextView) p3.findViewById(com.yunke.module_auxiliary.R$id.tvContent));
        super.tvAIReply = ((android.widget.TextView) p3.findViewById(com.yunke.module_auxiliary.R$id.tvAIReply));
        super.tvSuggestion = ((android.widget.TextView) p3.findViewById(com.yunke.module_auxiliary.R$id.tvSuggestion));
        super.contentLayout = ((androidx.constraintlayout.widget.ConstraintLayout) p3.findViewById(com.yunke.module_auxiliary.R$id.contentLayout));
        super.hLine = p3.findViewById(com.yunke.module_auxiliary.R$id.hLine);
        super.vLine = p3.findViewById(com.yunke.module_auxiliary.R$id.vLine);
        return;
    }

    public final void bindData(com.yunke.module_auxiliary.bean.ChatBean p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        this.tvContent.setText(p2.getContent());
        this.tvAIReply.setText("你好，我们云客是中国企业级 AI 工作手机第一14000 + 客户认可，280 + 人团队产研实力雄厚，创新迭代快，全天响应客户而且我们现在有活动，买2送1哦！");
        if (!p2.isNew()) {
            this.tvContent.setBackgroundResource(com.yunke.module_auxiliary.R$drawable.shape_left_bg);
        } else {
            this.tvContent.setBackgroundResource(com.yunke.module_auxiliary.R$drawable.shape_left_bg_new);
        }
        return;
    }

    public final androidx.constraintlayout.widget.ConstraintLayout getContentLayout()
    {
        return this.contentLayout;
    }

    public final android.view.View getHLine()
    {
        return this.hLine;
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

    public final android.widget.TextView getTvSuggestion()
    {
        return this.tvSuggestion;
    }

    public final android.view.View getVLine()
    {
        return this.vLine;
    }
}
