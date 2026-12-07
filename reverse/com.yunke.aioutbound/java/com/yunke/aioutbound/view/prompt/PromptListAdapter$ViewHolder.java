package com.yunke.aioutbound.view.prompt;
public final class PromptListAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemPromptBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;

    public PromptListAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemPromptBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p2;
        super.b = p3;
        return;
    }

    public final void bindData(Object p7, int p8)
    {
        int v2_1;
        ((com.yunke.aioutbound.bean.PromptBean) p7).getClass();
        android.widget.TextView v0_0 = this.a;
        v0_0.tvName.setText(((com.yunke.aioutbound.bean.PromptBean) p7).getName());
        v0_0.tvContent.setText(((com.yunke.aioutbound.bean.PromptBean) p7).getContent());
        fg3 v1_0 = v0_0.ivCheck;
        int v3_0 = v0_0.ibDelete;
        int v5 = 8;
        if (!((com.yunke.aioutbound.bean.PromptBean) p7).isSelect()) {
            v3_0.setVisibility(0);
            v2_1 = 8;
        } else {
            v3_0.setVisibility(8);
            v2_1 = 0;
        }
        v1_0.setVisibility(v2_1);
        if (!((com.yunke.aioutbound.bean.PromptBean) p7).isSelect()) {
            v5 = 0;
        }
        v0_0.tvUse.setVisibility(v5);
        fg3 v1_3 = v0_0.getRoot();
        if (v1_3 != null) {
            v1_3.setOnClickListener(new fg3(this, p8, ((com.yunke.aioutbound.bean.PromptBean) p7), 0));
        }
        fg3 v1_4 = v0_0.ibDelete;
        if (v1_4 != null) {
            v1_4.setOnClickListener(new fg3(this, p8, ((com.yunke.aioutbound.bean.PromptBean) p7), 1));
        }
        android.widget.TextView v0_1 = v0_0.tvUse;
        if (v0_1 != null) {
            v0_1.setOnClickListener(new fg3(this, p8, ((com.yunke.aioutbound.bean.PromptBean) p7), 2));
        }
        return;
    }
}
