package com.yunke.home.ui.liveStream.paster.choose;
public final class ChooseLocalPasterLayerFragment$d implements com.yunke.home.ui.liveStream.paster.choose.sequence.ChoosePasterLayerSequenceSettingDialogFragment$a {
    public final synthetic com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterLayerFragment a;

    public ChooseLocalPasterLayerFragment$d(com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterLayerFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.api.live.model.PasterPlayMode p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "pasterMode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "showList");
        com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterLayerFragment.P(this.a).e(p3, p2);
        return;
    }
}
