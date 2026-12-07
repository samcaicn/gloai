package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class AddComponentDialog$ComponentAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog b;

    public AddComponentDialog$ComponentAdapter(com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog p2)
    {
        this.b = p2;
        super(0, 1, 0);
        return;
    }

    public static synthetic void u(com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog p0, com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog$a p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog$ComponentAdapter.v(p0, p1, p2);
        return;
    }

    public static final void v(com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog p0, com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog$a p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog.O(p0).invoke(p1.c());
        p0.p();
        return;
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.q(((com.android.lib.base.adapter.recycler.BindingViewHolder) p1), p2);
        return;
    }

    public void q(com.android.lib.base.adapter.recycler.BindingViewHolder p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "viewHolder");
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog$a v4_2 = ((com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog$a) this.getItem(p4));
        if (v4_2 != null) {
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.AddComponentDialog v2_1 = this.b;
            androidx.appcompat.widget.LinearLayoutCompat v3_3 = ((com.yunke.home.databinding.ItemComponentTypeBinding) p3.a());
            v3_3.ivIcon.setImageResource(v4_2.a());
            v3_3.tvName.setText(v4_2.b());
            v3_3.getRoot().setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.b(v2_1, v4_2));
            return;
        } else {
            return;
        }
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.w(p1, p2);
    }

    public com.yunke.home.databinding.ItemComponentTypeBinding w(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemComponentTypeBinding v0_3 = com.yunke.home.databinding.ItemComponentTypeBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }
}
