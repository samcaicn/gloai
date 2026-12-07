package com.yunke.lib_call.window;
public final class CallingAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {

    public CallingAdapter()
    {
        return;
    }

    public int getItemViewType(int p1)
    {
        return ((k70) this.getList().get(p1)).b.a();
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p1, int p2)
    {
        return this.onCreateViewHolder(p1, p2);
    }

    public com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder onCreateViewHolder(android.view.ViewGroup p2, int p3)
    {
        p2.getClass();
        if (p3 != if0.b.a()) {
            com.yunke.lib_call.window.CallingAdapter$SelfViewHolder v1_3 = new com.yunke.lib_call.window.CallingAdapter$SelfViewHolder;
            com.yunke.module_call.databinding.ItemCallingSelfBinding v3_2 = com.yunke.module_call.databinding.ItemCallingSelfBinding.inflate(android.view.LayoutInflater.from(p2.getContext()), p2, 0);
            v3_2.getClass();
            v1_3(p2, v3_2);
            return v1_3;
        } else {
            com.yunke.lib_call.window.CallingAdapter$SelfViewHolder v1_1 = new com.yunke.lib_call.window.CallingAdapter$ViewHolder;
            com.yunke.module_call.databinding.ItemCallingSelfBinding v3_5 = com.yunke.module_call.databinding.ItemCallingBinding.inflate(android.view.LayoutInflater.from(p2.getContext()), p2, 0);
            v3_5.getClass();
            v1_1(p2, v3_5);
            return v1_1;
        }
    }
}
