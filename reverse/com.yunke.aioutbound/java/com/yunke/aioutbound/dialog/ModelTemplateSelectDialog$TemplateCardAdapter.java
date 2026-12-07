package com.yunke.aioutbound.dialog;
public final class ModelTemplateSelectDialog$TemplateCardAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final kotlin.jvm.functions.Function2 a;

    public ModelTemplateSelectDialog$TemplateCardAdapter(kotlin.jvm.functions.Function2 p1)
    {
        p1.getClass();
        this.a = p1;
        return;
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        p3.getClass();
        com.yunke.aioutbound.databinding.ItemTemplateSelectBinding v0_1 = com.yunke.aioutbound.databinding.ItemTemplateSelectBinding.inflate(this.getLayoutInflater(p3), p3, 0);
        v0_1.getClass();
        return new com.yunke.aioutbound.dialog.ModelTemplateSelectDialog$TemplateCardAdapter$CardViewHolder(p3, v0_1, this.a);
    }
}
