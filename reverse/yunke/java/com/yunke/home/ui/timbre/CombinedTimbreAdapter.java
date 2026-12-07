package com.yunke.home.ui.timbre;
public final class CombinedTimbreAdapter extends androidx.recyclerview.widget.ListAdapter {
    public String a;
    public String b;
    public int c;
    public int d;
    public boolean e;
    public j4.p f;
    public j4.p g;
    public j4.l h;

    public CombinedTimbreAdapter()
    {
        super(com.yunke.home.ui.timbre.CombinedTimbreAdapter$a.a);
        return;
    }

    public static final synthetic com.yunke.home.ui.timbre.l e(com.yunke.home.ui.timbre.CombinedTimbreAdapter p0, int p1)
    {
        return ((com.yunke.home.ui.timbre.l) p0.getItem(p1));
    }

    public final void f()
    {
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.notifyDataSetChanged();
        return;
    }

    public final j4.p g()
    {
        return this.f;
    }

    public final j4.l h()
    {
        return this.h;
    }

    public final j4.p i()
    {
        return this.g;
    }

    public final int j()
    {
        return this.d;
    }

    public final int k()
    {
        return this.c;
    }

    public final String l()
    {
        return this.b;
    }

    public final String m()
    {
        return this.a;
    }

    public final boolean n()
    {
        return this.e;
    }

    public void o(com.yunke.home.ui.timbre.CombinedTimbreAdapter$ViewHolder p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "holder");
        com.yunke.home.ui.timbre.l v1_1 = this.getItem(p3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getItem(...)");
        p2.g(((com.yunke.home.ui.timbre.l) v1_1));
        return;
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.o(((com.yunke.home.ui.timbre.CombinedTimbreAdapter$ViewHolder) p1), p2);
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p1, int p2)
    {
        return this.p(p1, p2);
    }

    public com.yunke.home.ui.timbre.CombinedTimbreAdapter$ViewHolder p(android.view.ViewGroup p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "parent");
        com.yunke.home.databinding.ItemTimbreBinding v3_1 = com.yunke.home.databinding.ItemTimbreBinding.inflate(android.view.LayoutInflater.from(p3.getContext()), p3, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "inflate(...)");
        return new com.yunke.home.ui.timbre.CombinedTimbreAdapter$ViewHolder(this, v3_1);
    }

    public final void q(j4.p p1)
    {
        this.f = p1;
        return;
    }

    public final void r(j4.l p1)
    {
        this.h = p1;
        return;
    }

    public final void s(j4.p p1)
    {
        this.g = p1;
        return;
    }

    public final void t(String p1, int p2, int p3, boolean p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        this.notifyDataSetChanged();
        return;
    }

    public final void u(String p1)
    {
        this.a = p1;
        this.notifyDataSetChanged();
        return;
    }
}
