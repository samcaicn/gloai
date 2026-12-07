package com.yunke.home.ui.liveStream.video.studio;
public final class ChooseVideoForStudioActivity extends com.android.lib.base.activity.BaseActivity {
    public static final com.yunke.home.ui.liveStream.video.studio.ChooseVideoForStudioActivity$Companion Companion;

    static ChooseVideoForStudioActivity()
    {
        com.yunke.home.ui.liveStream.video.studio.ChooseVideoForStudioActivity.Companion = new com.yunke.home.ui.liveStream.video.studio.ChooseVideoForStudioActivity$Companion(0);
        return;
    }

    public ChooseVideoForStudioActivity()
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

    public void setupViews(android.os.Bundle p8)
    {
        com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment v0_3;
        androidx.fragment.app.FragmentTransaction v8_1 = this.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "beginTransaction(...)");
        com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment v0_6 = this.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v1_0 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v0_6, v8_1);
        if (!this.getIntent().getBooleanExtra("is_local", 1)) {
            v0_3 = new com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment();
        } else {
            v0_3 = new com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment();
        }
        com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment v2_1 = v0_3;
        v2_1.setArguments(this.getIntent().getExtras());
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(v1_0, v2_1, 0, 0, 6, 0);
        v8_1.commit();
        return;
    }
}
