package com.yunke.tts;
final class InterruptPhraseManager$addCustomSuffix$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $text;
    int label;
    final synthetic com.yunke.tts.InterruptPhraseManager this$0;

    public InterruptPhraseManager$addCustomSuffix$1(com.yunke.tts.InterruptPhraseManager p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$text = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.tts.InterruptPhraseManager$addCustomSuffix$1(this.this$0, this.$text, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.tts.InterruptPhraseManager$addCustomSuffix$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.tts.InterruptPhraseManager v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p10);
            com.yunke.tts.InterruptPhraseManager v1_1 = this.this$0;
            String v2_1 = this.$text;
            this.label = 1;
            if (com.yunke.tts.InterruptPhraseManager.h(v1_1, v2_1, 0, 0, this, 6, 0) == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v9_2 = new IllegalStateException;
                v9_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v9_2;
            } else {
                kotlin.e.b(p10);
            }
        }
        return kotlin.l.a;
    }
}
