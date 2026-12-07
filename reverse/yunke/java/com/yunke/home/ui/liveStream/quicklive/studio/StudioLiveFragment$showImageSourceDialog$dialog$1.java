package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioLiveFragment$showImageSourceDialog$dialog$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic boolean $isBackgroundImage;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment this$0;

    public StudioLiveFragment$showImageSourceDialog$dialog$1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1, boolean p2)
    {
        this.this$0 = p1;
        this.$isBackgroundImage = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p3)
    {
        if (p3 != null) {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.M0(this.this$0, this.$isBackgroundImage);
            androidx.activity.result.ActivityResultLauncher v3_5 = this.this$0.Y1();
            android.content.Intent v2_1 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "requireContext(...)");
            v3_5.launch(com.yunke.home.ui.pasterbank.add.ShowPasterBankActivity.Companion.pickIntent(v2_1));
            return;
        } else {
            this.this$0.T1().j0(this.$isBackgroundImage);
            return;
        }
    }
}
