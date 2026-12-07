package com.yunke.home.ui.liveStream.quicklive.studio;
public final class StudioLayerUIHelper$g implements com.LanSongSDK.box.OnAddLayerResultListener {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper a;

    public StudioLayerUIHelper$g(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p1)
    {
        this.a = p1;
        return;
    }

    public void onError(String p3)
    {
        Object[] v0_1 = new StringBuilder();
        v0_1.append("setBackGroundBitmap onError:");
        v0_1.append(p3);
        Object[] v0_3 = new Object[0];
        timber.log.Timber.a.a(v0_1.toString(), v0_3);
        return;
    }

    public void onSuccess(com.LanSongSDK.box.LSOCamLayer p3)
    {
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.a("setBackGroundBitmap onCreate", v0_1);
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.E(this.a);
        return;
    }
}
