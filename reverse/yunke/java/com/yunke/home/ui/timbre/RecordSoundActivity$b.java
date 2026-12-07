package com.yunke.home.ui.timbre;
public final class RecordSoundActivity$b implements p1.l {
    public final synthetic com.yunke.home.ui.timbre.RecordSoundActivity a;

    public RecordSoundActivity$b(com.yunke.home.ui.timbre.RecordSoundActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.ArrayList p2)
    {
        if ((p2 != null) && (!p2.isEmpty())) {
            com.luck.picture.lib.entity.LocalMedia v2_2 = ((com.luck.picture.lib.entity.LocalMedia) p2.get(0));
            if (v2_2 != null) {
                com.yunke.home.ui.timbre.RecordSoundActivity.A(this.a, v2_2);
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
