package com.yunke.home.ui.newai.adapter;
public final class DatasetChooseAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final java.util.Set b;
    public final java.text.SimpleDateFormat c;

    public DatasetChooseAdapter()
    {
        super(0, 1, 0);
        super.b = new java.util.LinkedHashSet();
        super.c = new java.text.SimpleDateFormat("yyyy/MM/dd", java.util.Locale.getDefault());
        return;
    }

    public static synthetic void u(com.yunke.home.ui.newai.adapter.DatasetChooseAdapter p0, com.yunke.home.model.response.Dataset p1, int p2, android.view.View p3)
    {
        com.yunke.home.ui.newai.adapter.DatasetChooseAdapter.x(p0, p1, p2, p3);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.newai.adapter.DatasetChooseAdapter p0, com.yunke.home.model.response.Dataset p1, int p2, android.view.View p3)
    {
        com.yunke.home.ui.newai.adapter.DatasetChooseAdapter.y(p0, p1, p2, p3);
        return;
    }

    public static final void x(com.yunke.home.ui.newai.adapter.DatasetChooseAdapter p0, com.yunke.home.model.response.Dataset p1, int p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        p0.D(p1.getId());
        p0.notifyItemChanged(p2);
        return;
    }

    public static final void y(com.yunke.home.ui.newai.adapter.DatasetChooseAdapter p0, com.yunke.home.model.response.Dataset p1, int p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        p0.D(p1.getId());
        p0.notifyItemChanged(p2);
        return;
    }

    private final String z(String p4)
    {
        if ((p4 != null) && (!kotlin.text.StringsKt__StringsKt.W(p4))) {
            try {
                java.util.Date v0_0 = new java.text.SimpleDateFormat("yyyy-MM-dd\'T\'HH:mm:ss", java.util.Locale.getDefault()).parse(p4);
            } catch (Exception) {
                return p4;
            }
            if (v0_0 != null) {
                String v3_2 = this.c.format(v0_0);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_2);
                return v3_2;
            } else {
                return p4;
            }
        } else {
            return "";
        }
    }

    public final java.util.List A()
    {
        return kotlin.collections.CollectionsKt___CollectionsKt.F0(this.b);
    }

    public com.yunke.home.databinding.ItemNewAiEmployeeChooseBinding B(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemNewAiEmployeeChooseBinding v0_3 = com.yunke.home.databinding.ItemNewAiEmployeeChooseBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }

    public final void C(java.util.Set p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "ids");
        this.b.clear();
        this.b.addAll(p2);
        this.notifyDataSetChanged();
        return;
    }

    public final void D(String p2)
    {
        java.util.Set v1_1 = this.b;
        if (!this.b.contains(p2)) {
            v1_1.add(p2);
            return;
        } else {
            v1_1.remove(p2);
            return;
        }
    }

    public bridge synthetic void o(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2, int p3)
    {
        this.w(p1, ((com.yunke.home.model.response.Dataset) p2), p3);
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.B(p1, p2);
    }

    public void w(com.android.lib.base.adapter.recycler.BindingViewHolder p4, com.yunke.home.model.response.Dataset p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        android.widget.CheckBox v4_3 = ((com.yunke.home.databinding.ItemNewAiEmployeeChooseBinding) p4.a());
        v4_3.tvName.setText(p5.getName());
        v4_3.tvContent.setText(p5.getDescription());
        v4_3.tvDate.setText(this.z(p5.getUpdated_at()));
        v4_3.checkbox.setChecked(this.b.contains(p5.getId()));
        v4_3.item.setOnClickListener(new t2.c(this, p5, p6));
        v4_3.checkbox.setOnClickListener(new t2.d(this, p5, p6));
        return;
    }
}
