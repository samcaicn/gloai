package com.yunke.home.ui.liveStream.paster.chooseremote;
public final class ChooseRemotePasterLayerFragment$onViewCreated$1 extends androidx.activity.OnBackPressedCallback {
    public final synthetic com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment a;

    public ChooseRemotePasterLayerFragment$onViewCreated$1(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public void handleOnBackPressed()
    {
        if (!com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment.R(this.a)) {
            if (com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment.Q(this.a).isEmpty()) {
                com.android.lib.base.fragment.tools.b.c(this.a, 0, 1, 0);
                return;
            } else {
                ((com.yunke.home.databinding.FragmentChoosePasterLayerBinding) this.a.getVb()).tvReturn.performClick();
                return;
            }
        } else {
            com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment.N(this.a);
            return;
        }
    }
}
