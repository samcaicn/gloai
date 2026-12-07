package com.yunke.home.ui.liveStream.quicklive.studio;
public final class StudioLiveFragment$onViewCreated$1 extends androidx.activity.OnBackPressedCallback {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment a;

    public StudioLiveFragment$onViewCreated$1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public void handleOnBackPressed()
    {
        if (!this.a.isResumed()) {
            this.setEnabled(0);
            this.a.requireActivity().getOnBackPressedDispatcher().onBackPressed();
            return;
        } else {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.T(this.a);
            return;
        }
    }
}
