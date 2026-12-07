package com.yunke.home.ui.liveStream;
public final class QuickLiveActivity extends com.android.lib.base.activity.BaseActivity {

    public QuickLiveActivity()
    {
        return;
    }

    public Integer layout()
    {
        return Integer.valueOf(com.yunke.base.R$layout.app_base_activity);
    }

    public bridge synthetic Object layout()
    {
        return this.layout();
    }

    public void onDestroy()
    {
        com.bumptech.glide.Glide.get(this).clearMemory();
        super.onDestroy();
        return;
    }

    public void onStop()
    {
        com.yunke.home.YKHomeUIService.Companion.getInstance().h(0);
        super.onStop();
        return;
    }

    public void setupViews(android.os.Bundle p9)
    {
        com.gyf.immersionbar.i.m0(this).f0(1, 1045220557).E();
        androidx.fragment.app.FragmentTransaction v9_1 = this.getIntent().getSerializableExtra("live_type");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v9_1, "null cannot be cast to non-null type com.yunke.api.live.model.LiveType");
        switch (com.yunke.home.ui.liveStream.QuickLiveActivity$a.a[((com.yunke.api.live.model.LiveType) v9_1).ordinal()]) {
            case 1:
                androidx.fragment.app.FragmentTransaction v9_6 = this.getSupportFragmentManager().beginTransaction();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_6, "beginTransaction(...)");
                androidx.fragment.app.FragmentManager v1_2 = this.getSupportFragmentManager();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getSupportFragmentManager(...)");
                com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v2_4 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v1_2, v9_6);
                com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v3_5 = new com.yunke.home.ui.liveStream.quicklive.video.LiveVideoFragment();
                v3_5.setArguments(this.getIntent().getExtras());
                com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(v2_4, v3_5, 0, 0, 6, 0);
                v9_6.commit();
                return;
            case 2:
                androidx.fragment.app.FragmentTransaction v9_3 = this.getSupportFragmentManager().beginTransaction();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "beginTransaction(...)");
                androidx.fragment.app.FragmentManager v1_1 = this.getSupportFragmentManager();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getSupportFragmentManager(...)");
                com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v2_2 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v1_1, v9_3);
                com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v3_3 = new com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment();
                v3_3.setArguments(this.getIntent().getExtras());
                com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(v2_2, v3_3, 0, 0, 6, 0);
                v9_3.commit();
                return;
            case 3:
                androidx.fragment.app.FragmentTransaction v9_18 = this.getSupportFragmentManager().beginTransaction();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_18, "beginTransaction(...)");
                androidx.fragment.app.FragmentManager v1_0 = this.getSupportFragmentManager();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "getSupportFragmentManager(...)");
                com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v2_0 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v1_0, v9_18);
                com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v3_1 = new com.yunke.home.ui.liveStream.quicklive.mix.LiveMixFragment();
                v3_1.setArguments(this.getIntent().getExtras());
                com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(v2_0, v3_1, 0, 0, 6, 0);
                v9_18.commit();
                return;
            case 4:
                androidx.fragment.app.FragmentTransaction v9_15 = this.getSupportFragmentManager().beginTransaction();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_15, "beginTransaction(...)");
                androidx.fragment.app.FragmentManager v1_7 = this.getSupportFragmentManager();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_7, "getSupportFragmentManager(...)");
                com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v2_10 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v1_7, v9_15);
                com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v3_11 = new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment();
                v3_11.setArguments(this.getIntent().getExtras());
                com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(v2_10, v3_11, 0, 0, 6, 0);
                v9_15.commit();
                return;
            case 5:
                androidx.fragment.app.FragmentTransaction v9_12 = this.getSupportFragmentManager().beginTransaction();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_12, "beginTransaction(...)");
                androidx.fragment.app.FragmentManager v1_6 = this.getSupportFragmentManager();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "getSupportFragmentManager(...)");
                com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v2_8 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v1_6, v9_12);
                com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v3_9 = new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenFragment();
                v3_9.setArguments(this.getIntent().getExtras());
                com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(v2_8, v3_9, 0, 0, 6, 0);
                v9_12.commit();
                return;
            case 6:
                androidx.fragment.app.FragmentTransaction v9_10 = this.getSupportFragmentManager().beginTransaction();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_10, "beginTransaction(...)");
                androidx.fragment.app.FragmentManager v1_4 = this.getSupportFragmentManager();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "getSupportFragmentManager(...)");
                com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v2_6 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v1_4, v9_10);
                com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v3_7 = new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment();
                v3_7.setArguments(this.getIntent().getExtras());
                com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(v2_6, v3_7, 0, 0, 6, 0);
                v9_10.commit();
                return;
            default:
                return;
        }
    }
}
