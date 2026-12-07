package com.yunke.aioutbound.view.main.call;
public final class DialAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final com.yunke.lib_common.listener.OnItemClickListener a;
    public final com.yunke.lib_common.listener.OnItemLongClickListener b;

    public DialAdapter(com.yunke.lib_common.listener.OnItemClickListener p1, com.yunke.lib_common.listener.OnItemLongClickListener p2)
    {
        p1.getClass();
        this.a = p1;
        this.b = p2;
        return;
    }

    public synthetic DialAdapter(com.yunke.lib_common.listener.OnItemClickListener p1, com.yunke.lib_common.listener.OnItemLongClickListener p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        p3.getClass();
        com.yunke.aioutbound.databinding.ItemDialBinding v0_1 = com.yunke.aioutbound.databinding.ItemDialBinding.inflate(this.getLayoutInflater(p3), p3, 0);
        v0_1.getClass();
        return new com.yunke.aioutbound.view.main.call.DialAdapter$ViewHolder(p3, v0_1, this.a, this.b);
    }
}
