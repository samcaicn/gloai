package com.yunke.home.ui.liveStream.audio.studio;
public final class ChooseCloudAudioForStudioFragment$onViewCreated$1 extends androidx.activity.OnBackPressedCallback {
    public final synthetic com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment a;

    public ChooseCloudAudioForStudioFragment$onViewCreated$1(com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public void handleOnBackPressed()
    {
        if (!com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment.T(this.a)) {
            if (com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment.S(this.a).isEmpty()) {
                com.android.lib.base.fragment.tools.b.c(this.a, 0, 1, 0);
                return;
            } else {
                ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.a.getVb()).tvReturn.performClick();
                return;
            }
        } else {
            com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment.P(this.a);
            return;
        }
    }
}
