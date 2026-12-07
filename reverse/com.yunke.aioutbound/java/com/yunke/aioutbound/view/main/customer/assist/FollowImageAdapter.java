package com.yunke.aioutbound.view.main.customer.assist;
final class FollowImageAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final kotlin.jvm.functions.Function1 a;

    public FollowImageAdapter(kotlin.jvm.functions.Function1 p1)
    {
        p1.getClass();
        this.a = p1;
        return;
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        p3.getClass();
        com.yunke.aioutbound.databinding.ItemCustomerFollowImageBinding v3_1 = com.yunke.aioutbound.databinding.ItemCustomerFollowImageBinding.inflate(this.getLayoutInflater(p3), p3, 0);
        v3_1.getClass();
        return new dl1(v3_1, this.a);
    }
}
