package com.yunke.home.ui.liveStream.quicklive.green;
final class LiveGreenStep2$initViews$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 this$0;

    public LiveGreenStep2$initViews$3(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2 p1)
    {
        this.this$0 = p1;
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
        if (com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(this.this$0).T().o0() != 0) {
            androidx.constraintlayout.widget.ConstraintLayout v2_3 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.d(this.this$0).getRoot();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "getRoot(...)");
            x.c.e(v2_3);
            androidx.constraintlayout.widget.ConstraintLayout v1_6 = ((com.yunke.home.databinding.FragmentLiveGreenBinding) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(this.this$0).getVb()).layoutStartLive.getRoot();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "getRoot(...)");
            x.c.r(v1_6);
            return;
        } else {
            androidx.constraintlayout.widget.ConstraintLayout v1_9 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep2.g(this.this$0).requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v1_9, "请选择绿幕视频");
            return;
        }
    }
}
