package com.yunke.aioutbound.view.knowledge;
public final class KnowledgeAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemKnowledgeBinding b;
    public final com.yunke.lib_common.listener.OnItemClickListener c;
    public final String d;

    public KnowledgeAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemKnowledgeBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3, String p4)
    {
        p2.getClass();
        p3.getClass();
        p4.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        super.c = p3;
        super.d = p4;
        return;
    }

    public final void bindData(Object p7, int p8)
    {
        ((com.yunke.module_api.bean.KnowledgeBean) p7).getClass();
        android.widget.ImageButton v0_0 = this.b;
        n v1_3 = v0_0.ibClose;
        android.widget.TextView v3_1 = v0_0.tvTag;
        int v4 = 8;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.d, this.a.getContext().getString(com.yunke.lib_common.R$string.company_knowledge_base))) {
            v3_1.setVisibility(8);
            v4 = 0;
        } else {
            v3_1.setVisibility(0);
        }
        v1_3.setVisibility(v4);
        v0_0.tvName.setText(((com.yunke.module_api.bean.KnowledgeBean) p7).getFileTitle());
        v0_0.tvSize.setText(((com.yunke.module_api.bean.KnowledgeBean) p7).getSize());
        v0_0.ivIcon.setImageResource(((com.yunke.module_api.bean.KnowledgeBean) p7).getIcon());
        v0_0.ibClose.setOnClickListener(new n(this, p8, ((com.yunke.module_api.bean.KnowledgeBean) p7), 19));
        return;
    }
}
