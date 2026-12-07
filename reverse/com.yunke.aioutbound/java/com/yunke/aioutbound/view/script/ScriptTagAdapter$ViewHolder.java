package com.yunke.aioutbound.view.script;
public final class ScriptTagAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public static final synthetic int f;
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemScriptTagBinding b;
    public final boolean c;
    public final int d;
    public final com.yunke.lib_common.listener.OnItemClickListener e;

    public ScriptTagAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemScriptTagBinding p2, boolean p3, int p4, com.yunke.lib_common.listener.OnItemClickListener p5)
    {
        p2.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        super.c = p3;
        super.d = p4;
        super.e = p5;
        return;
    }

    public final void bindData(Object p6, int p7)
    {
        ((com.yunke.module_db.bean.ScriptTagDbBean) p6).getClass();
        t04 v1_10 = this.a;
        com.yunke.aioutbound.databinding.ItemScriptTagBinding v3 = this.b;
        if (this.d != com.yunke.module_base.bean.SwitchEnum.OPEN.getStatus()) {
            v3.tvTag.setTextColor(fn0.a(v1_10.getContext(), com.yunke.lib_common.R$color.color_98AAC4));
        } else {
            v3.tvTag.setTextColor(fn0.a(v1_10.getContext(), com.yunke.lib_common.R$color.app_text_color));
        }
        v3.tvTag.setText(((com.yunke.module_db.bean.ScriptTagDbBean) p6).getName());
        com.yunke.lib_common.listener.OnItemClickListener v4 = this.e;
        if (((com.yunke.module_db.bean.ScriptTagDbBean) p6).getDataSource() != com.yunke.module_db.bean.DataSourceEnum.LOCAL.getType()) {
            v3.ibDelete.setVisibility(8);
        } else {
            if ((v4 != null) && (this.c)) {
                v3.ibDelete.setVisibility(0);
            } else {
                v3.ibDelete.setVisibility(8);
            }
        }
        if (v4 != null) {
            android.widget.TextView v0_9 = v3.ibDelete;
            if (v0_9 != null) {
                v0_9.setOnClickListener(new t04(this, p7, ((com.yunke.module_db.bean.ScriptTagDbBean) p6)));
            }
            android.widget.TextView v0_10 = v3.tvTag;
            if (v0_10 != null) {
                v0_10.setOnClickListener(new t04(((com.yunke.module_db.bean.ScriptTagDbBean) p6), this, p7));
            }
        }
        return;
    }
}
