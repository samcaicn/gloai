package com.yunke.module_auxiliary.window;
public final class AuxiliaryAdapter$RightViewHolder extends androidx.recyclerview.widget.RecyclerView$ViewHolder {
    private final android.widget.TextView tvContent;

    public AuxiliaryAdapter$RightViewHolder(android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "itemView");
        super(p2);
        super.tvContent = ((android.widget.TextView) p2.findViewById(com.yunke.module_auxiliary.R$id.tvContent));
        return;
    }

    public final void bindData(com.yunke.module_auxiliary.bean.ChatBean p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "data");
        this.tvContent.setText(p1.getContent());
        return;
    }

    public final android.widget.TextView getTvContent()
    {
        return this.tvContent;
    }
}
