package com.yunke.aioutbound.dialog;
public final class DataListAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {

    public DataListAdapter()
    {
        return;
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p2, int p3)
    {
        p2.getClass();
        com.yunke.aioutbound.databinding.ItemDataListBinding v1_2 = com.yunke.aioutbound.databinding.ItemDataListBinding.inflate(this.getLayoutInflater(p2), p2, 0);
        v1_2.getClass();
        return new com.yunke.aioutbound.dialog.DataListAdapter$ViewHolder(p2, v1_2);
    }
}
