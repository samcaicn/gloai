package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingEmployeeChooseViewModel$loadAll$2$otherDeferred$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel b;

    HostingEmployeeChooseViewModel$loadAll$2$otherDeferred$1(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$loadAll$2$otherDeferred$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$loadAll$2$otherDeferred$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.Unit v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.Result$Companion v1 = this.a;
        try {
            if (v1 == null) {
                kotlin.ResultKt.throwOnFailure(p4);
                Object v4_11 = this.b;
                this.a = 1;
                if (com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.j(v4_11, this) != v0_0) {
                    Object v4_6 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } else {
                    return v0_0;
                }
            } else {
                if (v1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p4);
                }
            }
        } catch (Object v4_8) {
            v4_6 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v4_8));
        } catch (Object v4_7) {
            throw v4_7;
        } catch (Object v4_4) {
            v4_6 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v4_4));
        }
        kotlin.Result.isFailure-impl(v4_6);
        return kotlin.Unit.INSTANCE;
    }
}
