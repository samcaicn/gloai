package com.yunke.home.ui.main.live;
public final class LiveAssistantEntryAdapter extends androidx.recyclerview.widget.RecyclerView$Adapter {
    public final j4.l a;
    public final java.util.List b;

    public LiveAssistantEntryAdapter(j4.l p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "onEntryClick");
        this.a = p2;
        this.b = new java.util.ArrayList();
        return;
    }

    public static final synthetic j4.l e(com.yunke.home.ui.main.live.LiveAssistantEntryAdapter p0)
    {
        return p0.a;
    }

    public void f(com.yunke.home.ui.main.live.LiveAssistantEntryAdapter$VH p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "holder");
        p2.b(((com.yunke.home.ui.main.live.LiveAssistantEntry) this.b.get(p3)));
        return;
    }

    public com.yunke.home.ui.main.live.LiveAssistantEntryAdapter$VH g(android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.home.databinding.ItemLiveAssistantEntryBinding v2_1 = com.yunke.home.databinding.ItemLiveAssistantEntryBinding.inflate(android.view.LayoutInflater.from(p2.getContext()), p2, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "inflate(...)");
        return new com.yunke.home.ui.main.live.LiveAssistantEntryAdapter$VH(this, v2_1);
    }

    public int getItemCount()
    {
        return this.b.size();
    }

    public final void h(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        this.b.clear();
        this.b.addAll(p2);
        this.notifyDataSetChanged();
        return;
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.f(((com.yunke.home.ui.main.live.LiveAssistantEntryAdapter$VH) p1), p2);
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p1, int p2)
    {
        return this.g(p1, p2);
    }
}
