package com.yunke.aioutbound.dialog;
final class HotwordsDialog$HotwordTagAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final kotlin.jvm.functions.Function1 a;

    public HotwordsDialog$HotwordTagAdapter(kotlin.jvm.functions.Function1 p1)
    {
        p1.getClass();
        this.a = p1;
        return;
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p2, int p3)
    {
        p2.getClass();
        com.yunke.aioutbound.databinding.ItemHotwordTagBinding v2_1 = com.yunke.aioutbound.databinding.ItemHotwordTagBinding.inflate(android.view.LayoutInflater.from(p2.getContext()), p2, 0);
        v2_1.getClass();
        return new com.yunke.aioutbound.dialog.HotwordsDialog$HotwordTagAdapter$onCreateViewHolder$1(v2_1, this);
    }
}
