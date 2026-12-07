package com.yunke.live.business.director.liveplayer;
final class InteractionPlayer$startDecodeAudio$2 extends kotlin.jvm.internal.Lambda implements j4.p {
    public static final com.yunke.live.business.director.liveplayer.InteractionPlayer$startDecodeAudio$2 INSTANCE;

    static InteractionPlayer$startDecodeAudio$2()
    {
        com.yunke.live.business.director.liveplayer.InteractionPlayer$startDecodeAudio$2.INSTANCE = new com.yunke.live.business.director.liveplayer.InteractionPlayer$startDecodeAudio$2();
        return;
    }

    public InteractionPlayer$startDecodeAudio$2()
    {
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((Number) p1).intValue(), ((Number) p2).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p7, int p8)
    {
        com.yunke.live.business.hook.audio.AudioPCMHookManager v0_0;
        com.yunke.live.YKLiveService v6_0 = com.yunke.live.YKLiveService.Companion;
        com.yunke.live.business.hook.audio.AudioPCMHookManager v0_4 = v6_0.getInstance().getLivingInfo();
        if (v0_4 == null) {
            v0_0 = 0;
        } else {
            com.yunke.live.business.hook.audio.AudioPCMHookManager v0_5 = v0_4.getTaskInfo();
            if (v0_5 == null) {
            } else {
                v0_0 = v0_5.getLivePlatform();
            }
        }
        if (v0_0 != com.yunke.api.live.model.LivePlatform.WX_VIDEO) {
            com.yunke.live.business.hook.audio.AudioPCMHookManager.setSubChannelSampleRate$default(v6_0.getInstance().getAudioPCMHookManager(), p7, p8, 0, 4, 0);
            return;
        } else {
            v6_0.getInstance().getAudioPCMHookManager().setSubChannelSampleRate(p7, p8, 200);
            return;
        }
    }
}
