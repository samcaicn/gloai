package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioLiveFragment$startVideoConfigScan$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic String $componentId;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment this$0;

    public StudioLiveFragment$startVideoConfigScan$1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1, String p2)
    {
        this.this$0 = p1;
        this.$componentId = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.l.a;
    }

    public final void invoke(String p3)
    {
        com.android.lib.base.utils.l v3_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "scanResult");
        com.android.lib.base.utils.l v3_4 = com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.y0(this.this$0, p3);
        if (v3_4 == null) {
            v3_2 = 0;
        } else {
            this.this$0.T1().I(kotlin.collections.n.e(v3_4), this.$componentId);
            v3_2 = kotlin.l.a;
        }
        if (v3_2 == null) {
            android.content.Context v2_2 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v2_2, "二维码内容格式错误");
        }
        return;
    }
}
