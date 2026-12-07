package com.yunke.helper.ui.login.adapter;
public class LoginListEnterpriseAdapter extends androidx.recyclerview.widget.RecyclerView$Adapter {
    private java.util.List a;
    private android.content.Context b;

    public LoginListEnterpriseAdapter(android.content.Context p2)
    {
        this.a = new java.util.ArrayList();
        this.b = p2;
        return;
    }

    public void a(com.yunke.helper.ui.login.adapter.LoginListEnterpriseAdapter$ViewHolder p4, int p5)
    {
        com.yunke.common.net.entity.CompanyConfigEntity v5_2 = ((com.yunke.common.net.entity.CompanyConfigEntity) this.a.get(p5));
        if (v5_2 != null) {
            v5_2.getCompany();
            if (!android.text.TextUtils.isEmpty(v5_2.getHeadUrl())) {
                com.bumptech.glide.b.F(this.b).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i()).x(2131231034)).x0(2131231034))).O(com.yunke.material.tools.photo.a.a(v5_2.getHeadUrl())).p1(p4.d);
            }
            p4.b.setText(v5_2.getCompany());
            p4.a.setChecked(v5_2.ismTemp());
            p4.c.setText(v5_2.getCompanyCode());
            p4.a.setOnClickListener(new com.yunke.helper.ui.login.adapter.LoginListEnterpriseAdapter$1(this, v5_2, p4));
            p4.b.setOnClickListener(new com.yunke.helper.ui.login.adapter.LoginListEnterpriseAdapter$2(this, p4, v5_2));
        }
        return;
    }

    public com.yunke.helper.ui.login.adapter.LoginListEnterpriseAdapter$ViewHolder b(android.view.ViewGroup p3, int p4)
    {
        return new com.yunke.helper.ui.login.adapter.LoginListEnterpriseAdapter$ViewHolder(android.view.LayoutInflater.from(p3.getContext()).inflate(2131559642, 0));
    }

    public void c(String p4)
    {
        java.util.Iterator v0_1 = this.a.iterator();
        while (v0_1.hasNext()) {
            com.yunke.common.net.entity.CompanyConfigEntity v1_0 = ((com.yunke.common.net.entity.CompanyConfigEntity) v0_1.next());
            if (!v1_0.getCompanyCode().endsWith(p4)) {
                v1_0.setmTemp(0);
            }
        }
        this.notifyDataSetChanged();
        return;
    }

    public void d(java.util.List p1)
    {
        this.a = p1;
        this.notifyDataSetChanged();
        return;
    }

    public java.util.List getData()
    {
        return this.a;
    }

    public int getItemCount()
    {
        return this.a.size();
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.a(((com.yunke.helper.ui.login.adapter.LoginListEnterpriseAdapter$ViewHolder) p1), p2);
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p1, int p2)
    {
        return this.b(p1, p2);
    }
}
