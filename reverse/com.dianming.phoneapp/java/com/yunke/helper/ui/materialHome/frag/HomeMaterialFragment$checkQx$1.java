package com.yunke.helper.ui.materialHome.frag;
final class HomeMaterialFragment$checkQx$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment b;

    HomeMaterialFragment$checkQx$1(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$checkQx$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$checkQx$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p12)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p12);
            String v12_3 = new kotlin.jvm.internal.Ref$BooleanRef();
            try {
                String v4_2 = this.b.requireActivity();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "requireActivity()");
                v12_3.element = com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.c(v4_2);
            } catch (int v0_2) {
                int v0_3 = v0_2.getMessage();
                String v4_4 = new StringBuilder();
                v4_4.append("主线程初始权限检查异常: ");
                v4_4.append(v0_3);
                com.yunke.util.j.c("checkQx", v4_4.toString());
                v12_3.element = 0;
            }
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$checkQx$1$1(this.b, v12_3, 0), 3, 0);
            com.yunke.util.j.a("checkQx", "主线程");
            if (this.b.isAdded()) {
                if (!v12_3.element) {
                    com.yunke.util.j.a("", "权限获取成功");
                    String v12_9 = com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.r(this.b);
                    if (v12_9 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v12_9 = 0;
                    }
                    v12_9.clTopQx.setVisibility(8);
                } else {
                    com.yunke.util.j.a("", "权限未获取成功");
                    String v12_13 = com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.r(this.b);
                    if (v12_13 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v12_13 = 0;
                    }
                    v12_13.clTopQx.setVisibility(0);
                }
            }
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$checkQx$1$2(this.b, 0), 3, 0);
            return kotlin.Unit.INSTANCE;
        }
    }
}
