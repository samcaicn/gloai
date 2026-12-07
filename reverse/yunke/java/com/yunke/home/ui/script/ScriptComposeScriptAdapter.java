package com.yunke.home.ui.script;
public final class ScriptComposeScriptAdapter extends androidx.recyclerview.widget.ListAdapter {
    public final j4.l a;
    public final j4.l b;

    public ScriptComposeScriptAdapter(j4.l p2, j4.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "onItemClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onMoreClick");
        super(com.yunke.home.ui.script.ScriptComposeScriptAdapter$a.a);
        super.a = p2;
        super.b = p3;
        return;
    }

    public static final synthetic com.yunke.home.model.ScriptItem e(com.yunke.home.ui.script.ScriptComposeScriptAdapter p0, int p1)
    {
        return ((com.yunke.home.model.ScriptItem) p0.getItem(p1));
    }

    public static final synthetic j4.l f(com.yunke.home.ui.script.ScriptComposeScriptAdapter p0)
    {
        return p0.a;
    }

    public static final synthetic j4.l g(com.yunke.home.ui.script.ScriptComposeScriptAdapter p0)
    {
        return p0.b;
    }

    public void h(com.yunke.home.ui.script.ScriptComposeScriptAdapter$VH p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "holder");
        com.yunke.home.model.ScriptItem v1_1 = this.getItem(p3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getItem(...)");
        p2.e(((com.yunke.home.model.ScriptItem) v1_1));
        return;
    }

    public com.yunke.home.ui.script.ScriptComposeScriptAdapter$VH i(android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.home.databinding.ItemScriptComposeScriptBinding v2_1 = com.yunke.home.databinding.ItemScriptComposeScriptBinding.inflate(android.view.LayoutInflater.from(p2.getContext()), p2, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "inflate(...)");
        return new com.yunke.home.ui.script.ScriptComposeScriptAdapter$VH(this, v2_1);
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.h(((com.yunke.home.ui.script.ScriptComposeScriptAdapter$VH) p1), p2);
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p1, int p2)
    {
        return this.i(p1, p2);
    }
}
