package com.yunke.tts;
final class TTSSynthesisScheduler$urgentSynthesize$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.tts.ITTSClient$TTSConfig $actualConfig;
    final synthetic String $cacheKey;
    final synthetic String $speakerId;
    final synthetic String $speakerVersion;
    final synthetic String $text;
    final synthetic com.yunke.tts.ITTSClient$a $ttsResult;
    int label;
    final synthetic com.yunke.tts.TTSSynthesisScheduler this$0;

    public TTSSynthesisScheduler$urgentSynthesize$2(com.yunke.tts.TTSSynthesisScheduler p1, String p2, String p3, String p4, String p5, com.yunke.tts.ITTSClient$a p6, com.yunke.tts.ITTSClient$TTSConfig p7, kotlin.coroutines.c p8)
    {
        this.this$0 = p1;
        this.$cacheKey = p2;
        this.$text = p3;
        this.$speakerId = p4;
        this.$speakerVersion = p5;
        this.$ttsResult = p6;
        this.$actualConfig = p7;
        super(2, p8);
        return;
    }

    public final kotlin.coroutines.c create(Object p10, kotlin.coroutines.c p11)
    {
        return new com.yunke.tts.TTSSynthesisScheduler$urgentSynthesize$2(this.this$0, this.$cacheKey, this.$text, this.$speakerId, this.$speakerVersion, this.$ttsResult, this.$actualConfig, p11);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.tts.TTSSynthesisScheduler$urgentSynthesize$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p17)
    {
        Object v15 = kotlin.coroutines.intrinsics.a.e();
        kotlin.l v0_0 = this.label;
        try {
            if (v0_0 == null) {
                kotlin.e.b(p17);
                kotlin.l v0_7 = com.yunke.tts.TTSSynthesisScheduler.b(this.this$0);
                Object[] v2_1 = this.$text;
                String v3_1 = this.$speakerId;
                String v5_0 = this.$cacheKey;
                String v4_1 = this.$speakerVersion;
                byte[] v6_1 = this.$ttsResult.b();
                String v7_1 = this.$ttsResult.a();
                long v8_1 = this.$actualConfig.getFormat();
                long v9_1 = this.$ttsResult.c();
                int v11_1 = this.$ttsResult.d();
                this.label = 1;
                if (com.yunke.tts.TTSCacheManager.u(v0_7, v5_0, v2_1, v3_1, v4_1, v6_1, v7_1, v8_1, v9_1, v11_1, 0, this, 512, 0) == v15) {
                    return v15;
                }
            } else {
                if (v0_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.e.b(p17);
                }
            }
        } catch (kotlin.l v0_4) {
            Object[] v2_3 = new Object[0];
            timber.log.Timber.a.f(v0_4, "保存紧急合成缓存失败", v2_3);
        }
        return kotlin.l.a;
    }
}
