package com.yunke.aioutbound.view.task.call;
public final class CallRecordAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {

    public CallRecordAdapter()
    {
        return;
    }

    public final int getItemViewType(int p1)
    {
        return ((com.yunke.aioutbound.bean.CallingChatBean) this.getList().get(p1)).getType().getType();
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p2, int p3)
    {
        p2.getClass();
        if (p3 != if0.b.a()) {
            com.yunke.aioutbound.view.task.call.CallRecordAdapter$SelfViewHolder v1_3 = new com.yunke.aioutbound.view.task.call.CallRecordAdapter$SelfViewHolder;
            com.yunke.module_call.databinding.ItemCallingSelfBinding v3_2 = com.yunke.module_call.databinding.ItemCallingSelfBinding.inflate(android.view.LayoutInflater.from(p2.getContext()), p2, 0);
            v3_2.getClass();
            v1_3(p2, v3_2);
            return v1_3;
        } else {
            com.yunke.aioutbound.view.task.call.CallRecordAdapter$SelfViewHolder v1_1 = new com.yunke.aioutbound.view.task.call.CallRecordAdapter$ViewHolder;
            com.yunke.module_call.databinding.ItemCallingSelfBinding v3_5 = com.yunke.module_call.databinding.ItemCallingBinding.inflate(android.view.LayoutInflater.from(p2.getContext()), p2, 0);
            v3_5.getClass();
            v1_1(p2, v3_5);
            return v1_1;
        }
    }
}
