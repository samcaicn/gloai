package com.yunke.home.ui.liveStream.audio.studio;
public final class ChooseAudioForStudioActivity extends com.android.lib.base.activity.BaseActivity {
    public static final com.yunke.home.ui.liveStream.audio.studio.ChooseAudioForStudioActivity$Companion Companion;

    static ChooseAudioForStudioActivity()
    {
        com.yunke.home.ui.liveStream.audio.studio.ChooseAudioForStudioActivity.Companion = new com.yunke.home.ui.liveStream.audio.studio.ChooseAudioForStudioActivity$Companion(0);
        return;
    }

    public ChooseAudioForStudioActivity()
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
        com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment v0_3;
        androidx.fragment.app.FragmentTransaction v8_1 = this.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "beginTransaction(...)");
        com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment v0_7 = this.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v1_0 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v0_7, v8_1);
        com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment v0_1 = this.getIntent().getIntExtra("type", 0);
        if (v0_1 == null) {
            v0_3 = new com.yunke.home.ui.liveStream.audio.studio.ChooseLocalAudioTabForStudioFragment();
        } else {
            if (v0_1 == 1) {
                v0_3 = new com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment();
            } else {
                v0_3 = new com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment();
            }
        }
        com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment v2_2 = v0_3;
        v2_2.setArguments(this.getIntent().getExtras());
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(v1_0, v2_2, 0, 0, 6, 0);
        v8_1.commit();
        return;
    }
}
