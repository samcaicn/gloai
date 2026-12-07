package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialEditViewModel$resolveBackfilledGroupName$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel b;
    final synthetic int c;
    final synthetic String d;

    MaterialEditViewModel$resolveBackfilledGroupName$1(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p1, int p2, String p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$resolveBackfilledGroupName$1(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$resolveBackfilledGroupName$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p26)
    {
        kotlin.Unit v0_4;
        boolean v6_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.Unit v0_7 = this.a;
        try {
            if (v0_7 == null) {
                kotlin.ResultKt.throwOnFailure(p26);
                kotlin.Unit v0_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.d(this.b);
                String v2_2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
                this.a = 1;
                v0_4 = com.yunke.helper.ui.newMain.material.repository.MaterialRepository.e(v0_0, v2_2, 0, this, 2, 0);
                if (v0_4 != v6_0) {
                    kotlin.Unit v0_10 = kotlin.Result.constructor-impl(((java.util.List) v0_4));
                } else {
                    return v6_0;
                }
            } else {
                if (v0_7 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p26);
                    v0_4 = p26;
                }
            }
        } catch (kotlin.Unit v0_12) {
            v0_10 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_12));
        } catch (kotlin.Unit v0_11) {
            throw v0_11;
        } catch (kotlin.Unit v0_8) {
            v0_10 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_8));
        }
        kotlinx.coroutines.flow.MutableStateFlow v1_6 = this.b;
        String v2_4 = this.c;
        String v4_1 = this.d;
        if (kotlin.Result.isSuccess-impl(v0_10)) {
            boolean v5_5 = ((java.util.List) v0_10).iterator();
            while (v5_5.hasNext()) {
                boolean v6_2 = v5_5.next();
                if (((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) v6_2).g() == v2_4) {
                }
                boolean v6_3 = ((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) v6_2);
                if (v6_3) {
                    String v11 = v6_3.h();
                    if (v11 != null) {
                        kotlinx.coroutines.flow.MutableStateFlow v1_7 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.g(v1_6);
                        do {
                            boolean v5_6 = v1_7.getValue();
                            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v7_0 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v5_6);
                            if (kotlin.jvm.internal.Intrinsics.areEqual(v7_0.x(), v4_1)) {
                                boolean v6_6 = v7_0.z();
                                if ((v6_6) && ((v6_6.intValue() == v2_4) && (kotlin.text.StringsKt.isBlank(v7_0.r())))) {
                                    v7_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(v7_0, 0, 0, 0, v11, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32759, 0);
                                }
                            }
                        } while(!v1_7.compareAndSet(v5_6, v7_0));
                    }
                }
            }
            v6_2 = 0;
        }
        kotlin.Unit v0_1 = kotlin.Result.exceptionOrNull-impl(v0_10);
        if (v0_1 != null) {
            kotlinx.coroutines.flow.MutableStateFlow v1_1 = new StringBuilder();
            v1_1.append("编辑回填分组名解析失败（group/list 兜底）：");
            v1_1.append(v0_1);
            com.yunke.util.j.a("MaterialEditVM", v1_1.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
