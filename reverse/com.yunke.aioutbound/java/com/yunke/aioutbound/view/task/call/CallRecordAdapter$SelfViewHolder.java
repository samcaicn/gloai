package com.yunke.aioutbound.view.task.call;
public final class CallRecordAdapter$SelfViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.module_call.databinding.ItemCallingSelfBinding a;

    public CallRecordAdapter$SelfViewHolder(android.view.ViewGroup p1, com.yunke.module_call.databinding.ItemCallingSelfBinding p2)
    {
        p2.getClass();
        super(p2);
        super.a = p2;
        return;
    }

    public final void bindData(Object p1, int p2)
    {
        ((com.yunke.aioutbound.bean.CallingChatBean) p1).getClass();
        this.a.tvContent.setText(((com.yunke.aioutbound.bean.CallingChatBean) p1).getContent());
        return;
    }
}
