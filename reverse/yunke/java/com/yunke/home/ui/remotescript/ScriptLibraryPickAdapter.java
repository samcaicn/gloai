package com.yunke.home.ui.remotescript;
public final class ScriptLibraryPickAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;
    public java.util.Set d;

    public ScriptLibraryPickAdapter(j4.l p3, j4.l p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onItemClick");
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        super.d = kotlin.collections.k0.e();
        return;
    }

    public synthetic ScriptLibraryPickAdapter(j4.l p1, j4.l p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void u(com.yunke.home.ui.remotescript.ScriptLibraryPickAdapter p0, com.yunke.home.model.response.ScriptLibrary p1, android.view.View p2)
    {
        com.yunke.home.ui.remotescript.ScriptLibraryPickAdapter.x(p0, p1, p2);
        return;
    }

    public static final synthetic j4.l v(com.yunke.home.ui.remotescript.ScriptLibraryPickAdapter p0)
    {
        return p0.b;
    }

    public static final void x(com.yunke.home.ui.remotescript.ScriptLibraryPickAdapter p0, com.yunke.home.model.response.ScriptLibrary p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        j4.l v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.invoke(p1);
        }
        return;
    }

    public final void A(java.util.Set p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "value");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.d, p2)) {
            this.d = p2;
            this.notifyDataSetChanged();
            return;
        } else {
            return;
        }
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.w(p1, ((com.yunke.home.model.response.ScriptLibrary) p2));
        return;
    }

    public void s(com.android.lib.base.adapter.recycler.BindingViewHolder p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "viewHolder");
        super.s(p8);
        android.view.View v1 = p8.itemView;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "itemView");
        x.c.n(v1, 0, new com.yunke.home.ui.remotescript.ScriptLibraryPickAdapter$onViewHolderCreated$1(p8, this), 1, 0);
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.z(p1, p2);
    }

    public void w(com.android.lib.base.adapter.recycler.BindingViewHolder p5, com.yunke.home.model.response.ScriptLibrary p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "item");
        super.n(p5, p6);
        android.widget.ImageView v5_3 = ((com.yunke.home.databinding.ItemScriptLibraryPickBinding) p5.a());
        com.yunke.home.ui.remotescript.b v0_8 = v5_3.tvTitle;
        int v1_0 = p6.getTitle();
        if (kotlin.text.StringsKt__StringsKt.W(v1_0)) {
            v1_0 = "未命名剧本";
        }
        v0_8.setText(v1_0);
        com.yunke.home.ui.remotescript.b v0_1 = v5_3.tvContent;
        int v1_1 = p6.getContentOmit();
        if (v1_1 == 0) {
            v1_1 = "";
        }
        int v1_9;
        v0_1.setText(v1_1);
        v5_3.tvUpdateTime.setText(this.y(p6.getUpdateTime()));
        com.yunke.home.ui.remotescript.b v0_4 = v5_3.cbSelected;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "cbSelected");
        x.c.t(v0_4, this.d.contains(Long.valueOf(p6.getId())));
        com.yunke.home.ui.remotescript.b v0_5 = v5_3.ivMore;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "ivMore");
        if (this.c == null) {
            v1_9 = 0;
        } else {
            v1_9 = 1;
        }
        x.c.s(v0_5, v1_9);
        v5_3.ivMore.setOnClickListener(new com.yunke.home.ui.remotescript.b(this, p6));
        return;
    }

    public final String y(String p2)
    {
        if ((p2 != null) && (!kotlin.text.StringsKt__StringsKt.W(p2))) {
            if (p2.length() > 16) {
                p2 = p2.substring(0, 16);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p2, "substring(...)");
            }
            String v1_1 = new StringBuilder;
            v1_1();
            v1_1.append("修改时间：");
            v1_1.append(p2);
            return v1_1.toString();
        } else {
            return "";
        }
    }

    public com.yunke.home.databinding.ItemScriptLibraryPickBinding z(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemScriptLibraryPickBinding v0_3 = com.yunke.home.databinding.ItemScriptLibraryPickBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }
}
