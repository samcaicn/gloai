package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialEditViewModel$loadGroups$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel b;
    final synthetic int c;

    MaterialEditViewModel$loadGroups$2(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p1, int p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$loadGroups$2(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$loadGroups$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p24)
    {
        boolean v2_2;
        kotlinx.coroutines.flow.MutableStateFlow v0_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v2_4 = this.a;
        try {
            if (!v2_4) {
                kotlin.ResultKt.throwOnFailure(p24);
                boolean v2_9 = new java.util.ArrayList();
                int v4_6 = this.b;
                int v5_0 = this.c;
                int v6_1 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.d(v4_6);
                int v7_2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
                int v8_2 = new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$loadGroups$2$1$1(v2_9, v4_6, v5_0);
                this.a = 1;
                v2_2 = v6_1.d(v7_2, v8_2, this);
                if (v2_2 != v0_3) {
                    kotlinx.coroutines.flow.MutableStateFlow v0_8 = kotlin.Result.constructor-impl(((java.util.List) v2_2));
                } else {
                    return v0_3;
                }
            } else {
                if (v2_4 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p24);
                    v2_2 = p24;
                }
            }
        } catch (kotlinx.coroutines.flow.MutableStateFlow v0_10) {
            v0_8 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_10));
        } catch (kotlinx.coroutines.flow.MutableStateFlow v0_9) {
            throw v0_9;
        } catch (kotlinx.coroutines.flow.MutableStateFlow v0_6) {
            v0_8 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_6));
        }
        boolean v2_6 = this.b;
        if (kotlin.Result.isSuccess-impl(v0_8)) {
            int v4_5 = ((java.util.List) v0_8);
            if (com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.c(v2_6) == this.c) {
                boolean v2_7 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.g(v2_6);
                while(true) {
                    int v19_1;
                    boolean v3_8 = v2_7.getValue();
                    int v5_4 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v3_8);
                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v5_4.s(), v4_5)) || (v5_4.t())) {
                        v19_1 = v4_5;
                        v5_4 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(v5_4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v19_1, 0, 8191, 0);
                    } else {
                        v19_1 = v4_5;
                    }
                    if (v2_7.compareAndSet(v3_8, v5_4)) {
                        break;
                    }
                    v4_5 = v19_1;
                }
            }
        }
        boolean v2_10 = this.b;
        boolean v3_10 = this.c;
        kotlinx.coroutines.flow.MutableStateFlow v0_12 = kotlin.Result.exceptionOrNull-impl(v0_8);
        if ((v0_12 != null) && (com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.c(v2_10) == v3_10)) {
            boolean v3_1 = new StringBuilder();
            v3_1.append("归组弹层分组列表拉取失败，保留旧值：");
            v3_1.append(v0_12);
            com.yunke.util.j.a("MaterialEditVM", v3_1.toString());
            kotlinx.coroutines.flow.MutableStateFlow v0_1 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.g(v2_10);
            do {
                boolean v2_0 = v0_1.getValue();
            } while(!v0_1.compareAndSet(v2_0, com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v2_0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 16383, 0)));
        }
        return kotlin.Unit.INSTANCE;
    }
}
