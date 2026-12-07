package com.yunke.live.business.director.studio;
final class StudioDirectorManager$startAvSync$3 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.live.business.director.studio.StudioDirectorManager this$0;

    public StudioDirectorManager$startAvSync$3(com.yunke.live.business.director.studio.StudioDirectorManager p1)
    {
        this.this$0 = p1;
        super(0);
        return;
    }

    public final Integer invoke()
    {
        int v1_3;
        if (!com.yunke.live.business.HeadsetDetectionManager.a.e()) {
            if (!j3.b.a.d(this.this$0.e().getTaskInfo().getLivePlatform())) {
                v1_3 = 0;
            } else {
                v1_3 = 1;
            }
        } else {
            v1_3 = 2;
        }
        return Integer.valueOf(v1_3);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
