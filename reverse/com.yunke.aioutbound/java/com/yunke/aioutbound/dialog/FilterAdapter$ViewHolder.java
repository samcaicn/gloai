package com.yunke.aioutbound.dialog;
public final class FilterAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemFilterBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;

    public FilterAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemFilterBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p2;
        super.b = p3;
        return;
    }

    public final void bindData(Object p4, int p5)
    {
        ((jz0) p4).getClass();
        android.widget.Switch v0_0 = this.a;
        v0_0.tvName.setText(((jz0) p4).c());
        v0_0.tvRemark.setText(((jz0) p4).b());
        v0_0.mSwitch.setChecked(((jz0) p4).d());
        if (((jz0) p4).a() > 0) {
            v0_0.ivIcon.setImageResource(((jz0) p4).a());
        }
        android.widget.Switch v0_1 = v0_0.mSwitch;
        if (v0_1 != null) {
            v0_1.setOnClickListener(new n(this, p5, ((jz0) p4), 13));
        }
        return;
    }
}
