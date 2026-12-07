package com.yunke.home.ui.newai.document;
public final class ChunkAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {

    public ChunkAdapter()
    {
        super(0, 1, 0);
        return;
    }

    public bridge synthetic void o(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2, int p3)
    {
        this.u(p1, ((com.yunke.home.model.response.Chunk) p2), p3);
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.v(p1, p2);
    }

    public void u(com.android.lib.base.adapter.recycler.BindingViewHolder p1, com.yunke.home.model.response.Chunk p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "item");
        ((com.yunke.home.databinding.ItemChunkBinding) p1.a()).tvContent.setText(p2.getContent());
        return;
    }

    public com.yunke.home.databinding.ItemChunkBinding v(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemChunkBinding v0_3 = com.yunke.home.databinding.ItemChunkBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }
}
