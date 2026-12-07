package com.yunke.tts;
final class PlaybackController$playPausePrefixIfNeeded$prefixText$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic kotlinx.coroutines.r0 $deferred;
    int label;

    public PlaybackController$playPausePrefixIfNeeded$prefixText$1(kotlinx.coroutines.r0 p1, kotlin.coroutines.c p2)
    {
        this.$deferred = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.tts.PlaybackController$playPausePrefixIfNeeded$prefixText$1(this.$deferred, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.tts.PlaybackController$playPausePrefixIfNeeded$prefixText$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p4);
            String v4_3 = this.$deferred;
            if (v4_3 == null) {
                return 0;
            } else {
                this.label = 1;
                p4 = v4_3.await(this);
                if (p4 == v0) {
                    return v0;
                }
            }
        } else {
            if (v1 != 1) {
                int v3_1 = new IllegalStateException;
                v3_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_1;
            } else {
                kotlin.e.b(p4);
            }
        }
        return ((String) p4);
    }
}
