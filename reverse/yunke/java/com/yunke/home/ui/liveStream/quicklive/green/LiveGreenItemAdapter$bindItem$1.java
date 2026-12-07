package com.yunke.home.ui.liveStream.quicklive.green;
final class LiveGreenItemAdapter$bindItem$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder $viewHolder;
    final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenItemAdapter this$0;

    public LiveGreenItemAdapter$bindItem$1(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenItemAdapter p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2)
    {
        this.this$0 = p1;
        this.$viewHolder = p2;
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
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenItemAdapter.u(this.this$0).invoke(Integer.valueOf(this.$viewHolder.getBindingAdapterPosition()));
        return;
    }
}
