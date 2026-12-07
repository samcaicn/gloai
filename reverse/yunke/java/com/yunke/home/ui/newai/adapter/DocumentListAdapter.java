package com.yunke.home.ui.newai.adapter;
public final class DocumentListAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public j4.p b;
    public j4.p c;
    public final java.text.SimpleDateFormat d;

    public DocumentListAdapter()
    {
        super(0, 1, 0);
        super.d = new java.text.SimpleDateFormat("yyyy/MM/dd", java.util.Locale.getDefault());
        return;
    }

    public static synthetic void u(com.yunke.home.ui.newai.adapter.DocumentListAdapter p0, com.yunke.home.model.response.Document p1, int p2, android.view.View p3)
    {
        com.yunke.home.ui.newai.adapter.DocumentListAdapter.y(p0, p1, p2, p3);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.newai.adapter.DocumentListAdapter p0, com.yunke.home.model.response.Document p1, int p2, android.view.View p3)
    {
        com.yunke.home.ui.newai.adapter.DocumentListAdapter.x(p0, p1, p2, p3);
        return;
    }

    public static final void x(com.yunke.home.ui.newai.adapter.DocumentListAdapter p0, com.yunke.home.model.response.Document p1, int p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        j4.p v0_1 = p0.b;
        if (v0_1 != null) {
            v0_1.invoke(p1, Integer.valueOf(p2));
        }
        return;
    }

    public static final void y(com.yunke.home.ui.newai.adapter.DocumentListAdapter p0, com.yunke.home.model.response.Document p1, int p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        j4.p v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.invoke(p1, Integer.valueOf(p2));
        }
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
                String v3_2 = this.d.format(v0_0);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_2);
                return v3_2;
            } else {
                return p4;
            }
        } else {
            return "";
        }
    }

    public com.yunke.home.databinding.ItemDocumentBinding A(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemDocumentBinding v0_3 = com.yunke.home.databinding.ItemDocumentBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }

    public final void B(j4.p p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.c = p2;
        return;
    }

    public final void C(j4.p p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.b = p2;
        return;
    }

    public bridge synthetic void o(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2, int p3)
    {
        this.w(p1, ((com.yunke.home.model.response.Document) p2), p3);
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.A(p1, p2);
    }

    public void w(com.android.lib.base.adapter.recycler.BindingViewHolder p12, com.yunke.home.model.response.Document p13, int p14)
    {
        t2.e v1_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "item");
        android.widget.ImageView v12_3 = ((com.yunke.home.databinding.ItemDocumentBinding) p12.a());
        v12_3.tvTitle.setText(p13.getTitle());
        t2.f v0_1 = v12_3.tvTags;
        if (p13.getTags().isEmpty()) {
            v1_2 = "";
        } else {
            v1_2 = kotlin.collections.CollectionsKt___CollectionsKt.k0(p13.getTags(), "、", 0, 0, 0, 0, 0, 62, 0);
        }
        v0_1.setText(v1_2);
        v12_3.tvDate.setText(this.z(p13.getUpdated_at()));
        v12_3.item.setOnClickListener(new t2.e(this, p13, p14));
        v12_3.ivMore.setOnClickListener(new t2.f(this, p13, p14));
        return;
    }
}
