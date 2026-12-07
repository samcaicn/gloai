package com.yunke.home.ui.liveStream.video.local;
public final class ChooseLocalVideoTabFragment$c implements com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog$a {
    public final synthetic com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment a;

    public ChooseLocalVideoTabFragment$c(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "keyword");
        com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment.F(this.a).h(p2);
        return;
    }

    public void b(int p2, java.util.List p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "showList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "keywordVideoList");
        com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment.z(this.a).i(p2, p3, p4);
        return;
    }

    public void c()
    {
        com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel.m(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment.F(this.a), 0, 1, 0);
        return;
    }
}
