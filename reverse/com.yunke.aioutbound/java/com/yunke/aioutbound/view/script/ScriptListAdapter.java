package com.yunke.aioutbound.view.script;
public final class ScriptListAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final com.yunke.lib_common.listener.OnItemClickListener a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;

    public ScriptListAdapter(com.yunke.lib_common.listener.OnItemClickListener p1, com.yunke.lib_common.listener.OnItemClickListener p2)
    {
        p1.getClass();
        p2.getClass();
        this.a = p1;
        this.b = p2;
        return;
    }

    public final int getItemViewType(int p1)
    {
        return ((com.yunke.aioutbound.bean.ScriptListBean) this.getList().get(p1)).getStatus();
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p4, int p5)
    {
        p4.getClass();
        com.yunke.lib_common.listener.OnItemClickListener v1 = this.b;
        com.yunke.aioutbound.view.script.ScriptListAdapter$TextViewHolder v3_2 = this.a;
        if (p5 != com.yunke.module_base.bean.SwitchEnum.OPEN.getStatus()) {
            if (p5 != com.yunke.module_base.bean.SwitchEnum.CLOSE.getStatus()) {
                com.yunke.aioutbound.view.script.ScriptListAdapter$TextViewHolder v3_1 = new com.yunke.aioutbound.view.script.ScriptListAdapter$TextViewHolder;
                com.yunke.aioutbound.databinding.ItemTextBinding v5_3 = com.yunke.aioutbound.databinding.ItemTextBinding.inflate(android.view.LayoutInflater.from(p4.getContext()), p4, 0);
                v5_3.getClass();
                v3_1(p4, v5_3);
                return v3_1;
            } else {
                com.yunke.aioutbound.databinding.ItemScriptListBinding v0_4 = com.yunke.aioutbound.databinding.ItemScriptListBinding.inflate(android.view.LayoutInflater.from(p4.getContext()), p4, 0);
                v0_4.getClass();
                return new com.yunke.aioutbound.view.script.ScriptListAdapter$CloseViewHolder(p4, v0_4, v3_2, v1);
            }
        } else {
            com.yunke.aioutbound.databinding.ItemScriptListBinding v0_8 = com.yunke.aioutbound.databinding.ItemScriptListBinding.inflate(android.view.LayoutInflater.from(p4.getContext()), p4, 0);
            v0_8.getClass();
            return new com.yunke.aioutbound.view.script.ScriptListAdapter$ViewHolder(p4, v0_8, v3_2, v1);
        }
    }
}
