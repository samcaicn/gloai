package com.yunke.aioutbound.dialog;
public final class ModelTemplateSelectDialog$TemplateTagAdapter$TagViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemTemplateTagBinding a;
    public final kotlin.jvm.functions.Function2 b;

    public ModelTemplateSelectDialog$TemplateTagAdapter$TagViewHolder(com.yunke.aioutbound.databinding.ItemTemplateTagBinding p1, kotlin.jvm.functions.Function2 p2)
    {
        p1.getClass();
        p2.getClass();
        super(p1);
        super.a = p1;
        super.b = p2;
        return;
    }

    public final void bindData(Object p3, int p4)
    {
        ((to2) p3).getClass();
        android.widget.TextView v4_0 = this.a;
        v4_0.tvTag.setText(((to2) p3).a);
        v4_0.tvTag.setOnClickListener(new dt1(1, this, ((to2) p3)));
        return;
    }
}
