package com.yunke.live.business.director.studio.engine.script;
final class ScriptRenderEngine$warmupPolishChunkTts$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.tts.LiveBroadcastTTSManager $manager;
    final synthetic String $speakerId;
    final synthetic String $speakerVersion;
    final synthetic String $text;
    int label;

    public ScriptRenderEngine$warmupPolishChunkTts$1(com.yunke.tts.LiveBroadcastTTSManager p1, String p2, String p3, String p4, kotlin.coroutines.c p5)
    {
        this.$manager = p1;
        this.$text = p2;
        this.$speakerId = p3;
        this.$speakerVersion = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$warmupPolishChunkTts$1(this.$manager, this.$text, this.$speakerId, this.$speakerVersion, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$warmupPolishChunkTts$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p8);
                timber.log.Timber$b v8_7 = this.$manager;
                String v1_3 = this.$text;
                String v5 = this.$speakerId;
                String v6 = this.$speakerVersion;
                this.label = 1;
                if (v8_7.A(v1_3, v5, v6, this) != v0_0) {
                    timber.log.Timber$b v8_6 = timber.log.Timber.a.v("ScriptRenderEngine");
                    kotlin.l v7_4 = this.$text.length();
                    Object[] v0_3 = new StringBuilder();
                    v0_3.append("润色块 TTS 预热完成，长度=");
                    v0_3.append(v7_4);
                    Object[] v0_4 = new Object[0];
                    v8_6.a(v0_3.toString(), v0_4);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v7_1 = new IllegalStateException;
                    v7_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v7_1;
                } else {
                    kotlin.e.b(p8);
                }
            }
        } catch (kotlin.l v7_2) {
            Object[] v0_1 = new Object[0];
            timber.log.Timber.a.v("ScriptRenderEngine").t(v7_2, "润色块 TTS 预热失败", v0_1);
        }
        return kotlin.l.a;
    }
}
