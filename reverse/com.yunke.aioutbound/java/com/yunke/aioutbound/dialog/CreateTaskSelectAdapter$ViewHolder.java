package com.yunke.aioutbound.dialog;
public final class CreateTaskSelectAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemCreateTaskSelectBinding a;

    public CreateTaskSelectAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemCreateTaskSelectBinding p2)
    {
        p2.getClass();
        super(p2);
        super.a = p2;
        return;
    }

    public final void bindData(Object p2, int p3)
    {
        ((jz0) p2).getClass();
        android.widget.ImageView v1_2 = this.a;
        v1_2.tvContent.setText(((jz0) p2).c());
        if (((jz0) p2).a() > 0) {
            v1_2.ivIcon.setImageResource(((jz0) p2).a());
        }
        return;
    }
}
