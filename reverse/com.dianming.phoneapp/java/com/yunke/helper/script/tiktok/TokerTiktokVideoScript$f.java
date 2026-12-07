package com.yunke.helper.script.tiktok;
final class TokerTiktokVideoScript$f extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    synthetic Object b;
    final synthetic com.yunke.helper.script.tiktok.TokerTiktokVideoScript c;

    TokerTiktokVideoScript$f(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final Object a(com.yunke.repository.model.TokerExecuteVideoModel p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$f) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript$f v0_1 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$f(this.c, p4);
        v0_1.b = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.a(((com.yunke.repository.model.TokerExecuteVideoModel) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            com.yunke.helper.script.tiktok.TokerTiktokVideoScript v1_1 = this.c;
            kotlin.Unit v6_1 = ((com.yunke.repository.model.TokerExecuteVideoModel) this.b).getTitle();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("处理视频失败: ");
            v3_1.append(v6_1);
            com.yunke.helper.script.tiktok.TokerTiktokVideoScript.h0(v1_1, v3_1.toString());
            kotlin.Unit v6_3 = this.c;
            this.a = 1;
            if (com.yunke.helper.script.tiktok.TokerTiktokVideoScript.U(v6_3, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
