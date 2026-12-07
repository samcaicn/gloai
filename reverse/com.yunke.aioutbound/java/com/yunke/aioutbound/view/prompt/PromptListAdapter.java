package com.yunke.aioutbound.view.prompt;
public final class PromptListAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final com.yunke.lib_common.listener.OnItemClickListener a;

    public PromptListAdapter(com.yunke.lib_common.listener.OnItemClickListener p1)
    {
        p1.getClass();
        this.a = p1;
        return;
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        p3.getClass();
        com.yunke.aioutbound.databinding.ItemPromptBinding v0_1 = com.yunke.aioutbound.databinding.ItemPromptBinding.inflate(this.getLayoutInflater(p3), p3, 0);
        v0_1.getClass();
        return new com.yunke.aioutbound.view.prompt.PromptListAdapter$ViewHolder(p3, v0_1, this.a);
    }
}
