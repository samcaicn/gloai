package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioLayerUIHelper$restoreCameraComponent$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.api.studio.model.CameraComponent $component;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper this$0;

    public StudioLayerUIHelper$restoreCameraComponent$2(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p1, com.yunke.api.studio.model.CameraComponent p2)
    {
        this.this$0 = p1;
        this.$component = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.LanSongSDK.box.LSOCamLayer) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.LanSongSDK.box.LSOCamLayer p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "layer");
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.w(this.this$0, this.$component, p2);
        return;
    }
}
