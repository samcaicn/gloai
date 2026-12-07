package com.yunke.aioutbound.view.window.adapter;
public final class TaskDetailTagItemAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemTaskDetailTagItemBinding a;

    public TaskDetailTagItemAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemTaskDetailTagItemBinding p2)
    {
        p2.getClass();
        super(p2);
        super.a = p2;
        return;
    }

    public final void bindData(Object p2, int p3)
    {
        int v1_2;
        ((com.yunke.module_api.bean.SystemTagBean) p2).getClass();
        int v1_4 = this.a;
        v1_4.tvTag.setText(((com.yunke.module_api.bean.SystemTagBean) p2).getTagName());
        android.widget.ImageView v3_1 = v1_4.ivSelect;
        if (!((com.yunke.module_api.bean.SystemTagBean) p2).isSelected()) {
            v1_4.getRoot().setBackgroundResource(co3.shape_task_detail_tag_n);
            v1_2 = 8;
        } else {
            v1_4.getRoot().setBackgroundResource(co3.shape_task_detail_tag_p);
            v1_2 = 0;
        }
        v3_1.setVisibility(v1_2);
        return;
    }
}
