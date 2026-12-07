package com.yunke.live.business.director;
final class DurationProgramManager$startProgram$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.live.business.director.DurationProgramManager this$0;

    public DurationProgramManager$startProgram$1(com.yunke.live.business.director.DurationProgramManager p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.director.DurationProgramManager$startProgram$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.DurationProgramManager$startProgram$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.live.business.director.DurationProgramManager v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p9);
        } else {
            if (v1_0 != 1) {
                kotlin.l v8_2 = new IllegalStateException;
                v8_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v8_2;
            } else {
                kotlin.e.b(p9);
                long v3_0 = com.yunke.live.business.director.DurationProgramManager.l(this.this$0);
                com.yunke.live.business.director.DurationProgramManager.n(this.this$0, System.currentTimeMillis());
                com.yunke.live.business.director.DurationProgramManager v1_1 = this.this$0;
                com.yunke.live.business.director.DurationProgramManager.k(this.this$0).j(v1_1, new com.yunke.live.model.info.CameraProgramInfo(v3_0, com.yunke.live.business.director.DurationProgramManager.l(v1_1)));
            }
        }
        if (!com.yunke.live.business.director.DurationProgramManager.m(this.this$0)) {
            return kotlin.l.a;
        } else {
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(60000, this) != v0) {
            } else {
                return v0;
            }
        }
    }
}
