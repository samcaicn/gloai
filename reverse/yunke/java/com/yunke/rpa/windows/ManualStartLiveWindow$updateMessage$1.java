package com.yunke.rpa.windows;
final class ManualStartLiveWindow$updateMessage$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $message;
    int label;

    public ManualStartLiveWindow$updateMessage$1(String p1, kotlin.coroutines.c p2)
    {
        this.$message = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.windows.ManualStartLiveWindow$updateMessage$1(this.$message, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.windows.ManualStartLiveWindow$updateMessage$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v1_3 = new IllegalStateException;
            v1_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_3;
        } else {
            kotlin.e.b(p2);
            try {
                int v2_1;
                int v2_4 = com.yunke.rpa.windows.y0.b;
            } catch (kotlin.l v1_1) {
                timber.log.Timber.a.s(v1_1);
                return kotlin.l.a;
            }
            if (v2_4 == 0) {
                v2_1 = 0;
            } else {
                v2_1 = v2_4.tvExecuteLog;
            }
            if (v2_1 != 0) {
                v2_1.setText(this.$message);
                return kotlin.l.a;
            } else {
                return kotlin.l.a;
            }
        }
    }
}
