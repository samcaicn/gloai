package com.yunke.home.ui.liveStream.video.cloud;
public final class CloudVideoChooseFragment$onViewCreated$1 extends androidx.activity.OnBackPressedCallback {
    public final synthetic com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment a;

    public CloudVideoChooseFragment$onViewCreated$1(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public void handleOnBackPressed()
    {
        if (!com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment.V(this.a)) {
            if (com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment.T(this.a).isEmpty()) {
                com.android.lib.base.fragment.tools.b.c(this.a, 0, 1, 0);
                return;
            } else {
                ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.a.getVb()).tvReturn.performClick();
                return;
            }
        } else {
            com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment.P(this.a);
            return;
        }
    }
}
