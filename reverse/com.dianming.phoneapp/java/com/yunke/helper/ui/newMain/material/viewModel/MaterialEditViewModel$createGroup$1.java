package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialEditViewModel$createGroup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel c;
    final synthetic String d;

    MaterialEditViewModel$createGroup$1(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.c = p1;
        this.d = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$createGroup$1(this.c, this.d, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$createGroup$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p27)
    {
        Object v0_6;
        String v2_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v0_12 = this.b;
        try {
            if (v0_12 == null) {
                kotlin.ResultKt.throwOnFailure(p27);
                com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v5_6 = this.d;
                Object v0_5 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.d(this.c);
                this.b = 1;
                v0_6 = v0_5.a(v5_6, this);
                if (v0_6 != v2_1) {
                    Object v0_9 = kotlin.Result.constructor-impl(kotlin.coroutines.jvm.internal.Boxing.boxInt(((Number) v0_6).intValue()));
                    int v4_1 = this.c;
                    String v9 = this.d;
                    if (kotlin.Result.isSuccess-impl(v0_9)) {
                        int v23 = ((Number) v0_9).intValue();
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.k(v4_1, 0);
                        int v4_3 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.g(v4_1);
                        do {
                            int v7_0 = v4_3.getValue();
                        } while(!v4_3.compareAndSet(v7_0, com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v7_0), 0, 0, 0, v9, kotlin.coroutines.jvm.internal.Boxing.boxInt(v23), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 31719, 0)));
                    }
                    int v3_4 = this.c;
                    if (kotlin.Result.exceptionOrNull-impl(v0_9) != null) {
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.k(v3_4, 0);
                        int v3_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.f(v3_4);
                        this.a = v0_9;
                        this.b = 2;
                        if (v3_0.send("新建分组失败", this) == v2_1) {
                            return v2_1;
                        }
                    }
                } else {
                    return v2_1;
                }
            } else {
                if (v0_12 == 1) {
                    kotlin.ResultKt.throwOnFailure(p27);
                    v0_6 = p27;
                } else {
                    if (v0_12 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p27);
                    }
                }
            }
        } catch (Object v0_11) {
            v0_9 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_11));
        } catch (Object v0_10) {
            throw v0_10;
        } catch (Object v0_7) {
            v0_9 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_7));
        }
        return kotlin.Unit.INSTANCE;
    }
}
