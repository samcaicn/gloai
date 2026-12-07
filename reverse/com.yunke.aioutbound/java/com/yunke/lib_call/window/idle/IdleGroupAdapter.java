package com.yunke.lib_call.window.idle;
public final class IdleGroupAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    private final com.yunke.lib_common.listener.OnItemClickListener mListener;

    public IdleGroupAdapter(com.yunke.lib_common.listener.OnItemClickListener p1)
    {
        p1.getClass();
        this.mListener = p1;
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p1, int p2)
    {
        return this.onCreateViewHolder(p1, p2);
    }

    public com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        p3.getClass();
        com.yunke.module_call.databinding.ItemIdleGroupBinding v0_1 = com.yunke.module_call.databinding.ItemIdleGroupBinding.inflate(this.getLayoutInflater(p3), p3, 0);
        v0_1.getClass();
        return new com.yunke.lib_call.window.idle.IdleGroupAdapter$ViewHolder(p3, v0_1, this.mListener);
    }
}
