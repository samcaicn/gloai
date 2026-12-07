package com.yunke.aioutbound.view.main.model;
public final class ModelSettingSectionAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemModelSettingSectionBinding a;
    public final com.yunke.aioutbound.view.main.model.ModelSettingAdapter b;

    public ModelSettingSectionAdapter$ViewHolder(android.view.ViewGroup p2, com.yunke.aioutbound.databinding.ItemModelSettingSectionBinding p3, com.yunke.lib_common.listener.OnItemClickListener p4)
    {
        p3.getClass();
        super(p3);
        super.a = p3;
        com.yunke.aioutbound.view.main.model.ModelSettingAdapter v0_1 = new com.yunke.aioutbound.view.main.model.ModelSettingAdapter(p4);
        super.b = v0_1;
        p3.itemRecyclerView.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(p2.getContext()));
        p3.itemRecyclerView.setNestedScrollingEnabled(0);
        p3.itemRecyclerView.setAdapter(v0_1);
        return;
    }

    public final void bindData(Object p5, int p6)
    {
        ((ho2) p5).getClass();
        int v0_1 = this.a;
        u34 v2 = ((ho2) p5).a;
        com.yunke.lib_common.util.AiScriptUiHelper.INSTANCE.applyGradientTitle(v0_1.tvTitle, v2.h());
        android.widget.ImageView v1_0 = v0_1.ivIcon;
        if (v2.c() == 0) {
            v1_0.setVisibility(8);
        } else {
            v1_0.setVisibility(0);
            v0_1.ivIcon.setImageResource(v2.c());
        }
        this.b.setList(kotlin.collections.CollectionsKt.toMutableList(((java.util.Collection) ((ho2) p5).b)));
        return;
    }
}
