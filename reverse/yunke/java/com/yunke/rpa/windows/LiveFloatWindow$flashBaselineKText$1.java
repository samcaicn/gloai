package com.yunke.rpa.windows;
final class LiveFloatWindow$flashBaselineKText$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public LiveFloatWindow$flashBaselineKText$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.rpa.windows.LiveFloatWindow$flashBaselineKText$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.windows.LiveFloatWindow$flashBaselineKText$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        StringBuilder v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p4);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(3000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v3_1 = new IllegalStateException;
                v3_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_1;
            } else {
                kotlin.e.b(p4);
            }
        }
        kotlin.l v3_3;
        kotlin.l v3_2 = com.yunke.rpa.windows.t0.c;
        if (v3_2 == null) {
            v3_3 = 0;
        } else {
            v3_3 = v3_2.tvSaveBaselineK;
        }
        if (v3_3 != null) {
            String v4_3 = com.yunke.api.live.LiveConfig.a.g();
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append("K=");
            v0_2.append(v4_3);
            v3_3.setText(v0_2.toString());
        }
        return kotlin.l.a;
    }
}
