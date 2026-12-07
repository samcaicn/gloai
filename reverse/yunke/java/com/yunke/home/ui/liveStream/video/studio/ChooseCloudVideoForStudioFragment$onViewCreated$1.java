package com.yunke.home.ui.liveStream.video.studio;
public final class ChooseCloudVideoForStudioFragment$onViewCreated$1 extends androidx.activity.OnBackPressedCallback {
    public final synthetic com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment a;

    public ChooseCloudVideoForStudioFragment$onViewCreated$1(com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public void handleOnBackPressed()
    {
        if (!com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment.U(this.a)) {
            if (com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment.T(this.a).isEmpty()) {
                com.android.lib.base.fragment.tools.b.c(this.a, 0, 1, 0);
                return;
            } else {
                ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.a.getVb()).tvReturn.performClick();
                return;
            }
        } else {
            com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment.P(this.a);
            return;
        }
    }
}
