package com.yunke.aioutbound.view.script;
public final class ScriptGroupAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemScriptGroupBinding a;

    public ScriptGroupAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemScriptGroupBinding p2)
    {
        p2.getClass();
        super(p2);
        super.a = p2;
        return;
    }

    public final void bindData(Object p1, int p2)
    {
        ((com.yunke.module_db.bean.ScriptGroupDbBean) p1).getClass();
        this.a.tvName.setText(((com.yunke.module_db.bean.ScriptGroupDbBean) p1).getName());
        return;
    }
}
