package com.yunke.home.ui.videobank.add.remote;
final class RemoteVideoAdapter$bindItem$1$4 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder $viewHolder;
    final synthetic com.yunke.home.ui.videobank.add.remote.RemoteVideoAdapter this$0;

    public RemoteVideoAdapter$bindItem$1$4(com.yunke.home.ui.videobank.add.remote.RemoteVideoAdapter p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2)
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
        j4.l v2_2 = com.yunke.home.ui.videobank.add.remote.RemoteVideoAdapter.x(this.this$0);
        if (v2_2 != null) {
            v2_2.invoke(Integer.valueOf(this.$viewHolder.getBindingAdapterPosition()));
        }
        return;
    }
}
