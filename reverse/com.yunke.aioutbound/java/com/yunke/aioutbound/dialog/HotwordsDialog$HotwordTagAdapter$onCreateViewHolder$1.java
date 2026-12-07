package com.yunke.aioutbound.dialog;
public final class HotwordsDialog$HotwordTagAdapter$onCreateViewHolder$1 extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public static final synthetic int c;
    public final synthetic com.yunke.aioutbound.databinding.ItemHotwordTagBinding a;
    public final synthetic com.yunke.aioutbound.dialog.HotwordsDialog$HotwordTagAdapter b;

    public HotwordsDialog$HotwordTagAdapter$onCreateViewHolder$1(com.yunke.aioutbound.databinding.ItemHotwordTagBinding p1, com.yunke.aioutbound.dialog.HotwordsDialog$HotwordTagAdapter p2)
    {
        this.a = p1;
        this.b = p2;
        super(p1);
        return;
    }

    public final void bindData(Object p3, int p4)
    {
        ((String) p3).getClass();
        com.yunke.aioutbound.dialog.a v0_0 = this.a;
        v0_0.tvTag.setText(((String) p3));
        v0_0.ibDelete.setOnClickListener(new com.yunke.aioutbound.dialog.a(this.b, p4));
        return;
    }
}
