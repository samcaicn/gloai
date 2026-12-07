package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialEditViewModel$initEditMode$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    Object b;
    int c;
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel d;
    final synthetic String e;

    MaterialEditViewModel$initEditMode$2(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.d = p1;
        this.e = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$initEditMode$2(this.d, this.e, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$initEditMode$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p27)
    {
        com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel v0_2;
        kotlin.Unit v5_2;
        com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel v0_1;
        String v2_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel v0_13 = this.c;
        try {
            if (v0_13 == null) {
                kotlin.ResultKt.throwOnFailure(p27);
                kotlinx.coroutines.flow.MutableStateFlow v8_2 = new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$initEditMode$2$1$1(this.d, this.e, 0);
                this.c = 1;
                v0_2 = kotlinx.coroutines.TimeoutKt.withTimeout(30000, v8_2, this);
                if (v0_2 != v2_0) {
                    com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel v0_11 = kotlin.Result.constructor-impl(((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) v0_2));
                    com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel v6_4 = this.d;
                    String v13 = this.e;
                    if (kotlin.Result.isSuccess-impl(v0_11)) {
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v7_7 = ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) v0_11);
                        kotlinx.coroutines.flow.MutableStateFlow v8_6 = v7_7.getMsgs();
                        boolean v9_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v8_6, 10));
                        kotlinx.coroutines.flow.MutableStateFlow v8_7 = v8_6.iterator();
                        while (v8_7.hasNext()) {
                            String v11_7 = ((com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity) v8_7.next());
                            v9_6.add(kotlin.TuplesKt.to(v11_7, com.yunke.helper.ui.newMain.material.model.MaterialUiModelsKt.toMsgUi(v11_7)));
                        }
                        kotlinx.coroutines.flow.MutableStateFlow v8_9 = new java.util.ArrayList();
                        String v11_11 = v9_6.iterator();
                        while (v11_11.hasNext()) {
                            Integer v12_6 = ((com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel) ((kotlin.Pair) v11_11.next()).getSecond());
                            if (v12_6 != null) {
                                v8_9.add(v12_6);
                            }
                        }
                        String v11_13 = new java.util.ArrayList();
                        boolean v9_7 = v9_6.iterator();
                        while (v9_7.hasNext()) {
                            Integer v12_2 = v9_7.next();
                            if (((kotlin.Pair) v12_2).getSecond() == null) {
                                v11_13.add(v12_2);
                            }
                        }
                        boolean v9_9 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v11_13, 10));
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v10_6 = v11_13.iterator();
                        while (v10_6.hasNext()) {
                            v9_9.add(((com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity) ((kotlin.Pair) v10_6.next()).getFirst()));
                        }
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.j(v6_4, v9_9);
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v10_7 = v7_7;
                        boolean v9_11 = v10_7.getMaterialTitle();
                        String v11_15 = kotlin.collections.CollectionsKt.joinToString$default(v10_7.getKeywords(), "\n", 0, 0, 0, 0, 0, 62, 0);
                        Integer v12_0 = v10_7.getGroupName();
                        if (v12_0 == null) {
                            v12_0 = "";
                        }
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v7_1 = new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState(v8_9, v9_11, v11_15, v12_0, v10_7.getGroupId(), v13, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32704, 0);
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.i(v6_4, new kotlin.Triple(v8_9, v7_1.F(), v7_1.u()));
                        kotlinx.coroutines.flow.MutableStateFlow v8_1 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.g(v6_4);
                        while (!v8_1.compareAndSet(v8_1.getValue(), v7_1)) {
                        }
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.h(v6_4, v13, v7_1);
                    }
                    com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel v6_0 = this.d;
                    com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v7_2 = kotlin.Result.exceptionOrNull-impl(v0_11);
                    if (v7_2 != null) {
                        kotlinx.coroutines.flow.MutableStateFlow v8_4 = new StringBuilder();
                        v8_4.append("素材详情拉取失败：");
                        v8_4.append(v7_2);
                        com.yunke.util.j.a("MaterialEditVM", v8_4.toString());
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v7_4 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.f(v6_0);
                        this.a = v0_11;
                        this.b = v6_0;
                        this.c = 2;
                        if (v7_4.send("素材加载失败", this) != v2_0) {
                            v5_2 = v0_11;
                            v0_1 = v6_0;
                            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel v0_4 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.e(v0_1);
                            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel v6_3 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            this.a = v5_2;
                            this.b = 0;
                            this.c = 3;
                            if (v0_4.send(v6_3, this) == v2_0) {
                                return v2_0;
                            }
                        }
                    }
                } else {
                    return v2_0;
                }
            } else {
                if (v0_13 == 1) {
                    kotlin.ResultKt.throwOnFailure(p27);
                    v0_2 = p27;
                } else {
                    if (v0_13 == 2) {
                        v0_1 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel) this.b);
                        v5_2 = this.a;
                        kotlin.ResultKt.throwOnFailure(p27);
                    } else {
                        if (v0_13 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(p27);
                        }
                    }
                }
            }
        } catch (com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel v0_14) {
            v0_11 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_14));
        } catch (com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel v0_12) {
            throw v0_12;
        } catch (com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel v0_9) {
            v0_11 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_9));
        }
        return kotlin.Unit.INSTANCE;
    }
}
