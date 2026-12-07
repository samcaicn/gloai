package com.yunke.helper.script.growupnew;
final class XHSGrowSearchVideoScript$c extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.repository.db.table.AppInstanceModel b;

    XHSGrowSearchVideoScript$c(com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.growupnew.XHSGrowSearchVideoScript$c(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.growupnew.XHSGrowSearchVideoScript$c) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_1 = this.a;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(p11);
            int v1_0 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "mContext");
            com.yunke.helper.script.util.XhsScriptUtil.a.l(v1_0);
            if (this.b != null) {
                this.a = 3;
                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, this) != v0_0) {
                    com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", this.b.getIndex());
                    this.a = 4;
                    if (com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.F(this) == v0_0) {
                        return v0_0;
                    }
                }
            } else {
                this.a = 1;
                if (com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.F(this) != v0_0) {
                    this.a = 2;
                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, this) != v0_0) {
                        com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", 0);
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(p11);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(p11);
                } else {
                    if (v1_1 == 3) {
                        kotlin.ResultKt.throwOnFailure(p11);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(p11);
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
