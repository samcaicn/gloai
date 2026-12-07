package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingEmployeeEditViewModel$loadCreateDefaults$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel b;

    HostingEmployeeEditViewModel$loadCreateDefaults$1(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$loadCreateDefaults$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$loadCreateDefaults$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p23)
    {
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel v2_4;
        kotlinx.coroutines.flow.MutableStateFlow v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel v2_6 = this.a;
        try {
            if (v2_6 == null) {
                kotlin.ResultKt.throwOnFailure(p23);
                if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.c(this.b), "5")) {
                    com.yunke.helper.jq.JQAiUtils.a.b();
                }
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel v2_3 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.b(this.b);
                this.a = 1;
                v2_4 = v2_3.q(this);
                if (v2_4 != v0_1) {
                    kotlinx.coroutines.flow.MutableStateFlow v0_6 = kotlin.Result.constructor-impl(((java.util.List) v2_4));
                } else {
                    return v0_1;
                }
            } else {
                if (v2_6 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p23);
                    v2_4 = p23;
                }
            }
        } catch (kotlinx.coroutines.flow.MutableStateFlow v0_8) {
            v0_6 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_8));
        } catch (kotlinx.coroutines.flow.MutableStateFlow v0_7) {
            throw v0_7;
        } catch (kotlinx.coroutines.flow.MutableStateFlow v0_4) {
            v0_6 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_4));
        }
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel v2_8 = this.b;
        if (kotlin.Result.isSuccess-impl(v0_6)) {
            kotlinx.coroutines.flow.MutableStateFlow v0_11 = ((java.util.List) v0_6).iterator();
            while (v0_11.hasNext()) {
                com.yunke.repository.model.GetEnterpriseAiListModel v3_3 = v0_11.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.GetEnterpriseAiListModel) v3_3).getName(), "豆包pro_32k")) {
                }
                com.yunke.repository.model.GetEnterpriseAiListModel v3_4 = ((com.yunke.repository.model.GetEnterpriseAiListModel) v3_3);
                if (v3_4 != null) {
                    kotlinx.coroutines.flow.MutableStateFlow v0_12 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.e(v2_8);
                    do {
                        boolean v4_6 = v0_12.getValue();
                        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v5_3 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) v4_6);
                        int v6_0 = v3_4.getId();
                        int v7_1 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.a(v2_8, v3_4.getName(), v3_4.getModel_name());
                        int v8_1 = v3_4.getLogo();
                        if (v8_1 == 0) {
                            v8_1 = "";
                        }
                    } while(!v0_12.compareAndSet(v4_6, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState.p(v5_3, 0, 0, 0, 0, 0, 0, new com.yunke.helper.ui.newMain.aiHosting.model.HostingModelUiModel(v6_0, v7_1, v8_1), 0, 0, 0, 0, 0, 0, 0, 16319, 0)));
                }
            }
            v3_3 = 0;
        }
        return kotlin.Unit.INSTANCE;
    }
}
