package com.yunke.aioutbound.dialog;
public final class ModelTemplateSelectDialog$TemplateCardAdapter$CardViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemTemplateSelectBinding a;
    public final kotlin.jvm.functions.Function2 b;
    public final com.yunke.aioutbound.dialog.ModelTemplateSelectDialog$TemplateTagAdapter c;
    public final boolean d;

    public ModelTemplateSelectDialog$TemplateCardAdapter$CardViewHolder(android.view.ViewGroup p3, com.yunke.aioutbound.databinding.ItemTemplateSelectBinding p4, kotlin.jvm.functions.Function2 p5)
    {
        p4.getClass();
        p5.getClass();
        super(p4);
        super.a = p4;
        super.b = p5;
        com.yunke.aioutbound.dialog.ModelTemplateSelectDialog$TemplateTagAdapter v0_1 = new com.yunke.aioutbound.dialog.ModelTemplateSelectDialog$TemplateTagAdapter(p5);
        super.c = v0_1;
        int v3_1 = com.yunke.lib_common.util.DisplayUtil.dip2px(p3.getContext(), 1090519040);
        p4.rvTags.setLayoutManager(new com.library.flowlayout.FlowLayoutManager());
        p4.rvTags.setItemAnimator(0);
        p4.rvTags.setAdapter(v0_1);
        if (!super.d) {
            ee.x(v3_1, v3_1, 0, 0, p4.rvTags);
            super.d = 1;
        }
        return;
    }

    public final void bindData(Object p6, int p7)
    {
        ((uo2) p6).getClass();
        android.widget.TextView v7_0 = this.a;
        int v1_2 = ((uo2) p6).b;
        java.util.List v2 = ((uo2) p6).d;
        if (v1_2 == 0) {
            v1_2 = "";
        }
        boolean v6_3;
        v7_0.tvName.setText(v1_2);
        v7_0.cbSelect.setChecked(((uo2) p6).c);
        if (!((uo2) p6).c) {
            v6_3 = co3.shape_template_card_bg;
        } else {
            v6_3 = co3.shape_template_card_bg_selected;
        }
        int v4;
        v7_0.cardLayout.setBackgroundResource(v6_3);
        boolean v6_6 = ((java.util.Collection) v2).isEmpty();
        int v1_1 = 8;
        if (v6_6) {
            v4 = 8;
        } else {
            v4 = 0;
        }
        v7_0.rvTags.setVisibility(v4);
        if (v6_6) {
            v1_1 = 0;
        }
        v7_0.tvEmptyTags.setVisibility(v1_1);
        this.c.setList(v2);
        return;
    }
}
