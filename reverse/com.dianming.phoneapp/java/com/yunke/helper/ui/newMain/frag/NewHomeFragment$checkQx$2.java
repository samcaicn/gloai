package com.yunke.helper.ui.newMain.frag;
final class NewHomeFragment$checkQx$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic com.yunke.helper.ui.newMain.frag.NewHomeFragment c;

    NewHomeFragment$checkQx$2(com.yunke.helper.ui.newMain.frag.NewHomeFragment p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.ui.newMain.frag.NewHomeFragment$checkQx$2 v0_1 = new com.yunke.helper.ui.newMain.frag.NewHomeFragment$checkQx$2(this.c, p4);
        v0_1.b = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.frag.NewHomeFragment$checkQx$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        boolean v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Boolean v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            this.b = ((kotlinx.coroutines.CoroutineScope) this.b);
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
            }
        }
        if (this.c.isAdded()) {
            kotlin.Unit v6_7 = com.yunke.helper.ui.newMain.frag.NewHomeFragment.m(this.c);
            try {
                boolean v0_4 = this.c.requireActivity();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "requireActivity()");
                boolean v0_7 = kotlin.Result.constructor-impl(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.c(v0_4)));
            } catch (boolean v0_8) {
                v0_7 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_8));
            }
            Boolean v1_2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            if (kotlin.Result.isFailure-impl(v0_7)) {
                v0_7 = v1_2;
            }
            v6_7.p(((Boolean) v0_7).booleanValue());
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }
}
