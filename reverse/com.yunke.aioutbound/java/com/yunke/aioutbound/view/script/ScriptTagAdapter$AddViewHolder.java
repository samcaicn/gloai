package com.yunke.aioutbound.view.script;
public final class ScriptTagAdapter$AddViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemScriptTagAddBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;

    public ScriptTagAdapter$AddViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemScriptTagAddBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p2.getClass();
        super(p2);
        super.a = p2;
        super.b = p3;
        return;
    }

    public final void bindData(Object p4, int p5)
    {
        ((com.yunke.module_db.bean.ScriptTagDbBean) p4).getClass();
        if (this.b != null) {
            android.widget.TextView v0_2 = this.a.tvAdd;
            if (v0_2 != null) {
                v0_2.setOnClickListener(new s04(this, p5, ((com.yunke.module_db.bean.ScriptTagDbBean) p4), 0));
            }
        }
        return;
    }
}
