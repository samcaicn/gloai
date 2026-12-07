package com.yunke.helper.utils;
final class AddMaterialNewsUtil$requestMediaPermissions$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic android.app.Activity c;

    AddMaterialNewsUtil$requestMediaPermissions$2(android.app.Activity p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.utils.AddMaterialNewsUtil$requestMediaPermissions$2(this.c, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.utils.AddMaterialNewsUtil$requestMediaPermissions$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_1 = this.b;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            IllegalStateException v6_5 = this.c;
            this.a = v6_5;
            this.b = 1;
            Object v1_0 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(this), 1);
            v1_0.initCancellability();
            com.hjq.permissions.g0.a0(v6_5).p(kotlin.collections.CollectionsKt.arrayListOf(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"}))).s(new com.yunke.helper.utils.AddMaterialNewsUtil$requestMediaPermissions$2$1$1(v1_0, v6_5));
            v1_0.invokeOnCancellation(com.yunke.helper.utils.AddMaterialNewsUtil$requestMediaPermissions$2$a.a);
            IllegalStateException v6_2 = v1_0.getResult();
            if (v6_2 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (v6_2 != v0_0) {
                return v6_2;
            } else {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
                return p6;
            }
        }
    }
}
