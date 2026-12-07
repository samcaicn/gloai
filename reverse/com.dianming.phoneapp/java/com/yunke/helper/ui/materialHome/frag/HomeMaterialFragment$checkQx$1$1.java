package com.yunke.helper.ui.materialHome.frag;
final class HomeMaterialFragment$checkQx$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment b;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef c;

    HomeMaterialFragment$checkQx$1$1(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p1, kotlin.jvm.internal.Ref$BooleanRef p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$checkQx$1$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$checkQx$1$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p10);
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p10);
            }
        }
        com.yunke.util.j.a("checkQx", "等待中");
        if (!this.b.isAdded()) {
            com.yunke.util.j.a("checkQx", "Fragment 已分离，跳过权限检查和 UI 更新");
        } else {
            try {
                com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment v0_2 = this.c;
                int v3_1 = this.b.requireActivity();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireActivity()");
                v0_2.element = com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.c(v3_1);
                kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$checkQx$1$1$1(this.b, this.c, 0), 3, 0);
            } catch (com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment v0_4) {
                com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment v0_5 = v0_4.getMessage();
                kotlinx.coroutines.CoroutineScope v2_5 = new StringBuilder();
                v2_5.append("后台权限检查或UI更新异常: ");
                v2_5.append(v0_5);
                com.yunke.util.j.c("checkQx", v2_5.toString());
                kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$checkQx$1$1$2(this.b, 0), 3, 0);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
