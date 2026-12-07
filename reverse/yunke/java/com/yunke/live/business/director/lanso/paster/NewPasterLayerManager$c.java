package com.yunke.live.business.director.lanso.paster;
public final class NewPasterLayerManager$c implements com.LanSongSDK.box.OnReleaseCompletedListener {

    public NewPasterLayerManager$c()
    {
        return;
    }

    public void onError(String p3)
    {
        timber.log.Timber$b v2_1 = timber.log.Timber.a.v("NewPasterLayerManager");
        Object[] v0_4 = new StringBuilder();
        v0_4.append("releaseLayer onError: ");
        v0_4.append(p3);
        Object[] v0_2 = new Object[0];
        v2_1.r(v0_4.toString(), v0_2);
        return;
    }

    public void onSuccess()
    {
        Object[] v0_2 = new Object[0];
        timber.log.Timber.a.v("NewPasterLayerManager").a("releaseLayer success", v0_2);
        return;
    }
}
