package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$observeVolumeChange$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic boolean $isAllowHookAudio;
    final synthetic com.yunke.tts.LiveBroadcastTTSManager $manager;
    synthetic Object L$0;
    int label;

    public ScriptRenderEngine$observeVolumeChange$1$1(boolean p1, com.yunke.tts.LiveBroadcastTTSManager p2, kotlin.coroutines.c p3)
    {
        this.$isAllowHookAudio = p1;
        this.$manager = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$observeVolumeChange$1$1 v0_1 = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$observeVolumeChange$1$1(this.$isAllowHookAudio, this.$manager, p4);
        v0_1.L$0 = p3;
        return v0_1;
    }

    public final Object invoke(com.yunke.live.business.h p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$observeVolumeChange$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((com.yunke.live.business.h) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v4_1 = new IllegalStateException;
            v4_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v4_1;
        } else {
            int v0_10;
            kotlin.e.b(p5);
            String v5_6 = ((com.yunke.live.business.h) this.L$0);
            if ((!this.$isAllowHookAudio) || ((com.yunke.live.business.HeadsetDetectionManager.a.e()) || (!com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager().isAudioHookStart()))) {
                if (v5_6.a() != 1065353216) {
                    v0_10 = v5_6.a();
                } else {
                    v0_10 = 1065353216;
                }
            } else {
                v0_10 = 0;
            }
            timber.log.Timber$b v1_2 = timber.log.Timber.a.v("ScriptRenderEngine");
            String v5_1 = v5_6.a();
            Object[] v2_2 = new StringBuilder();
            v2_2.append("更新TTS音量：");
            v2_2.append(v5_1);
            v2_2.append(" -> ");
            v2_2.append(v0_10);
            Object[] v2_4 = new Object[0];
            v1_2.a(v2_2.toString(), v2_4);
            this.$manager.w(v0_10);
            return kotlin.l.a;
        }
    }
}
