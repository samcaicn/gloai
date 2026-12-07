package com.yunke.tts;
final class LiveBroadcastTTSManager$answerMultipleQuestions$callbacks$1$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic java.util.List $answers;
    final synthetic j4.l $callback;
    final synthetic int $index;
    final synthetic java.util.List $results;

    public LiveBroadcastTTSManager$answerMultipleQuestions$callbacks$1$1(java.util.List p1, int p2, java.util.List p3, j4.l p4)
    {
        this.$results = p1;
        this.$index = p2;
        this.$answers = p3;
        this.$callback = p4;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.tts.InterruptResult) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.tts.InterruptResult p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "result");
        this.$results.add(p2);
        if (this.$index == (this.$answers.size() - 1)) {
            j4.l v2_1 = this.$callback;
            if (v2_1 != null) {
                v2_1.invoke(kotlin.collections.CollectionsKt___CollectionsKt.F0(this.$results));
            }
        }
        return;
    }
}
