package com.yunke.live.business.director.studio;
public final class StudioDirectorManager$b implements com.LanSongSDK.box.OnAddLayerResultListener {
    public final synthetic com.yunke.live.business.director.studio.StudioDirectorManager a;

    public StudioDirectorManager$b(com.yunke.live.business.director.studio.StudioDirectorManager p1)
    {
        this.a = p1;
        return;
    }

    public void onError(String p3)
    {
        timber.log.Timber$b v2_1 = timber.log.Timber.a.v("StudioDirectorManager");
        Object[] v0_4 = new StringBuilder();
        v0_4.append("背景图片设置失败: ");
        v0_4.append(p3);
        Object[] v0_2 = new Object[0];
        v2_1.d(v0_4.toString(), v0_2);
        return;
    }

    public void onSuccess(com.LanSongSDK.box.LSOCamLayer p3)
    {
        Object[] v0_2 = new Object[0];
        timber.log.Timber.a.v("StudioDirectorManager").a("背景图片设置成功", v0_2);
        com.yunke.live.business.director.studio.StudioLayerRenderWrapper v2_1 = com.yunke.live.business.director.studio.StudioDirectorManager.m(this.a);
        if (v2_1 != null) {
            v2_1.g();
        }
        return;
    }
}
