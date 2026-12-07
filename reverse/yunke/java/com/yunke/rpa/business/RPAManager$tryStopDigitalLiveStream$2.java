package com.yunke.rpa.business;
final class RPAManager$tryStopDigitalLiveStream$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $humanScriptId;
    final synthetic String $humanType;
    final synthetic String $roomIdStr;
    int label;

    public RPAManager$tryStopDigitalLiveStream$2(String p1, String p2, kotlin.jvm.internal.Ref$ObjectRef p3, kotlin.coroutines.c p4)
    {
        this.$humanType = p1;
        this.$roomIdStr = p2;
        this.$humanScriptId = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.rpa.business.RPAManager$tryStopDigitalLiveStream$2(this.$humanType, this.$roomIdStr, this.$humanScriptId, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.RPAManager$tryStopDigitalLiveStream$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1_1 = this.label;
        try {
            if (v1_1 == 0) {
                kotlin.e.b(p6);
                int v1_5 = this.$roomIdStr;
                kotlin.jvm.internal.Ref$ObjectRef v3 = this.$humanScriptId;
                int v6_2;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(this.$humanType, "baidu")) {
                    v6_2 = 0;
                } else {
                    v6_2 = new com.yunke.rpa.data.b();
                }
                int v1_0 = kotlin.text.s.l(v1_5);
                if ((v6_2 != 0) && (v1_0 != 0)) {
                    int v1_4;
                    int v1_3 = ((Integer) v3.element);
                    if (v1_3 == 0) {
                        v1_4 = 0;
                    } else {
                        v1_4 = v1_3.intValue();
                    }
                    this.label = 1;
                    if (v6_2.d(v1_4, this) == v0) {
                        return v0;
                    }
                }
            } else {
                if (v1_1 != 1) {
                    Object v5_2 = new IllegalStateException;
                    v5_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_2;
                } else {
                    kotlin.e.b(p6);
                }
            }
        } catch (Object v5_3) {
            timber.log.Timber.a.s(v5_3);
        }
        return kotlin.l.a;
    }
}
