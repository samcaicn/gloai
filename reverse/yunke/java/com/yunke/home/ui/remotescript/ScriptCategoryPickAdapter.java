package com.yunke.home.ui.remotescript;
public final class ScriptCategoryPickAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public Integer c;

    public ScriptCategoryPickAdapter(j4.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onCategoryClick");
        super(0, 1, 0);
        super.b = p3;
        return;
    }

    public static final synthetic j4.l u(com.yunke.home.ui.remotescript.ScriptCategoryPickAdapter p0)
    {
        return p0.b;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.v(p1, ((com.yunke.home.model.response.ScriptCategory) p2));
        return;
    }

    public void s(com.android.lib.base.adapter.recycler.BindingViewHolder p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "viewHolder");
        super.s(p8);
        android.view.View v1 = p8.itemView;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "itemView");
        x.c.n(v1, 0, new com.yunke.home.ui.remotescript.ScriptCategoryPickAdapter$onViewHolderCreated$1(p8, this), 1, 0);
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.w(p1, p2);
    }

    public void v(com.android.lib.base.adapter.recycler.BindingViewHolder p3, com.yunke.home.model.response.ScriptCategory p4)
    {
        android.graphics.Typeface v2_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        super.n(p3, p4);
        android.widget.TextView v3_3 = ((com.yunke.home.databinding.ItemScriptCategoryPickBinding) p3.a()).tvName;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "tvName");
        android.content.Context v0_1 = v3_3.getContext();
        boolean v1_0 = p4.getId();
        android.graphics.Typeface v2_1 = this.c;
        if ((v2_1 == null) || (v1_0 != v2_1.intValue())) {
            v2_3 = 0;
        } else {
            v2_3 = 1;
        }
        int v4_1 = p4.getName();
        if (kotlin.text.StringsKt__StringsKt.W(v4_1)) {
            v4_1 = "未命名";
        }
        int v4_2;
        v3_3.setText(v4_1);
        if (v2_3 == null) {
            v4_2 = com.yunke.home.R$color.color_f7faff;
        } else {
            v4_2 = 17170443;
        }
        int v4_4;
        v3_3.setBackgroundColor(androidx.core.content.ContextCompat.getColor(v0_1, v4_2));
        if (v2_3 == null) {
            v4_4 = com.yunke.home.R$color.color_33;
        } else {
            v4_4 = com.yunke.home.R$color.color_1677FF;
        }
        android.graphics.Typeface v2_4;
        v3_3.setTextColor(androidx.core.content.ContextCompat.getColor(v0_1, v4_4));
        if (v2_3 == null) {
            v2_4 = android.graphics.Typeface.DEFAULT;
        } else {
            v2_4 = android.graphics.Typeface.DEFAULT_BOLD;
        }
        v3_3.setTypeface(v2_4);
        return;
    }

    public com.yunke.home.databinding.ItemScriptCategoryPickBinding w(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemScriptCategoryPickBinding v0_3 = com.yunke.home.databinding.ItemScriptCategoryPickBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }

    public final void x(Integer p2)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.c, p2)) {
            this.c = p2;
            this.notifyDataSetChanged();
            return;
        } else {
            return;
        }
    }
}
