package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingHomeViewModel$applyWorkInfo$4 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel b;

    HostingHomeViewModel$applyWorkInfo$4(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel$applyWorkInfo$4(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel$applyWorkInfo$4) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.a;
        try {
            if (v1_0 == null) {
                kotlin.ResultKt.throwOnFailure(p4);
                kotlin.Unit v4_15 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.d(this.b);
                this.a = 1;
                p4 = v4_15.D(this);
                if (p4 != v0_0) {
                    kotlin.Unit v4_5 = kotlin.Result.constructor-impl(((com.yunke.entity.YunkeStatusEntity) p4));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p4);
                }
            }
        } catch (kotlin.Unit v4_7) {
            v4_5 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v4_7));
        } catch (kotlin.Unit v4_6) {
            throw v4_6;
        } catch (kotlin.Unit v4_3) {
            v4_5 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v4_3));
        }
        kotlin.Unit v4_10 = kotlin.Result.exceptionOrNull-impl(v4_5);
        if (v4_10 != null) {
            kotlin.Unit v4_11 = v4_10.getMessage();
            String v0_3 = new StringBuilder();
            v0_3.append("远程关停失败：");
            v0_3.append(v4_11);
            com.yunke.util.j.c("HostingHome", v0_3.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
