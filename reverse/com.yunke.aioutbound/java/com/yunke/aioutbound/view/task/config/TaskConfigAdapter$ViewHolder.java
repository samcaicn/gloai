package com.yunke.aioutbound.view.task.config;
public final class TaskConfigAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemTaskConfigBinding a;

    public TaskConfigAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemTaskConfigBinding p2)
    {
        p2.getClass();
        super(p2);
        super.a = p2;
        return;
    }

    public final void bindData(Object p2, int p3)
    {
        ((ii4) p2).getClass();
        androidx.recyclerview.widget.RecyclerView v1_2 = this.a;
        v1_2.tvTitle.setText(((ii4) p2).c());
        v1_2.ivIcon.setImageResource(((ii4) p2).a());
        if (!((ii4) p2).b().isEmpty()) {
            androidx.recyclerview.widget.RecyclerView v1_1 = v1_2.recyclerView;
            com.yunke.aioutbound.view.task.config.TaskConfigItemAdapter v3_3 = new com.yunke.aioutbound.view.task.config.TaskConfigItemAdapter();
            v3_3.setList(((ii4) p2).b());
            v1_1.setAdapter(v3_3);
        }
        return;
    }
}
