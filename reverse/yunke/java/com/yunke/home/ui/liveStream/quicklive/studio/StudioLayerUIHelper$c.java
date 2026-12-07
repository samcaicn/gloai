package com.yunke.home.ui.liveStream.quicklive.studio;
public final class StudioLayerUIHelper$c implements p1.l {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper a;
    public final synthetic boolean b;

    public StudioLayerUIHelper$c(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p1, boolean p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(java.util.ArrayList p2)
    {
        if ((p2 != null) && (!p2.isEmpty())) {
            com.luck.picture.lib.entity.LocalMedia v2_2 = ((com.luck.picture.lib.entity.LocalMedia) p2.get(0));
            if (v2_2 != null) {
                com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.s(this.a).o(v2_2, this.b);
            } else {
                return;
            }
        }
        return;
    }

    public void onCancel()
    {
        return;
    }
}
