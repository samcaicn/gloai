package com.yunke.home.ui.liveStream.quicklive;
final class BaseLiveFragment$addVideo$durationSettingDialog$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic boolean $isFront;
    final synthetic com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment this$0;

    public BaseLiveFragment$addVideo$durationSettingDialog$1(com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment p1, boolean p2)
    {
        this.this$0 = p1;
        this.$isFront = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p11)
    {
        if (p11 == null) {
            com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment v11_6 = this.this$0.requireActivity();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_6, "requireActivity(...)");
            com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$Companion v10_6 = this.$isFront;
            androidx.fragment.app.FragmentTransaction v2_1 = v11_6.getSupportFragmentManager().beginTransaction();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "beginTransaction(...)");
            com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment v11_1 = v11_6.getSupportFragmentManager();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_1, "getSupportFragmentManager(...)");
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v3_1 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v11_1, v2_1);
            if (v10_6 == null) {
                com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(v3_1, 0, com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment.Companion.chooseBackgroundVideo(), 0, 0, 13, 0);
            } else {
                com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(v3_1, 0, com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment.Companion.chooseFrontGroundVideo(), 0, 0, 13, 0);
            }
            v2_1.commit();
            return;
        } else {
            if (p11 == 1) {
                com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment v11_4 = this.this$0.requireActivity();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_4, "requireActivity(...)");
                com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$Companion v10_3 = this.$isFront;
                androidx.fragment.app.FragmentTransaction v2_4 = v11_4.getSupportFragmentManager().beginTransaction();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "beginTransaction(...)");
                com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment v11_5 = v11_4.getSupportFragmentManager();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_5, "getSupportFragmentManager(...)");
                com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v3_4 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v11_5, v2_4);
                if (v10_3 == null) {
                    com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(v3_4, 0, com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment.Companion.chooseBackgroundVideo(), 0, 0, 13, 0);
                } else {
                    com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(v3_4, 0, com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment.Companion.chooseFrontGroundVideo(), 0, 0, 13, 0);
                }
                v2_4.commit();
                return;
            } else {
                if (p11 == 2) {
                    this.this$0.E(this.$isFront);
                    return;
                } else {
                    return;
                }
            }
        }
    }
}
