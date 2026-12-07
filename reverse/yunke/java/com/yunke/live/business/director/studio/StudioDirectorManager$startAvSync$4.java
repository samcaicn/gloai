package com.yunke.live.business.director.studio;
final class StudioDirectorManager$startAvSync$4 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.live.business.director.studio.StudioDirectorManager$startAvSync$4 INSTANCE;

    static StudioDirectorManager$startAvSync$4()
    {
        com.yunke.live.business.director.studio.StudioDirectorManager$startAvSync$4.INSTANCE = new com.yunke.live.business.director.studio.StudioDirectorManager$startAvSync$4();
        return;
    }

    public StudioDirectorManager$startAvSync$4()
    {
        super(0);
        return;
    }

    public final Integer invoke()
    {
        try {
            Integer v3_3 = com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager();
            java.util.Iterator v0_1 = com.yunke.live.business.director.studio.StudioDirectorManager.o().iterator();
            int v1 = 0;
        } catch (Exception) {
            v1 = -1;
            return Integer.valueOf(v1);
        }
        while (v0_1.hasNext()) {
            v1 += v3_3.getVideoChannelPcmQueueSize(((Number) v0_1.next()).intValue());
        }
        return Integer.valueOf(v1);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
