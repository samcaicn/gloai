package com.yunke.home.ui.pasterbank.add.local.layer;
public final class PasterLayerHelper$e implements com.LanSongSDK.box.OnAddLayerResultListener {
    public final synthetic com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper a;
    public final synthetic com.yunke.api.live.model.LayerConfigInfo b;

    public PasterLayerHelper$e(com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper p1, com.yunke.api.live.model.LayerConfigInfo p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onError(String p3)
    {
        timber.log.Timber$b v2_1 = timber.log.Timber.a.v("PasterLayerHelper");
        Object[] v0_4 = new StringBuilder();
        v0_4.append("addBitmapLayer error: ");
        v0_4.append(p3);
        Object[] v0_2 = new Object[0];
        v2_1.r(v0_4.toString(), v0_2);
        return;
    }

    public void onSuccess(com.LanSongSDK.box.LSOCamLayer p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "layer");
        com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.b(this.a, p2, this.b);
        return;
    }
}
