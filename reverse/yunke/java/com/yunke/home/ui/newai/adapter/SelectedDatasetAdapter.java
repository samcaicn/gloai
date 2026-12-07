package com.yunke.home.ui.newai.adapter;
public final class SelectedDatasetAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public j4.a b;

    public SelectedDatasetAdapter()
    {
        super(0, 1, 0);
        return;
    }

    public static synthetic void u(com.yunke.home.ui.newai.adapter.SelectedDatasetAdapter p0, int p1, android.view.View p2)
    {
        com.yunke.home.ui.newai.adapter.SelectedDatasetAdapter.w(p0, p1, p2);
        return;
    }

    public static final void w(com.yunke.home.ui.newai.adapter.SelectedDatasetAdapter p0, int p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (p0.f() > p1) {
            p0.removeAt(p1);
            j4.a v0_1 = p0.b;
            if (v0_1 != null) {
                v0_1.invoke();
            }
        }
        return;
    }

    public bridge synthetic void o(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2, int p3)
    {
        this.v(p1, ((com.yunke.home.model.response.Dataset) p2), p3);
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.x(p1, p2);
    }

    public void v(com.android.lib.base.adapter.recycler.BindingViewHolder p2, com.yunke.home.model.response.Dataset p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        ((com.yunke.home.databinding.ItemSelectedDatasetBinding) p2.a()).tvName.setText(p3.getName());
        ((com.yunke.home.databinding.ItemSelectedDatasetBinding) p2.a()).ivDelete.setOnClickListener(new t2.g(this, p4));
        return;
    }

    public com.yunke.home.databinding.ItemSelectedDatasetBinding x(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemSelectedDatasetBinding v0_3 = com.yunke.home.databinding.ItemSelectedDatasetBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }

    public final void y(j4.a p1)
    {
        this.b = p1;
        return;
    }
}
