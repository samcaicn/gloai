package com.yunke.home.ui.script;
public final class ScriptComposeGoodsAdapter extends androidx.recyclerview.widget.ListAdapter {
    public final j4.p a;
    public final j4.p b;
    public int c;

    public ScriptComposeGoodsAdapter(j4.p p2, j4.p p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "onItemClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onMoreClick");
        super(com.yunke.home.ui.script.ScriptComposeGoodsAdapter$a.a);
        super.a = p2;
        super.b = p3;
        super.c = -1;
        return;
    }

    public static final synthetic com.yunke.home.model.response.GoodsBean e(com.yunke.home.ui.script.ScriptComposeGoodsAdapter p0, int p1)
    {
        return ((com.yunke.home.model.response.GoodsBean) p0.getItem(p1));
    }

    public static final synthetic j4.p f(com.yunke.home.ui.script.ScriptComposeGoodsAdapter p0)
    {
        return p0.a;
    }

    public static final synthetic j4.p g(com.yunke.home.ui.script.ScriptComposeGoodsAdapter p0)
    {
        return p0.b;
    }

    public void h(com.yunke.home.ui.script.ScriptComposeGoodsAdapter$VH p2, int p3)
    {
        int v1_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "holder");
        com.yunke.home.model.response.GoodsBean v0_2 = ((com.yunke.home.model.response.GoodsBean) this.getItem(p3));
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
        if (p3 != this.c) {
            v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        p2.e(v0_2, p3, v1_2);
        return;
    }

    public com.yunke.home.ui.script.ScriptComposeGoodsAdapter$VH i(android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.home.databinding.ItemScriptComposeGoodsBinding v2_1 = com.yunke.home.databinding.ItemScriptComposeGoodsBinding.inflate(android.view.LayoutInflater.from(p2.getContext()), p2, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "inflate(...)");
        return new com.yunke.home.ui.script.ScriptComposeGoodsAdapter$VH(this, v2_1);
    }

    public final void j(int p3)
    {
        int v0_0 = this.c;
        this.c = p3;
        if (v0_0 != p3) {
            if ((v0_0 >= 0) && (v0_0 < this.getItemCount())) {
                this.notifyItemChanged(v0_0);
            }
            if ((p3 >= 0) && (p3 < this.getItemCount())) {
                this.notifyItemChanged(p3);
            }
        }
        return;
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.h(((com.yunke.home.ui.script.ScriptComposeGoodsAdapter$VH) p1), p2);
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p1, int p2)
    {
        return this.i(p1, p2);
    }
}
