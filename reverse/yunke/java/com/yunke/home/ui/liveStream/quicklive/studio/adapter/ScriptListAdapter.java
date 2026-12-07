package com.yunke.home.ui.liveStream.quicklive.studio.adapter;
public final class ScriptListAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public j4.p b;
    public j4.p c;
    public int d;
    public int e;

    public ScriptListAdapter()
    {
        super(0, 1, 0);
        super.d = -1;
        super.e = -1;
        return;
    }

    public static synthetic void u(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter.x(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter.w(p0, p1, p2);
        return;
    }

    public static final void w(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        Integer v0_2 = p0.getBindingAdapterPosition();
        if ((v0_2 >= null) && (v0_2 < p1.f())) {
            com.yunke.home.model.response.LiveScriptResponse v2_2 = ((com.yunke.home.model.response.LiveScriptResponse) p1.getItem(v0_2));
            if (v2_2 != null) {
                j4.p v1_1 = p1.b;
                if (v1_1 != null) {
                    v1_1.invoke(v2_2, Integer.valueOf(v0_2));
                }
            }
        }
        return;
    }

    public static final void x(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        Integer v0_2 = p0.getBindingAdapterPosition();
        if ((v0_2 >= null) && (v0_2 < p1.f())) {
            com.yunke.home.model.response.LiveScriptResponse v2_2 = ((com.yunke.home.model.response.LiveScriptResponse) p1.getItem(v0_2));
            if (v2_2 != null) {
                j4.p v1_1 = p1.c;
                if (v1_1 != null) {
                    v1_1.invoke(v2_2, Integer.valueOf(v0_2));
                }
            }
        }
        return;
    }

    public final void A(j4.p p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.c = p2;
        return;
    }

    public final void B(int p5, int p6)
    {
        int v0_0 = this.d;
        int v1 = this.e;
        this.d = p5;
        this.e = p6;
        java.util.LinkedHashSet v2_1 = new java.util.LinkedHashSet();
        if ((v0_0 >= 0) && (v0_0 < this.getItemCount())) {
            v2_1.add(Integer.valueOf(v0_0));
        }
        if ((v1 >= 0) && (v1 < this.getItemCount())) {
            v2_1.add(Integer.valueOf(v1));
        }
        if ((p5 >= null) && (p5 < this.getItemCount())) {
            v2_1.add(Integer.valueOf(p5));
        }
        if ((p6 >= 0) && (p6 < this.getItemCount())) {
            v2_1.add(Integer.valueOf(p6));
        }
        Integer v5_4 = v2_1.iterator();
        while (v5_4.hasNext()) {
            this.notifyItemChanged(((Number) v5_4.next()).intValue());
        }
        return;
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.q(((com.android.lib.base.adapter.recycler.BindingViewHolder) p1), p2);
        return;
    }

    public void q(com.android.lib.base.adapter.recycler.BindingViewHolder p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "viewHolder");
        String v0_7 = ((com.yunke.home.model.response.LiveScriptResponse) this.getItem(p7));
        if (v0_7 != null) {
            int v3_1;
            com.yunke.home.databinding.ItemScriptListBinding v1_1 = ((com.yunke.home.databinding.ItemScriptListBinding) p6.a());
            int v2_2 = v1_1.tvGoodsName;
            int v3_0 = v0_7.getGoods();
            if (v3_0 == 0) {
                v3_1 = "云端剧本";
            } else {
                v3_1 = v3_0.getName();
                if (v3_1 == 0) {
                }
            }
            v2_2.setText(v3_1);
            int v2_0 = v1_1.tvContentOmit;
            String v0_1 = v0_7.getContentOmit();
            if (v0_1 == null) {
                v0_1 = "";
            }
            String v0_3;
            v2_0.setText(v0_1);
            int v2_1 = 1;
            if (p7 != this.d) {
                v0_3 = 0;
            } else {
                v0_3 = 1;
            }
            if (p7 != this.e) {
                v2_1 = 0;
            }
            if (v0_3 == null) {
                String v0_8;
                v1_1.tvPreview.setVisibility(0);
                v1_1.pbPreview.setVisibility(8);
                if (v2_1 == 0) {
                    v0_8 = "试听";
                } else {
                    v0_8 = "停止";
                }
                v1_1.tvPreview.setText(v0_8);
            } else {
                v1_1.tvPreview.setVisibility(8);
                v1_1.pbPreview.setVisibility(0);
            }
            v1_1.getRoot().setOnClickListener(new r2.m(p6, this));
            r2.n v7_6 = new r2.n(p6, this);
            v1_1.tvPreview.setOnClickListener(v7_6);
            v1_1.pbPreview.setOnClickListener(v7_6);
            return;
        } else {
            return;
        }
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.y(p1, p2);
    }

    public com.yunke.home.databinding.ItemScriptListBinding y(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemScriptListBinding v0_3 = com.yunke.home.databinding.ItemScriptListBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }

    public final void z(j4.p p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.b = p2;
        return;
    }
}
