package com.yunke.helper.ui.materialHome.frag;
final class HomeMaterialFragment$checkQx$1$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment b;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef c;

    HomeMaterialFragment$checkQx$1$1$1(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p1, kotlin.jvm.internal.Ref$BooleanRef p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$checkQx$1$1$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$checkQx$1$1$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p2);
            if (this.b.isAdded()) {
                String v2_3 = com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.r(this.b);
                if (v2_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_3 = 0;
                }
                String v0_3;
                if (!this.c.element) {
                    v0_3 = 8;
                } else {
                    v0_3 = 0;
                }
                v2_3.clTopQx.setVisibility(v0_3);
                com.yunke.util.j.a("checkQx", "主线程完成");
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
