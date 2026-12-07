package com.yunke.home.ui.liveStream.quicklive.studio;
public final class StudioLiveFragment$b implements com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog$a {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment a;

    public StudioLiveFragment$b(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(int p3)
    {
        if (p3 != null) {
            androidx.activity.result.ActivityResultLauncher v3_4 = this.a.K1();
            android.content.Intent v2_6 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "requireContext(...)");
            v3_4.launch(com.yunke.home.ui.liveStream.audio.studio.ChooseAudioForStudioActivity.Companion.chooseRemote(v2_6));
            return;
        } else {
            androidx.activity.result.ActivityResultLauncher v3_2 = this.a.K1();
            android.content.Intent v2_3 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "requireContext(...)");
            v3_2.launch(com.yunke.home.ui.liveStream.audio.studio.ChooseAudioForStudioActivity.Companion.chooseLocal(v2_3));
            return;
        }
    }
}
