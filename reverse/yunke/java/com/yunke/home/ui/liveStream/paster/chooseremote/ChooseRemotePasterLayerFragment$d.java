package com.yunke.home.ui.liveStream.paster.chooseremote;
public final class ChooseRemotePasterLayerFragment$d implements com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment$a {
    public final synthetic com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment a;

    public ChooseRemotePasterLayerFragment$d(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.api.live.model.PasterPlayMode p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "pasterMode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "showList");
        com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment.P(this.a).f(p3, p2);
        return;
    }
}
