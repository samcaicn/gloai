package com.yunke.helper.citypicker.adapter;
public class CityListAdapter extends androidx.recyclerview.widget.RecyclerView$Adapter {
    private static final int i = 10;
    private static final int j = 11;
    private android.content.Context a;
    private java.util.List b;
    private java.util.List c;
    private int d;
    private com.yunke.helper.citypicker.adapter.a e;
    private androidx.recyclerview.widget.LinearLayoutManager f;
    private boolean g;
    private boolean h;

    public CityListAdapter(android.content.Context p1, java.util.List p2, java.util.List p3, int p4)
    {
        this.b = p2;
        this.a = p1;
        this.c = p3;
        this.d = p4;
        return;
    }

    static bridge synthetic com.yunke.helper.citypicker.adapter.a a(com.yunke.helper.citypicker.adapter.CityListAdapter p0)
    {
        return p0.e;
    }

    public void b(boolean p1)
    {
        this.h = p1;
        return;
    }

    public void c(com.yunke.helper.citypicker.adapter.CityListAdapter$c p5, int p6)
    {
        if (!(p5 instanceof com.yunke.helper.citypicker.adapter.CityListAdapter$DefaultViewHolder)) {
            if (((p5 instanceof com.yunke.helper.citypicker.adapter.CityListAdapter$HotViewHolder)) && (((y2.a) this.b.get(p5.getAdapterPosition())) != null)) {
                com.yunke.helper.citypicker.adapter.GridListAdapter v6_7 = new com.yunke.helper.citypicker.adapter.GridListAdapter(this.a, this.c);
                v6_7.d(this.e);
                ((com.yunke.helper.citypicker.adapter.CityListAdapter$HotViewHolder) p5).a.setAdapter(v6_7);
            }
        } else {
            com.yunke.helper.citypicker.adapter.GridListAdapter v6_6 = p5.getAdapterPosition();
            com.yunke.helper.citypicker.adapter.a v0_5 = ((y2.a) this.b.get(v6_6));
            if (v0_5 != null) {
                ((com.yunke.helper.citypicker.adapter.CityListAdapter$DefaultViewHolder) p5).a.setText(v0_5.b());
                ((com.yunke.helper.citypicker.adapter.CityListAdapter$DefaultViewHolder) p5).a.setOnClickListener(new com.yunke.helper.citypicker.adapter.CityListAdapter$b(this, v6_6, v0_5));
            }
        }
        return;
    }

    public com.yunke.helper.citypicker.adapter.CityListAdapter$c d(android.view.ViewGroup p3, int p4)
    {
        if (p4 == 10) {
            return new com.yunke.helper.citypicker.adapter.CityListAdapter$LocationViewHolder(android.view.LayoutInflater.from(this.a).inflate(2131559055, p3, 0));
        } else {
            if (p4 == 11) {
                return new com.yunke.helper.citypicker.adapter.CityListAdapter$HotViewHolder(android.view.LayoutInflater.from(this.a).inflate(2131559054, p3, 0));
            } else {
                return new com.yunke.helper.citypicker.adapter.CityListAdapter$DefaultViewHolder(android.view.LayoutInflater.from(this.a).inflate(2131559053, p3, 0));
            }
        }
    }

    public void e()
    {
        if ((this.g) && (this.f.findFirstVisibleItemPosition() == 0)) {
            this.g = 0;
        }
        return;
    }

    public void f(String p7)
    {
        com.yunke.helper.citypicker.adapter.CityListAdapter$a v0_0 = this.b;
        if ((v0_0 != null) && ((!v0_0.isEmpty()) && (!android.text.TextUtils.isEmpty(p7)))) {
            com.yunke.helper.citypicker.adapter.CityListAdapter$a v0_1 = this.b.size();
            int v2 = 0;
            while (v2 < v0_1) {
                if (android.text.TextUtils.equals(p7.substring(0, 1), ((y2.a) this.b.get(v2)).e().substring(0, 1))) {
                    androidx.recyclerview.widget.LinearLayoutManager v4_2 = this.f;
                    if (v4_2 != null) {
                        v4_2.scrollToPositionWithOffset(v2, 0);
                        if (!android.text.TextUtils.equals(p7.substring(0, 1), "定")) {
                            break;
                        }
                        new android.os.Handler().postDelayed(new com.yunke.helper.citypicker.adapter.CityListAdapter$a(this), 1000);
                        return;
                    }
                }
                v2++;
            }
        }
        return;
    }

    public void g(com.yunke.helper.citypicker.adapter.a p1)
    {
        this.e = p1;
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

    public int getItemViewType(int p4)
    {
        if (!android.text.TextUtils.equals("热", ((y2.a) this.b.get(p4)).e().substring(0, 1))) {
            return super.getItemViewType(p4);
        } else {
            return 11;
        }
    }

    public void h(androidx.recyclerview.widget.LinearLayoutManager p1)
    {
        this.f = p1;
        return;
    }

    public void i(java.util.List p1)
    {
        this.b = p1;
        this.notifyDataSetChanged();
        return;
    }

    public void j(y2.d p3, int p4)
    {
        int v1 = 0;
        this.b.remove(0);
        this.b.add(0, p3);
        if (this.d != p4) {
            v1 = 1;
        }
        this.g = v1;
        this.d = p4;
        this.e();
        return;
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.c(((com.yunke.helper.citypicker.adapter.CityListAdapter$c) p1), p2);
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p1, int p2)
    {
        return this.d(p1, p2);
    }
}
