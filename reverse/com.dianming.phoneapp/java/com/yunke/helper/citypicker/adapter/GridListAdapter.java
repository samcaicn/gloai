package com.yunke.helper.citypicker.adapter;
public class GridListAdapter extends androidx.recyclerview.widget.RecyclerView$Adapter {
    public static final int d = 3;
    private android.content.Context a;
    private java.util.List b;
    private com.yunke.helper.citypicker.adapter.a c;

    public GridListAdapter(android.content.Context p1, java.util.List p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    static bridge synthetic com.yunke.helper.citypicker.adapter.a a(com.yunke.helper.citypicker.adapter.GridListAdapter p0)
    {
        return p0.c;
    }

    public void b(com.yunke.helper.citypicker.adapter.GridListAdapter$GridViewHolder p7, int p8)
    {
        p8 = p7.getAdapterPosition();
        y2.a v0_2 = ((y2.a) this.b.get(p8));
        if (v0_2 != null) {
            com.yunke.helper.citypicker.adapter.GridListAdapter$a v1_1 = this.a.getResources().getDisplayMetrics().widthPixels;
            String v2_1 = new android.util.TypedValue();
            this.a.getTheme().resolveAttribute(2130968959, v2_1, 1);
            com.yunke.helper.citypicker.adapter.GridListAdapter$a v1_5 = ((((v1_1 - this.a.getResources().getDimensionPixelSize(2131165285)) - (this.a.getResources().getDimensionPixelSize(v2_1.resourceId) * 2)) - this.a.getResources().getDimensionPixelSize(2131165292)) / 3);
            String v2_6 = p7.a.getLayoutParams();
            v2_6.width = v1_5;
            v2_6.height = -2;
            p7.a.setLayoutParams(v2_6);
            p7.b.setText(v0_2.b());
            p7.a.setOnClickListener(new com.yunke.helper.citypicker.adapter.GridListAdapter$a(this, p8, v0_2));
            return;
        } else {
            return;
        }
    }

    public com.yunke.helper.citypicker.adapter.GridListAdapter$GridViewHolder c(android.view.ViewGroup p3, int p4)
    {
        return new com.yunke.helper.citypicker.adapter.GridListAdapter$GridViewHolder(android.view.LayoutInflater.from(this.a).inflate(2131559052, p3, 0));
    }

    public void d(com.yunke.helper.citypicker.adapter.a p1)
    {
        this.c = p1;
        return;
    }

    public int getItemCount()
    {
        int v0_0 = this.b;
        if (v0_0 != 0) {
            return v0_0.size();
        } else {
            return 0;
        }
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.b(((com.yunke.helper.citypicker.adapter.GridListAdapter$GridViewHolder) p1), p2);
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p1, int p2)
    {
        return this.c(p1, p2);
    }
}
