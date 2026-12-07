package com.yunke.live.business.director.studio;
final class StudioDirectorManager$stopProgram$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.live.business.director.studio.StudioDirectorManager this$0;

    public StudioDirectorManager$stopProgram$2(com.yunke.live.business.director.studio.StudioDirectorManager p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.director.studio.StudioDirectorManager$stopProgram$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.StudioDirectorManager$stopProgram$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p4);
            int v4_5 = com.yunke.live.business.director.studio.StudioDirectorManager.m(this.this$0);
            if (v4_5 != 0) {
                this.label = 1;
                if (v4_5.i(this) == v0) {
                    return v0;
                }
            }
        } else {
            if (v1 != 1) {
                kotlin.l v3_1 = new IllegalStateException;
                v3_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_1;
            } else {
                kotlin.e.b(p4);
            }
        }
        com.yunke.live.business.director.studio.StudioDirectorManager.q(this.this$0, 0);
        return kotlin.l.a;
    }
}
