package com.yunke.home.ui.liveStream.video.cloud;
public final class CloudVideoChooseFragment$d implements com.yunke.home.ui.liveStream.video.sequence.remote.CloudVideoSettingDialog$a {
    public final synthetic com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment a;

    public CloudVideoChooseFragment$d(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "keyword");
        com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment.U(this.a).g(p2);
        return;
    }

    public void b(int p2, java.util.List p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "showList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "keywordVideoList");
        com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment.R(this.a).h(p2, p3, p4);
        com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment.a0(this.a);
        return;
    }

    public void c()
    {
        com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel.m(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment.U(this.a), 0, 1, 0);
        return;
    }
}
