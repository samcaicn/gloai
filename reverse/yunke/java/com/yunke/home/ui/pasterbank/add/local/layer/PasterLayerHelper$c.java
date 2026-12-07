package com.yunke.home.ui.pasterbank.add.local.layer;
public final class PasterLayerHelper$c implements com.LanSongSDK.box.OnAddLayerResultListener {
    public final synthetic com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper a;
    public final synthetic String b;
    public final synthetic int c;
    public final synthetic int d;
    public final synthetic boolean e;
    public final synthetic boolean f;

    public PasterLayerHelper$c(com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper p1, String p2, int p3, int p4, boolean p5, boolean p6)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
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

    public void onSuccess(com.LanSongSDK.box.LSOCamLayer p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "layer");
        com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.c(this.a, p9, this.b, this.c, this.d, this.e, this.f);
        return;
    }
}
