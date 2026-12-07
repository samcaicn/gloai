package com.yunke.home.ui.liveStream.quicklive.green;
final class LiveGreenStep1$initViews$6 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1 this$0;

    public LiveGreenStep1$initViews$6(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1 p1)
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
        if (com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.e(this.this$0).T().p0() == 0) {
            com.android.lib.base.utils.l v2_4 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.e(this.this$0).T().k0();
            if ((v2_4 == null) || (v2_4.length() == 0)) {
                android.content.Context v1_6 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.e(this.this$0).requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v1_6, "请选择背景素材");
                return;
            }
        }
        com.android.lib.base.utils.l v2_9 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.d(this.this$0).getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_9, "getRoot(...)");
        x.c.e(v2_9);
        com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.e(this.this$0).k0().J();
        return;
    }
}
