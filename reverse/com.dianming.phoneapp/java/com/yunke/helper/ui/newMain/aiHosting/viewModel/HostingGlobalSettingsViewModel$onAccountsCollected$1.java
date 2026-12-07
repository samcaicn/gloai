package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingGlobalSettingsViewModel$onAccountsCollected$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel b;

    HostingGlobalSettingsViewModel$onAccountsCollected$1(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel$onAccountsCollected$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel$onAccountsCollected$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p20)
    {
        kotlin.Unit v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v2_3 = this.a;
        try {
            if (!v2_3) {
                kotlin.ResultKt.throwOnFailure(p20);
                boolean v2_0 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel.b(this.b);
                this.a = 1;
                if (v2_0.A(this) != v0_1) {
                    com.yunke.common.utils.b0.p("KEY_GET_MORE_APP_INFO", 1);
                    kotlin.Unit v0_5 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } else {
                    return v0_1;
                }
            } else {
                if (v2_3 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p20);
                }
            }
        } catch (kotlin.Unit v0_7) {
            v0_5 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_7));
        } catch (kotlin.Unit v0_6) {
            throw v0_6;
        } catch (kotlin.Unit v0_3) {
            v0_5 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_3));
        }
        if (kotlin.Result.exceptionOrNull-impl(v0_5) != null) {
            com.yunke.common.utils.b0.p("KEY_GET_MORE_APP_INFO", 1);
        }
        kotlin.Unit v0_12 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel.d(this.b);
        do {
            boolean v2_4 = v0_12.getValue();
        } while(!v0_12.compareAndSet(v2_4, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState.o(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) v2_4), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0)));
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel.e(this.b);
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel.f(this.b);
        return kotlin.Unit.INSTANCE;
    }
}
