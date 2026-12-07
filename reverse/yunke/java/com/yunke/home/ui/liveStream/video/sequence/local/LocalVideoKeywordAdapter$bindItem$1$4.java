package com.yunke.home.ui.liveStream.video.sequence.local;
public final class LocalVideoKeywordAdapter$bindItem$1$4 extends com.yunke.home.view.flow.a {
    public final synthetic com.yunke.home.databinding.ItemPipKeywordBinding d;
    public final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder e;
    public final synthetic com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordAdapter f;
    public final synthetic com.yunke.home.model.vo.LocalVideoKeywordVO g;

    public LocalVideoKeywordAdapter$bindItem$1$4(com.yunke.home.databinding.ItemPipKeywordBinding p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2, com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordAdapter p3, com.yunke.home.model.vo.LocalVideoKeywordVO p4, java.util.List p5)
    {
        this.d = p1;
        this.e = p2;
        this.f = p3;
        this.g = p4;
        super(p5);
        return;
    }

    public int a()
    {
        return (super.a() + 1);
    }

    public bridge synthetic Object b(int p1)
    {
        return this.i(p1);
    }

    public bridge synthetic android.view.View d(com.yunke.home.view.flow.FlowLayout p1, int p2, Object p3)
    {
        return this.j(p1, p2, ((String) p3));
    }

    public String i(int p1)
    {
        if (p1 != 0) {
            return ((String) super.b((p1 - 1)));
        } else {
            return "";
        }
    }

    public android.view.View j(com.yunke.home.view.flow.FlowLayout p3, int p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "model");
        if (p4 != null) {
            android.content.Context v0_0 = ((com.yunke.home.databinding.ItemPipKeywordBinding) this.e.a()).tvCommentWords.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "getContext(...)");
            return new com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordItemView(v0_0, p5, new com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordAdapter$bindItem$1$4$getView$2(this.g, p5, this.e));
        } else {
            android.content.Context v5_3 = this.d.tvCommentWords.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "getContext(...)");
            return new com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordAddItemView(v5_3, new com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordAdapter$bindItem$1$4$getView$1(this.f, this.e));
        }
    }
}
