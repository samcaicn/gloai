package com.yunke.tts;
final class LiveBroadcastTTSManager$resumeWithContinueSuffix$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $customSuffixText;
    int label;
    final synthetic com.yunke.tts.LiveBroadcastTTSManager this$0;

    public LiveBroadcastTTSManager$resumeWithContinueSuffix$1(com.yunke.tts.LiveBroadcastTTSManager p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$customSuffixText = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.tts.LiveBroadcastTTSManager$resumeWithContinueSuffix$1(this.this$0, this.$customSuffixText, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.tts.LiveBroadcastTTSManager$resumeWithContinueSuffix$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.tts.PlaybackController v1_1 = this.label;
        if (v1_1 == null) {
            com.yunke.tts.f v12_3;
            kotlin.e.b(p12);
            com.yunke.tts.f v12_2 = com.yunke.tts.LiveBroadcastTTSManager.c(this.this$0).G().getValue();
            if (!(v12_2 instanceof com.yunke.tts.c$e)) {
                v12_3 = 0;
            } else {
                v12_3 = ((com.yunke.tts.c$e) v12_2);
            }
            if (v12_3 != null) {
                com.yunke.tts.f v12_7;
                com.yunke.tts.f v12_4 = this.$customSuffixText;
                if ((v12_4 != null) && (!kotlin.text.StringsKt__StringsKt.W(v12_4))) {
                    v12_7 = new com.yunke.tts.f(this.$customSuffixText, com.yunke.tts.SuffixType.CUSTOM, 300);
                } else {
                    v12_7 = com.yunke.tts.InterruptPhraseManager.m(com.yunke.tts.LiveBroadcastTTSManager.b(this.this$0), com.yunke.tts.SuffixType.CONTINUE_SCRIPT, 0, 0, 300, 6, 0);
                }
                com.yunke.tts.PlaybackController v1_4 = com.yunke.tts.LiveBroadcastTTSManager.c(this.this$0);
                this.label = 1;
                if (v1_4.M(v12_7, this) == v0) {
                    return v0;
                }
            } else {
                return kotlin.l.a;
            }
        } else {
            if (v1_1 != 1) {
                Object v11_3 = new IllegalStateException;
                v11_3("call to \'resume\' before \'invoke\' with coroutine");
                throw v11_3;
            } else {
                kotlin.e.b(p12);
            }
        }
        return kotlin.l.a;
    }
}
