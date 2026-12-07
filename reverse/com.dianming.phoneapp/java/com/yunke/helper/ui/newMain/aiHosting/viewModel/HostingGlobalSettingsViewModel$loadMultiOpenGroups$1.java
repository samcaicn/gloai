package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingGlobalSettingsViewModel$loadMultiOpenGroups$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel b;

    HostingGlobalSettingsViewModel$loadMultiOpenGroups$1(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel$loadMultiOpenGroups$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel$loadMultiOpenGroups$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p21)
    {
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel v2_1;
        kotlin.Unit v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel v2_3 = this.a;
        try {
            if (v2_3 == null) {
                kotlin.ResultKt.throwOnFailure(p21);
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel v2_0 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel.b(this.b);
                this.a = 1;
                v2_1 = v2_0.r(this);
                if (v2_1 != v0_2) {
                    kotlin.Unit v0_5 = kotlin.Result.constructor-impl(((java.util.List) v2_1));
                } else {
                    return v0_2;
                }
            } else {
                if (v2_3 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p21);
                    v2_1 = p21;
                }
            }
        } catch (kotlin.Unit v0_7) {
            v0_5 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_7));
        } catch (kotlin.Unit v0_6) {
            throw v0_6;
        } catch (kotlin.Unit v0_3) {
            v0_5 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_3));
        }
        if (kotlin.Result.isSuccess-impl(v0_5)) {
            java.util.List v16_1 = ((java.util.List) v0_5);
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel v2_6 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel.d(this.b);
            do {
                boolean v3_2 = v2_6.getValue();
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState v4_1 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) v3_2);
                if (v4_1.x()) {
                    v4_1 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState.o(v4_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v16_1, 0, 6143, 0);
                }
            } while(!v2_6.compareAndSet(v3_2, v4_1));
        }
        if (kotlin.Result.exceptionOrNull-impl(v0_5) != null) {
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel.g(this.b, "账号数据加载失败，请稍后重试");
        }
        return kotlin.Unit.INSTANCE;
    }
}
