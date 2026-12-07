package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioLiveFragment$showVideoConfigDialog$durationSettingDialog$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic String $componentId;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment this$0;

    public StudioLiveFragment$showVideoConfigDialog$durationSettingDialog$1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1, String p2)
    {
        this.this$0 = p1;
        this.$componentId = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p4)
    {
        if (p4 == null) {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v4_5 = this.this$0.P1();
            android.content.Context v2_3 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "requireContext(...)");
            v4_5.launch(com.yunke.home.ui.liveStream.video.studio.ChooseVideoForStudioActivity.Companion.chooseLocalVideo(v2_3, this.$componentId));
            return;
        } else {
            if (p4 == 1) {
                com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment v4_2 = this.this$0.P1();
                android.content.Context v2_1 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "requireContext(...)");
                v4_2.launch(com.yunke.home.ui.liveStream.video.studio.ChooseVideoForStudioActivity.Companion.chooseRemoteVideo(v2_1, this.$componentId));
                return;
            } else {
                if (p4 == 2) {
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.k1(this.this$0, this.$componentId);
                    return;
                } else {
                    return;
                }
            }
        }
    }
}
