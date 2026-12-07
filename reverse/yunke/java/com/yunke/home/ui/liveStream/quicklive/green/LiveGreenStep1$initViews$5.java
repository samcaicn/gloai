package com.yunke.home.ui.liveStream.quicklive.green;
final class LiveGreenStep1$initViews$5 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1 this$0;

    public LiveGreenStep1$initViews$5(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1 p1)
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

    public final void invoke(android.view.View p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "it");
        com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$Companion v8_5 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.e(this.this$0).requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_5, "requireActivity(...)");
        androidx.fragment.app.FragmentTransaction v9_2 = v8_5.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "beginTransaction(...)");
        com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$Companion v8_1 = v8_5.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v8_1, v9_2), 0, com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment.Companion.chooseBackgroundVideo(), 0, 0, 13, 0);
        v9_2.commit();
        return;
    }
}
