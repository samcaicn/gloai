package com.yunke.live.business.director.studio;
public final synthetic class c implements com.LanSongSDK.box.OnPlayerDataOutListener {
    public final synthetic com.yunke.live.business.director.studio.StudioLayerRenderWrapper a;
    public final synthetic com.yunke.api.live.model.RenderFormat b;

    public synthetic c(com.yunke.live.business.director.studio.StudioLayerRenderWrapper p1, com.yunke.api.live.model.RenderFormat p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void onFrameOut(com.LanSongSDK.box.LSODataFormatType p9, byte[] p10, int p11, int p12, long p13)
    {
        com.yunke.live.business.director.studio.StudioLayerRenderWrapper.b(this.a, this.b, p9, p10, p11, p12, p13);
        return;
    }
}
