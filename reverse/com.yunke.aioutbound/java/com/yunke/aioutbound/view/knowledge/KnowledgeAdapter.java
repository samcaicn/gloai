package com.yunke.aioutbound.view.knowledge;
public final class KnowledgeAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final com.yunke.lib_common.listener.OnItemClickListener a;
    public final String b;

    public KnowledgeAdapter(com.yunke.lib_common.listener.OnItemClickListener p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this.a = p1;
        this.b = p2;
        return;
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        p3.getClass();
        com.yunke.aioutbound.databinding.ItemKnowledgeBinding v0_1 = com.yunke.aioutbound.databinding.ItemKnowledgeBinding.inflate(this.getLayoutInflater(p3), p3, 0);
        v0_1.getClass();
        return new com.yunke.aioutbound.view.knowledge.KnowledgeAdapter$ViewHolder(p3, v0_1, this.a, this.b);
    }
}
