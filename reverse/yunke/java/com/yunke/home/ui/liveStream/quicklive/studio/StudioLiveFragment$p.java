package com.yunke.home.ui.liveStream.quicklive.studio;
public final class StudioLiveFragment$p implements com.yunke.home.ui.dialog.ChangeNameDialog$a {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment a;

    public StudioLiveFragment$p(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.I0(this.a, p2);
        ((com.yunke.home.databinding.FragmentStudioLiveBinding) this.a.getVb()).btnBack.setText(p2);
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.z0(this.a, p2);
        return;
    }
}
