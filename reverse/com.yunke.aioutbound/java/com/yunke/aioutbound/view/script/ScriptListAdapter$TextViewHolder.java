package com.yunke.aioutbound.view.script;
public final class ScriptListAdapter$TextViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemTextBinding b;

    public ScriptListAdapter$TextViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemTextBinding p2)
    {
        p2.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        return;
    }

    public final void bindData(Object p1, int p2)
    {
        ((com.yunke.aioutbound.bean.ScriptListBean) p1).getClass();
        this.b.tvText.setText(this.a.getContext().getString(com.yunke.lib_common.R$string.close_script));
        return;
    }
}
