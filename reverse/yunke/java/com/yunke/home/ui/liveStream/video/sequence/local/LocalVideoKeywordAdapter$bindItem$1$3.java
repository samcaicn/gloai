package com.yunke.home.ui.liveStream.video.sequence.local;
final class LocalVideoKeywordAdapter$bindItem$1$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder $viewHolder;
    final synthetic com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordAdapter this$0;

    public LocalVideoKeywordAdapter$bindItem$1$3(com.android.lib.base.adapter.recycler.BindingViewHolder p1, com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordAdapter p2)
    {
        this.$viewHolder = p1;
        this.this$0 = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((android.view.View) p1));
        return kotlin.l.a;
    }

    public final void invoke(android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        int v2_2 = this.$viewHolder.getBindingAdapterPosition();
        if ((v2_2 >= 0) && (v2_2 < this.this$0.getItemCount())) {
            this.this$0.removeAt(v2_2);
        }
        return;
    }
}
