package com.yunke.live.business.director.liveplayer;
final class InteractionPlayer$startDecodeAudio$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    public static final com.yunke.live.business.director.liveplayer.InteractionPlayer$startDecodeAudio$1 INSTANCE;

    static InteractionPlayer$startDecodeAudio$1()
    {
        com.yunke.live.business.director.liveplayer.InteractionPlayer$startDecodeAudio$1.INSTANCE = new com.yunke.live.business.director.liveplayer.InteractionPlayer$startDecodeAudio$1();
        return;
    }

    public InteractionPlayer$startDecodeAudio$1()
    {
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((byte[]) p1));
        return kotlin.l.a;
    }

    public final void invoke(byte[] p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "it");
        com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager().putSubChannelPcm(p1);
        return;
    }
}
