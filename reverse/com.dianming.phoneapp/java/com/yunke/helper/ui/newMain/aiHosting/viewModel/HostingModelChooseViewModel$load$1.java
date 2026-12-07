package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingModelChooseViewModel$load$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseViewModel b;
    final synthetic String c;

    HostingModelChooseViewModel$load$1(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseViewModel p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseViewModel$load$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseViewModel$load$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        boolean v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState v1_4 = this.a;
        try {
            if (v1_4 == null) {
                kotlin.ResultKt.throwOnFailure(p11);
                kotlin.Unit v11_21 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseViewModel.b(this.b);
                do {
                    com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState v1_1 = v11_21.getValue();
                } while(!v11_21.compareAndSet(v1_1, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState.e(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState) v1_1), 0, 0, 1, 3, 0)));
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, "5")) {
                    com.yunke.helper.jq.JQAiUtils.a.b();
                }
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState v1_7 = this.b;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(this.c, "5")) {
                    kotlin.Unit v11_9 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseViewModel.a(v1_7);
                    this.a = 2;
                    p11 = v11_9.q(this);
                    if (p11 != v0_0) {
                        kotlin.Unit v11_16 = kotlin.Result.constructor-impl(((java.util.List) p11));
                    }
                } else {
                    kotlin.Unit v11_10 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseViewModel.a(v1_7);
                    com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState v1_9 = com.yunke.helper.jq.JQAiUtils.a.b();
                    this.a = 1;
                    p11 = v11_10.p(v1_9, this);
                    if (p11 != v0_0) {
                    } else {
                    }
                }
                return v0_0;
            } else {
                if (v1_4 == 1) {
                    kotlin.ResultKt.throwOnFailure(p11);
                } else {
                    if (v1_4 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p11);
                    }
                }
            }
        } catch (boolean v0_7) {
            v11_16 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_7));
        } catch (boolean v0_6) {
            throw v0_6;
        } catch (boolean v0_5) {
            v11_16 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_5));
        }
        if (kotlin.Result.isSuccess-impl(v11_16)) {
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState v1_12 = ((java.util.List) v11_16);
            boolean v0_9 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseViewModel.b(this.b);
            do {
                int v2_2 = v0_9.getValue();
                int v3_3 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState) v2_2);
            } while(!v0_9.compareAndSet(v2_2, v3_3.d(v1_12, v3_3.h(), 0)));
        }
        if (kotlin.Result.exceptionOrNull-impl(v11_16) != null) {
            kotlin.Unit v11_2 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseViewModel.b(this.b);
            do {
                boolean v0_2 = v11_2.getValue();
            } while(!v11_2.compareAndSet(v0_2, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState.e(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState) v0_2), 0, 0, 0, 3, 0)));
        }
        return kotlin.Unit.INSTANCE;
    }
}
