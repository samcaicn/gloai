package com.yunke.home.ui.remotescript.cloud;
public final class ScriptCategoryManageAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;

    public ScriptCategoryManageAdapter(j4.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onMenuClick");
        super(0, 1, 0);
        super.b = p3;
        return;
    }

    public static synthetic void u(com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageAdapter.w(p0, p1, p2);
        return;
    }

    public static final void w(com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        p0.b.invoke(Integer.valueOf(p1.getAbsoluteAdapterPosition()));
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.v(p1, ((com.yunke.home.model.response.ScriptCategory) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.x(p1, p2);
    }

    public void v(com.android.lib.base.adapter.recycler.BindingViewHolder p2, com.yunke.home.model.response.ScriptCategory p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        ((com.yunke.home.databinding.ItemScriptCategoryManageBinding) p2.a()).tvName.setText(p3.getName());
        ((com.yunke.home.databinding.ItemScriptCategoryManageBinding) p2.a()).ivShowChange.setOnClickListener(new com.yunke.home.ui.remotescript.cloud.h(this, p2));
        return;
    }

    public com.yunke.home.databinding.ItemScriptCategoryManageBinding x(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemScriptCategoryManageBinding v0_3 = com.yunke.home.databinding.ItemScriptCategoryManageBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }
}
