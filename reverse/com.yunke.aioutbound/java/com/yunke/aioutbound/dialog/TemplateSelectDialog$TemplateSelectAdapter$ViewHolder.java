package com.yunke.aioutbound.dialog;
public final class TemplateSelectDialog$TemplateSelectAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemTemplateSelectSimpleBinding a;

    public TemplateSelectDialog$TemplateSelectAdapter$ViewHolder(com.yunke.aioutbound.databinding.ItemTemplateSelectSimpleBinding p1)
    {
        p1.getClass();
        super(p1);
        super.a = p1;
        return;
    }

    public final void bindData(Object p2, int p3)
    {
        ((gk4) p2).getClass();
        android.widget.CheckBox v1_1 = this.a;
        String v0 = ((gk4) p2).b;
        if (v0 == null) {
            v0 = "";
        }
        v1_1.tvName.setText(v0);
        v1_1.cbSelect.setChecked(((gk4) p2).c);
        return;
    }
}
