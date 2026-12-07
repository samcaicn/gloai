package com.yunke.home.ui.liveStream.audio.cloud;
public final class CloudAudioChooseFragment$onViewCreated$1 extends androidx.activity.OnBackPressedCallback {
    public final synthetic com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseFragment a;

    public CloudAudioChooseFragment$onViewCreated$1(com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public void handleOnBackPressed()
    {
        if (!com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseFragment.T(this.a)) {
            if (com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseFragment.S(this.a).isEmpty()) {
                com.android.lib.base.fragment.tools.b.c(this.a, 0, 1, 0);
                return;
            } else {
                ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.a.getVb()).tvReturn.performClick();
                return;
            }
        } else {
            com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseFragment.P(this.a);
            return;
        }
    }
}
