package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingHomeViewModel$loadWorkInfo$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel c;

    HostingHomeViewModel$loadWorkInfo$1(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel$loadWorkInfo$1(this.c, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel$loadWorkInfo$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_1;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_2 = this.b;
        try {
            if (v1_2 == null) {
                kotlin.ResultKt.throwOnFailure(p5);
                kotlin.Unit v5_15 = this.c;
                String v1_0 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.d(v5_15);
                this.a = v5_15;
                this.b = 1;
                String v1_1 = v1_0.v(this);
                if (v1_1 != v0_0) {
                    v0_1 = v5_15;
                    p5 = v1_1;
                    com.yunke.common.utils.b0.p("key_last_message_robot", 1);
                    com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.b(v0_1, ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) p5));
                    kotlin.Unit v5_5 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_1 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel) this.a);
                    kotlin.ResultKt.throwOnFailure(p5);
                }
            }
        } catch (kotlin.Unit v5_7) {
            v5_5 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v5_7));
        } catch (kotlin.Unit v5_6) {
            throw v5_6;
        } catch (kotlin.Unit v5_3) {
            v5_5 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v5_3));
        }
        kotlin.Unit v5_11 = kotlin.Result.exceptionOrNull-impl(v5_5);
        if (v5_11 != null) {
            com.yunke.common.utils.b0.p("key_last_message_robot", 0);
            kotlin.Unit v5_12 = v5_11.getMessage();
            String v0_6 = new StringBuilder();
            v0_6.append("getWorkInfo 失败：");
            v0_6.append(v5_12);
            com.yunke.util.j.c("HostingHome", v0_6.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
