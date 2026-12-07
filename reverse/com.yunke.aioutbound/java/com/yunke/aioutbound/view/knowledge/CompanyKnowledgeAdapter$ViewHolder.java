package com.yunke.aioutbound.view.knowledge;
public final class CompanyKnowledgeAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemCompanyKnowledgeBinding a;

    public CompanyKnowledgeAdapter$ViewHolder(com.yunke.aioutbound.databinding.ItemCompanyKnowledgeBinding p1)
    {
        p1.getClass();
        super(p1);
        super.a = p1;
        return;
    }

    public final void bindData(Object p2, int p3)
    {
        ((com.yunke.module_api.bean.DocumentBean) p2).getClass();
        android.widget.ImageView v1_2 = this.a;
        v1_2.tvName.setText(((com.yunke.module_api.bean.DocumentBean) p2).getName());
        v1_2.tvSize.setText(((com.yunke.module_api.bean.DocumentBean) p2).getFileSize());
        v1_2.ivIcon.setImageResource(((com.yunke.module_api.bean.DocumentBean) p2).getIcon());
        return;
    }
}
