package com.yunke.home.ui.liveStream.quicklive.studio;
public final class StudioLiveFragment$showChooseBackground$chooseLabelPopView$1$1$onSave$1 implements p1.l {
    public final synthetic com.yunke.home.ui.dialog.ChooseTwoItemDialog a;
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment b;

    public StudioLiveFragment$showChooseBackground$chooseLabelPopView$1$1$onSave$1(com.yunke.home.ui.dialog.ChooseTwoItemDialog p1, com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(java.util.ArrayList p8)
    {
        if ((p8 != null) && (!p8.isEmpty())) {
            com.luck.picture.lib.entity.LocalMedia v8_2 = ((com.luck.picture.lib.entity.LocalMedia) p8.get(0));
            if (v8_2 != null) {
                kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$showChooseBackground$chooseLabelPopView$1$1$onSave$1$onResult$1(this.b, v8_2, 0), 3, 0);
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
