package com.yunke.home.ui.liveStream.video.cloud;
public final class CloudVideoChooseFragment$b implements c1.b {
    public final synthetic com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment a;

    public CloudVideoChooseFragment$b(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p3)
    {
        com.android.lib.base.fragment.tools.b.c(this.a, 0, 1, 0);
        return;
    }

    public void onRightClick(com.hjq.bar.TitleBar p2)
    {
        if (!com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment.R(this.a).e().isEmpty()) {
            com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment.Y(this.a);
            return;
        } else {
            com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment v1_2 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v1_2, "请先选择视频");
            return;
        }
    }
}
