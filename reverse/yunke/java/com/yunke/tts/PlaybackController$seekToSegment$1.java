package com.yunke.tts;
final class PlaybackController$seekToSegment$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.tts.PlaybackController this$0;

    public PlaybackController$seekToSegment$1(com.yunke.tts.PlaybackController p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.tts.PlaybackController$seekToSegment$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.tts.PlaybackController$seekToSegment$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlinx.coroutines.flow.q v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.tts.c$b v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p4);
                Exception v4_3 = this.this$0;
                this.label = 1;
                this = com.yunke.tts.PlaybackController.q(v4_3, this);
                if (this == v0_0) {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    j4.l v3_1 = new IllegalStateException;
                    v3_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v3_1;
                } else {
                    kotlin.e.b(p4);
                }
            }
        } catch (java.util.concurrent.CancellationException) {
        } catch (Exception v4_2) {
            com.yunke.tts.c$b v1_2 = new Object[0];
            timber.log.Timber.a.f(v4_2, "跳转后播放出错", v1_2);
            com.yunke.tts.PlaybackController.m(this.this$0).setValue(new com.yunke.tts.c$b(v4_2));
            j4.l v3_3 = com.yunke.tts.PlaybackController.j(this.this$0);
            if (v3_3 != null) {
                v3_3.invoke(v4_2);
            }
        }
        return kotlin.l.a;
    }
}
