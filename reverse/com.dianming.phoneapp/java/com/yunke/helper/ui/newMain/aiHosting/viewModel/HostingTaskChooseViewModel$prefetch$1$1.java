package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingTaskChooseViewModel$prefetch$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel b;
    final synthetic String c;

    HostingTaskChooseViewModel$prefetch$1$1(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel$prefetch$1$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel$prefetch$1$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.Result$Companion v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.a;
        try {
            if (v1_0 == null) {
                kotlin.ResultKt.throwOnFailure(p5);
                String v1_1 = this.c;
                kotlin.Unit v5_1 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel.b(this.b);
                this.a = 1;
                if (v5_1.x(v1_1, this) != v0_0) {
                    kotlin.Unit v5_7 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p5);
                }
            }
        } catch (kotlin.Unit v5_9) {
            v5_7 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v5_9));
        } catch (kotlin.Unit v5_8) {
            throw v5_8;
        } catch (kotlin.Unit v5_5) {
            v5_7 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v5_5));
        }
        kotlin.Result.exceptionOrNull-impl(v5_7);
        return kotlin.Unit.INSTANCE;
    }
}
