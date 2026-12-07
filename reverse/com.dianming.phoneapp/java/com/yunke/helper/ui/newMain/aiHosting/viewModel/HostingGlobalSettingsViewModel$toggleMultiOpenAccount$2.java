package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingGlobalSettingsViewModel$toggleMultiOpenAccount$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel b;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel c;
    final synthetic boolean d;

    HostingGlobalSettingsViewModel$toggleMultiOpenAccount$2(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel p1, com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel p2, boolean p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel$toggleMultiOpenAccount$2(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel$toggleMultiOpenAccount$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlin.Result$Companion v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_1 = this.a;
        try {
            if (v1_1 == 0) {
                kotlin.ResultKt.throwOnFailure(p6);
                int v1_2 = this.c;
                boolean v3 = this.d;
                kotlin.Unit v6_1 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel.b(this.b);
                int v1_0 = v1_2.l();
                this.a = 1;
                if (v6_1.E(v1_0, v3, this) != v0_0) {
                    kotlin.Unit v6_7 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p6);
                }
            }
        } catch (kotlin.Unit v6_9) {
            v6_7 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_9));
        } catch (kotlin.Unit v6_8) {
            throw v6_8;
        } catch (kotlin.Unit v6_5) {
            v6_7 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_5));
        }
        kotlin.Result.exceptionOrNull-impl(v6_7);
        return kotlin.Unit.INSTANCE;
    }
}
