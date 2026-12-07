package com.yunke.helper.script.dazhongdianping;
final class DZDPBaseUtilScript$t extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.repository.db.table.AppInstanceModel b;

    DZDPBaseUtilScript$t(com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$t(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript$t) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_4 = this.a;
        if (v1_4 == 0) {
            long v1_3;
            kotlin.ResultKt.throwOnFailure(p6);
            Object v6_7 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.a(v6_7.n(), "启动大众点评中，请稍等...");
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动大众点评中，请稍等...");
            long v1_2 = this.b;
            if (v1_2 == 0) {
                v1_3 = 0;
            } else {
                v1_3 = v1_2.getIndex();
            }
            com.yunke.helper.utils.AppUtils.a.r();
            Object v6_1 = v6_7.n();
            StringBuilder v3_2 = new StringBuilder();
            v3_2.append("已调用打开大众点评，index=");
            v3_2.append(v1_3);
            com.yunke.util.j.a(v6_1, v3_2.toString());
            this.a = 1;
            if (com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.N(1000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_4 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
