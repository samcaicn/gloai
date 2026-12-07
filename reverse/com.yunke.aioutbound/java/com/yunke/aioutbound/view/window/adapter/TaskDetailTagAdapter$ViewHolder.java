package com.yunke.aioutbound.view.window.adapter;
public final class TaskDetailTagAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemTaskDetailTagBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;

    public TaskDetailTagAdapter$ViewHolder(android.view.ViewGroup p3, com.yunke.aioutbound.databinding.ItemTaskDetailTagBinding p4, com.yunke.lib_common.listener.OnItemClickListener p5)
    {
        p4.getClass();
        p5.getClass();
        super(p4);
        super.a = p4;
        super.b = p5;
        p4.recyclerView.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(p3.getContext(), 3));
        ee.x(com.yunke.lib_common.util.DisplayUtil.dip2px(p3.getContext(), 1084227584), com.yunke.lib_common.util.DisplayUtil.dip2px(p3.getContext(), 1089470464), com.yunke.lib_common.util.DisplayUtil.dip2px(p3.getContext(), 1084227584), com.yunke.lib_common.util.DisplayUtil.dip2px(p3.getContext(), 1089470464), p4.recyclerView);
        return;
    }

    public final void bindData(Object p3, int p4)
    {
        ((com.yunke.aioutbound.bean.TaskDetailTagBean) p3).getClass();
        androidx.recyclerview.widget.RecyclerView v4_0 = this.a;
        v4_0.tvTitle.setText(((com.yunke.aioutbound.bean.TaskDetailTagBean) p3).getTitle());
        androidx.recyclerview.widget.RecyclerView v4_1 = v4_0.recyclerView;
        com.yunke.aioutbound.view.window.adapter.TaskDetailTagItemAdapter v0_2 = new com.yunke.aioutbound.view.window.adapter.TaskDetailTagItemAdapter();
        v0_2.setList(((com.yunke.aioutbound.bean.TaskDetailTagBean) p3).getTagList());
        v0_2.setOnItemClickListener(this.b);
        v4_1.setAdapter(v0_2);
        return;
    }
}
