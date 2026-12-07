package com.yunke.home.ui.liveStream.video.sequence.local;
final class LocalVideoKeywordAdapter$bindItem$1$4$getView$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.home.model.vo.LocalVideoKeywordVO $item;
    final synthetic String $model;
    final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder $viewHolder;

    public LocalVideoKeywordAdapter$bindItem$1$4$getView$2(com.yunke.home.model.vo.LocalVideoKeywordVO p1, String p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3)
    {
        this.$item = p1;
        this.$model = p2;
        this.$viewHolder = p3;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        this.$item.getKeywords().remove(this.$model);
        ((com.yunke.home.databinding.ItemPipKeywordBinding) this.$viewHolder.a()).tvCommentWords.getAdapter().e();
        return;
    }
}
