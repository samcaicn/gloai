package com.yunke.aioutbound.view.task;
public final class AITaskDetailAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final com.yunke.lib_common.listener.OnItemClickListener a;
    public boolean b;

    public AITaskDetailAdapter(com.yunke.lib_common.listener.OnItemClickListener p1)
    {
        p1.getClass();
        this.a = p1;
        return;
    }

    public static java.util.ArrayList f(java.util.List p4, java.util.List p5)
    {
        java.util.HashSet v0_1 = new java.util.HashSet((p4.size() + p5.size()));
        java.util.ArrayList v5_4 = ((Iterable) p5).iterator();
        while (v5_4.hasNext()) {
            Object v1_5 = ((com.yunke.module_api.bean.TaskDetailBean) v5_4.next());
            if (v1_5.getId().length() > 0) {
                v0_1.add(v1_5.getId());
            }
        }
        java.util.ArrayList v5_2 = new java.util.ArrayList();
        java.util.Iterator v4_2 = ((Iterable) p4).iterator();
        while (v4_2.hasNext()) {
            Object v1_3 = v4_2.next();
            boolean v2_1 = ((com.yunke.module_api.bean.TaskDetailBean) v1_3);
            if ((v2_1.getId().length() == 0) || (v0_1.add(v2_1.getId()))) {
                v5_2.add(v1_3);
            }
        }
        return v5_2;
    }

    public final void addData(int p4, Object p5)
    {
        ((com.yunke.module_api.bean.TaskDetailBean) p5).getClass();
        if (((com.yunke.module_api.bean.TaskDetailBean) p5).getId().length() > 0) {
            java.util.Iterator v0_4 = ((Iterable) this.getMList());
            if ((!(v0_4 instanceof java.util.Collection)) || (!((java.util.Collection) v0_4).isEmpty())) {
                java.util.Iterator v0_0 = v0_4.iterator();
                while (v0_0.hasNext()) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.module_api.bean.TaskDetailBean) v0_0.next()).getId(), ((com.yunke.module_api.bean.TaskDetailBean) p5).getId())) {
                        return;
                    }
                }
            }
        }
        super.addData(p4, ((com.yunke.module_api.bean.TaskDetailBean) p5));
        return;
    }

    public final void addData(java.util.List p2)
    {
        p2.getClass();
        java.util.ArrayList v2_1 = com.yunke.aioutbound.view.task.AITaskDetailAdapter.f(p2, this.getMList());
        if (!v2_1.isEmpty()) {
            super.addData(v2_1);
            return;
        } else {
            return;
        }
    }

    public final bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.onBindViewHolder(((com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder) p1), p2);
        return;
    }

    public final void onBindViewHolder(com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder p3, int p4)
    {
        p3.getClass();
        ((com.yunke.aioutbound.view.task.AITaskDetailAdapter$ViewHolder) p3).c = this.b;
        super.onBindViewHolder(p3, p4);
        return;
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        p3.getClass();
        com.yunke.aioutbound.databinding.ItemTaskDetailBinding v0_1 = com.yunke.aioutbound.databinding.ItemTaskDetailBinding.inflate(this.getLayoutInflater(p3), p3, 0);
        v0_1.getClass();
        return new com.yunke.aioutbound.view.task.AITaskDetailAdapter$ViewHolder(p3, v0_1, this.a);
    }

    public final void setList(java.util.List p2)
    {
        p2.getClass();
        super.setList(com.yunke.aioutbound.view.task.AITaskDetailAdapter.f(p2, kotlin.collections.CollectionsKt.emptyList()));
        return;
    }
}
