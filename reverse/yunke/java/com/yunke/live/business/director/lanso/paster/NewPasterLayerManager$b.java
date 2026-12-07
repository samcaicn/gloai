package com.yunke.live.business.director.lanso.paster;
public final class NewPasterLayerManager$b implements com.LanSongSDK.box.OnAddLayerResultListener {
    public final synthetic com.yunke.live.business.director.lanso.paster.NewPasterLayerManager a;
    public final synthetic int b;
    public final synthetic com.yunke.api.live.model.LayerConfigInfo c;
    public final synthetic boolean d;

    public NewPasterLayerManager$b(com.yunke.live.business.director.lanso.paster.NewPasterLayerManager p1, int p2, com.yunke.api.live.model.LayerConfigInfo p3, boolean p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public void onError(String p3)
    {
        timber.log.Timber$b v2_1 = timber.log.Timber.a.v("NewPasterLayerManager");
        Object[] v0_4 = new StringBuilder();
        v0_4.append("addBitmapLayer error: ");
        v0_4.append(p3);
        Object[] v0_2 = new Object[0];
        v2_1.r(v0_4.toString(), v0_2);
        return;
    }

    public void onSuccess(com.LanSongSDK.box.LSOCamLayer p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "layer");
        com.yunke.live.business.director.lanso.paster.NewPasterLayerManager v0_3 = timber.log.Timber.a.v("NewPasterLayerManager");
        int v1_4 = new StringBuilder();
        v1_4.append("addBitmapLayer onSuccess: ");
        v1_4.append(p4);
        com.yunke.api.live.model.LayerConfigInfo v2_1 = new Object[0];
        v0_3.a(v1_4.toString(), v2_1);
        com.yunke.live.business.director.lanso.paster.NewPasterLayerManager.e(this.a, this.b, p4, this.c, this.d);
        return;
    }
}
