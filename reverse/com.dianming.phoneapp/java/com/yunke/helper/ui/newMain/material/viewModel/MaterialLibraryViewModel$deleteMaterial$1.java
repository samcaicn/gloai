package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialLibraryViewModel$deleteMaterial$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel c;
    final synthetic String d;

    MaterialLibraryViewModel$deleteMaterial$1(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.c = p1;
        this.d = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$deleteMaterial$1(this.c, this.d, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$deleteMaterial$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p26)
    {
        Object v0_9;
        int v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v0_12 = this.b;
        try {
            if (v0_12 == null) {
                kotlin.ResultKt.throwOnFailure(p26);
                StringBuilder v6_0 = this.d;
                Object v0_1 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.d(this.c);
                this.b = 1;
                if (v0_1.c(v6_0, this) != v2_2) {
                    v0_9 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore v5_2 = this.c;
                    StringBuilder v6_3 = this.d;
                    if (!kotlin.Result.isSuccess-impl(v0_9)) {
                        Object v4_5 = this.d;
                        com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore v5_6 = this.c;
                        StringBuilder v6_4 = kotlin.Result.exceptionOrNull-impl(v0_9);
                        if (v6_4 != null) {
                            boolean v7_1 = new StringBuilder();
                            v7_1.append("删除素材失败 id=");
                            v7_1.append(v4_5);
                            v7_1.append("：");
                            v7_1.append(v6_4);
                            com.yunke.util.j.a("MaterialLibraryVM", v7_1.toString());
                            Object v4_2 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.e(v5_6);
                            com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore v5_0 = v6_4.getMessage();
                            if (v5_0 == null) {
                                v5_0 = "请稍后重试";
                            }
                            StringBuilder v6_2 = new StringBuilder();
                            v6_2.append("删除失败，");
                            v6_2.append(v5_0);
                            com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore v5_1 = v6_2.toString();
                            this.a = v0_9;
                            this.b = 3;
                            if (v4_2.send(v5_1, this) == v2_2) {
                                return v2_2;
                            }
                        }
                    } else {
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.a(v5_2).setValue(kotlin.collections.SetsKt.plus(((java.util.Set) com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.a(v5_2).getValue()), v6_3));
                        com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore v5_3 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.f(v5_2);
                        do {
                            boolean v7_7 = v5_3.getValue();
                            com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState v8_6 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) v7_7);
                            if (kotlin.jvm.internal.Intrinsics.areEqual(v8_6.q(), v6_3)) {
                                v8_6 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(v8_6, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16351, 0);
                            }
                        } while(!v5_3.compareAndSet(v7_7, v8_6));
                        this.a = v0_9;
                        this.b = 2;
                        if (com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore.a.q(v6_3, this) != v2_2) {
                        }
                    }
                } else {
                    return v2_2;
                }
            } else {
                if (v0_12 == 1) {
                    kotlin.ResultKt.throwOnFailure(p26);
                } else {
                    if (v0_12 == 2) {
                        v0_9 = this.a;
                        kotlin.ResultKt.throwOnFailure(p26);
                    } else {
                        if (v0_12 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(p26);
                        }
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
        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.i(this.c, 0);
        return kotlin.Unit.INSTANCE;
    }
}
