package com.yunke.aioutbound.view.script;
public final class ScriptTagAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final com.yunke.lib_common.listener.OnItemClickListener a;
    public final boolean b;
    public final int c;
    public com.yunke.module_db.bean.DataSourceEnum d;

    public ScriptTagAdapter(com.yunke.lib_common.listener.OnItemClickListener p1, boolean p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = com.yunke.module_db.bean.DataSourceEnum.LOCAL;
        return;
    }

    public final int getItemViewType(int p1)
    {
        return p1;
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p11, int p12)
    {
        p11.getClass();
        if (this.d != com.yunke.module_db.bean.DataSourceEnum.SERVER) {
            if (p12 == (this.getList().size() - 1)) {
                android.view.LayoutInflater v11_2 = this.a;
                if ((v11_2 != null) && (this.b)) {
                    com.yunke.aioutbound.view.script.ScriptTagAdapter$AddViewHolder v10_1 = new com.yunke.aioutbound.view.script.ScriptTagAdapter$AddViewHolder;
                    com.yunke.aioutbound.databinding.ItemScriptTagAddBinding v12_4 = com.yunke.aioutbound.databinding.ItemScriptTagAddBinding.inflate(android.view.LayoutInflater.from(p11.getContext()), p11, 0);
                    v12_4.getClass();
                    v10_1(p11, v12_4, v11_2);
                    return v10_1;
                }
            }
            com.yunke.aioutbound.databinding.ItemScriptTagBinding v6_0 = com.yunke.aioutbound.databinding.ItemScriptTagBinding.inflate(android.view.LayoutInflater.from(p11.getContext()), p11, 0);
            v6_0.getClass();
            return new com.yunke.aioutbound.view.script.ScriptTagAdapter$ViewHolder(p11, v6_0, this.b, this.c, this.a);
        } else {
            android.view.ViewGroup v5_1 = com.yunke.aioutbound.databinding.ItemScriptTagBinding.inflate(android.view.LayoutInflater.from(p11.getContext()), p11, 0);
            v5_1.getClass();
            return new com.yunke.aioutbound.view.script.ScriptTagAdapter$ViewHolder(p11, v5_1, this.b, this.c, this.a);
        }
    }
}
