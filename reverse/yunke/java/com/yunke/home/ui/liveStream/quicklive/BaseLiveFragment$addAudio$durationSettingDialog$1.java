package com.yunke.home.ui.liveStream.quicklive;
final class BaseLiveFragment$addAudio$durationSettingDialog$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment this$0;

    public BaseLiveFragment$addAudio$durationSettingDialog$1(com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p10)
    {
        if (p10 == null) {
            androidx.fragment.app.FragmentManager v9_8 = this.this$0.requireActivity();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_8, "requireActivity(...)");
            androidx.fragment.app.FragmentTransaction v10_1 = v9_8.getSupportFragmentManager().beginTransaction();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_1, "beginTransaction(...)");
            androidx.fragment.app.FragmentManager v9_1 = v9_8.getSupportFragmentManager();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "getSupportFragmentManager(...)");
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v9_1, v10_1), 0, new com.yunke.home.ui.liveStream.audio.local.bygroup.ChooseLocalAudioTabFragment(), 0, 0, 13, 0);
            v10_1.commit();
            return;
        } else {
            if (p10 == 1) {
                androidx.fragment.app.FragmentManager v9_3 = this.this$0.requireActivity();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "requireActivity(...)");
                androidx.fragment.app.FragmentTransaction v10_3 = v9_3.getSupportFragmentManager().beginTransaction();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_3, "beginTransaction(...)");
                androidx.fragment.app.FragmentManager v9_5 = v9_3.getSupportFragmentManager();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_5, "getSupportFragmentManager(...)");
                com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v9_5, v10_3), 0, new com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseFragment(), 0, 0, 13, 0);
                v10_3.commit();
                return;
            } else {
                if (p10 == 2) {
                    androidx.fragment.app.FragmentManager v9_7 = this.this$0.requireActivity();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_7, "requireActivity(...)");
                    androidx.fragment.app.FragmentTransaction v10_5 = v9_7.getSupportFragmentManager().beginTransaction();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_5, "beginTransaction(...)");
                    androidx.fragment.app.FragmentManager v9_9 = v9_7.getSupportFragmentManager();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_9, "getSupportFragmentManager(...)");
                    com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v9_9, v10_5), 0, new com.yunke.home.ui.ttsbank.choose.TTSChooseFragment(), 0, 0, 13, 0);
                    v10_5.commit();
                    return;
                } else {
                    return;
                }
            }
        }
    }
}
