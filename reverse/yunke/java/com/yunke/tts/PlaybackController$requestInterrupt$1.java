package com.yunke.tts;
final class PlaybackController$requestInterrupt$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.tts.InterruptRequest $request;
    int label;
    final synthetic com.yunke.tts.PlaybackController this$0;

    public PlaybackController$requestInterrupt$1(com.yunke.tts.PlaybackController p1, com.yunke.tts.InterruptRequest p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$request = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.tts.PlaybackController$requestInterrupt$1(this.this$0, this.$request, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.tts.PlaybackController$requestInterrupt$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p20)
    {
        Object v2 = kotlin.coroutines.intrinsics.a.e();
        java.util.concurrent.PriorityBlockingQueue v0_1 = this.label;
        try {
            if (v0_1 == null) {
                kotlin.e.b(p20);
                java.util.concurrent.PriorityBlockingQueue v0_17 = this.this$0;
                Object[] v6_0 = this.$request;
                this.label = 1;
                java.util.concurrent.PriorityBlockingQueue v0_0 = com.yunke.tts.PlaybackController.r(v0_17, v6_0, this);
                if (v0_0 != v2) {
                    java.util.concurrent.PriorityBlockingQueue v0_2 = com.yunke.tts.InterruptRequest.b(this.$request, 0, 0, 0, 0, 0, 0, 0, 0, ((com.yunke.tts.d) this), 0, 767, 0);
                    if (com.yunke.tts.PlaybackController$requestInterrupt$1$a.a[v0_2.h().ordinal()] != 1) {
                        com.yunke.tts.PlaybackController.k(this.this$0).offer(v0_2);
                    } else {
                        Object[] v6_5 = this.this$0;
                        this.label = 2;
                        if (com.yunke.tts.PlaybackController.d(v6_5, v0_2, this) == v2) {
                            return v2;
                        }
                    }
                } else {
                    return v2;
                }
            } else {
                if (v0_1 == 1) {
                    kotlin.e.b(p20);
                    v0_0 = p20;
                } else {
                    if (v0_1 == 2) {
                        kotlin.e.b(p20);
                    } else {
                        if (v0_1 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.e.b(p20);
                        }
                    }
                }
            }
        } catch (java.util.concurrent.PriorityBlockingQueue v0_13) {
            throw v0_13;
        }
        return kotlin.l.a;
    }
}
