package com.yunke.home.ui.liveStream.quicklive.green;
public final class LiveGreenStep1$initViews$2$a implements p1.l {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1 a;

    public LiveGreenStep1$initViews$2$a(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1 p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.ArrayList p2)
    {
        if ((p2 != null) && (!p2.isEmpty())) {
            com.luck.picture.lib.entity.LocalMedia v2_2 = ((com.luck.picture.lib.entity.LocalMedia) p2.get(0));
            if (v2_2 != null) {
                com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.f(this.a, v2_2);
            }
        }
        return;
    }

    public void onCancel()
    {
        return;
    }
}
