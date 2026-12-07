package com.yunke.helper.ui.materialHome.frag;
final class HomeMaterialFragment$checkQx$1$1$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment b;

    HomeMaterialFragment$checkQx$1$1$2(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$checkQx$1$1$2(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$checkQx$1$1$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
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
                v2_3.clTopQx.setVisibility(0);
                com.yunke.util.j.a("checkQx", "后台异常导致权限未获取成功");
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
