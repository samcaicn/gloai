package com.yunke.live.business.director.studio.engine.script;
public final class ScriptRenderEngine$a implements com.yunke.tts.ITTSAudioPlayer$a {
    public final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine a;

    public ScriptRenderEngine$a(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine p1)
    {
        this.a = p1;
        return;
    }

    public void a(byte[] p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        if (!com.yunke.live.business.HeadsetDetectionManager.a.e()) {
            com.yunke.live.business.hook.audio.AudioPCMHookManager v1_5 = com.yunke.live.YKLiveService.Companion;
            if (v1_5.getInstance().getAudioPCMHookManager().isAudioHookStart()) {
                v1_5.getInstance().getAudioPCMHookManager().putPlayerAudioChannelPcm(p2);
            }
        }
        return;
    }

    public void b(int p7, int p8)
    {
        int v0_3 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.D(this.a);
        if ((v0_3 != 0) && (v0_3.intValue() == p7)) {
            int v0_8 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.C(this.a);
            if ((v0_8 != 0) && (v0_8.intValue() == p8)) {
                return;
            }
        }
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.h0(this.a, Integer.valueOf(p7));
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine.g0(this.a, Integer.valueOf(p8));
        com.yunke.live.business.hook.audio.AudioPCMHookManager.setPlayerAudioChannelSampleRate$default(com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager(), p7, p8, 0, 4, 0);
        return;
    }
}
