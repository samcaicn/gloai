package com.yunke.aioutbound.view.main.customer.create;
public final class CreateCustomerAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final uo0 a;
    public android.widget.AutoCompleteTextView b;

    public CreateCustomerAdapter(uo0 p1)
    {
        p1.getClass();
        this.a = p1;
        return;
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        p3.getClass();
        com.yunke.aioutbound.databinding.ItemCreateCustomerFieldBinding v3_1 = com.yunke.aioutbound.databinding.ItemCreateCustomerFieldBinding.inflate(this.getLayoutInflater(p3), p3, 0);
        v3_1.getClass();
        return new com.yunke.aioutbound.view.main.customer.create.CreateCustomerAdapter$ViewHolder(v3_1, this.a, new qh(this, 5));
    }
}
