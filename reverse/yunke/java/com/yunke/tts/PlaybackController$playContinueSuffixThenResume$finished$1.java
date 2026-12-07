package com.yunke.tts;
final class PlaybackController$playContinueSuffixThenResume$finished$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.tts.f $suffix;
    int label;
    final synthetic com.yunke.tts.PlaybackController this$0;

    public PlaybackController$playContinueSuffixThenResume$finished$1(com.yunke.tts.f p1, com.yunke.tts.PlaybackController p2, kotlin.coroutines.c p3)
    {
        this.$suffix = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.tts.PlaybackController$playContinueSuffixThenResume$finished$1(this.$suffix, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.tts.PlaybackController$playContinueSuffixThenResume$finished$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p14)
    {
        com.yunke.tts.PlaybackController$playContinueSuffixThenResume$finished$1 v10;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p14);
            if (this.$suffix.a() <= 0) {
                com.yunke.tts.TTSSynthesisScheduler v5_2 = com.yunke.tts.PlaybackController.i(this.this$0);
                String v6 = this.$suffix.b();
                String v7_1 = com.yunke.tts.PlaybackController.f(this.this$0);
                String v8 = com.yunke.tts.PlaybackController.g(this.this$0);
                this.label = 2;
                v10 = this;
                p14 = com.yunke.tts.TTSSynthesisScheduler.t(v5_2, v6, v7_1, v8, 0, this, 8, 0);
                if (p14 != v0) {
                    Boolean v13_2 = com.yunke.tts.PlaybackController.h(v10.this$0);
                    String v14_9 = ((com.yunke.tts.TTSSynthesisScheduler$c) p14).a();
                    String v1_2 = com.yunke.tts.PlaybackController.e(v10.this$0);
                    v10.label = 3;
                    if (v13_2.c(v14_9, v1_2, v10) == v0) {
                        return v0;
                    }
                }
            } else {
                com.yunke.tts.TTSSynthesisScheduler v5_1 = this.$suffix.a();
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(v5_1, this) != v0) {
                }
            }
        } else {
            if (v1_0 == 1) {
                kotlin.e.b(p14);
            } else {
                if (v1_0 == 2) {
                    kotlin.e.b(p14);
                    v10 = this;
                } else {
                    if (v1_0 != 3) {
                        Boolean v13_4 = new IllegalStateException;
                        v13_4("call to \'resume\' before \'invoke\' with coroutine");
                        throw v13_4;
                    } else {
                        kotlin.e.b(p14);
                    }
                }
            }
        }
        return d4.a.a(1);
    }
}
