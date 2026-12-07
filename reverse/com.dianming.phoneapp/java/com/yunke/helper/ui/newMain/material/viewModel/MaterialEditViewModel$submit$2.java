package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialEditViewModel$submit$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    Object b;
    Object c;
    int d;
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel e;
    final synthetic java.util.List f;
    final synthetic java.util.List g;
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState h;
    final synthetic java.util.List i;

    MaterialEditViewModel$submit$2(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p1, java.util.List p2, java.util.List p3, com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState p4, java.util.List p5, kotlin.coroutines.Continuation p6)
    {
        this.e = p1;
        this.f = p2;
        this.g = p3;
        this.h = p4;
        this.i = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p8, kotlin.coroutines.Continuation p9)
    {
        return new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$submit$2(this.e, this.f, this.g, this.h, this.i, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$submit$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p32)
    {
        try {
            Object v8_6;
            Object v0_25;
            Object v0_31;
            String v9_0;
            Object v8_1;
            String v6_3;
            Object v0_12;
            Object v0_10;
            Object v0_2;
            String v2_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            String v3_0 = "请稍后重试";
            int v4_3 = "请求超时";
            switch (this.d) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(p32);
                    Object v0_34 = kotlinx.coroutines.Dispatchers.getIO();
                    Object v8_14 = new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$submit$2$missing$1(this.f, 0);
                    this.d = 1;
                    v0_31 = kotlinx.coroutines.BuildersKt.withContext(v0_34, v8_14, this);
                    if (v0_31 != v2_0) {
                        if (!((Boolean) v0_31).booleanValue()) {
                            Object v10_11 = new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$submit$2$finalMsgs$1$1(this.e, this.f, this.g, 0);
                            this.d = 2;
                            v0_25 = kotlinx.coroutines.TimeoutKt.withTimeout(60000, v10_11, this);
                            if (v0_25 != v2_0) {
                                Object v0_44 = kotlin.Result.constructor-impl(((java.util.List) v0_25));
                                Object v8_17 = this.e;
                                String v9_7 = kotlin.Result.exceptionOrNull-impl(v0_44);
                                if (v9_7 != null) {
                                    Object v0_50 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.g(v8_17);
                                    do {
                                        String v6_9 = v0_50.getValue();
                                    } while(!v0_50.compareAndSet(v6_9, com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v6_9), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32639, 0)));
                                    Object v0_1 = new StringBuilder();
                                    v0_1.append("素材文件上传失败：");
                                    v0_1.append(v9_7);
                                    com.yunke.util.j.a("MaterialEditVM", v0_1.toString());
                                    if (!(v9_7 instanceof kotlinx.coroutines.TimeoutCancellationException)) {
                                        Object v0_5 = v9_7.getMessage();
                                        if (v0_5 != null) {
                                            v3_0 = v0_5;
                                        }
                                    } else {
                                        v3_0 = "请求超时";
                                    }
                                    Object v0_6 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.f(v8_17);
                                    int v4_1 = new StringBuilder();
                                    v4_1.append("上传失败，");
                                    v4_1.append(v3_0);
                                    String v3_1 = v4_1.toString();
                                    this.d = 3;
                                    if (v0_6.send(v3_1, this) != v2_0) {
                                        return kotlin.Unit.INSTANCE;
                                    } else {
                                    }
                                } else {
                                    Object v10_1 = new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$submit$2$2$1(this.e, this.h, this.i, ((java.util.List) this), 0);
                                    this.d = 4;
                                    v0_12 = kotlinx.coroutines.TimeoutKt.withTimeout(30000, v10_1, this);
                                    if (v0_12 != v2_0) {
                                        Object v0_14 = kotlin.Result.constructor-impl(((String) v0_12));
                                        v9_0 = v0_14;
                                        Object v0_20 = this.e;
                                        if (!kotlin.Result.isSuccess-impl(v9_0)) {
                                            Object v0_24 = this.e;
                                            String v6_6 = kotlin.Result.exceptionOrNull-impl(v9_0);
                                            if (v6_6 != null) {
                                                Object v10_8 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.g(v0_24);
                                                do {
                                                    Object v8_7 = v10_8.getValue();
                                                } while(!v10_8.compareAndSet(v8_7, com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v8_7), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32639, 0)));
                                                Object v8_10 = new StringBuilder();
                                                v8_10.append("保存素材失败：");
                                                v8_10.append(v6_6);
                                                com.yunke.util.j.a("MaterialEditVM", v8_10.toString());
                                                if (!(v6_6 instanceof kotlinx.coroutines.TimeoutCancellationException)) {
                                                    v4_3 = v6_6.getMessage();
                                                    if (v4_3 != 0) {
                                                        v3_0 = v4_3;
                                                    }
                                                }
                                                Object v0_26 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.f(v0_24);
                                                int v4_5 = new StringBuilder();
                                                v4_5.append("保存失败，");
                                                v4_5.append(v3_0);
                                                String v3_2 = v4_5.toString();
                                                this.a = 0;
                                                this.d = 8;
                                                if (v0_26.send(v3_2, this) != v2_0) {
                                                    return kotlin.Unit.INSTANCE;
                                                } else {
                                                }
                                            } else {
                                                return kotlin.Unit.INSTANCE;
                                            }
                                        } else {
                                            Object v8_4 = ((String) v9_0);
                                            Object v10_2 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.g(v0_20);
                                            do {
                                                String v11_1 = v10_2.getValue();
                                            } while(!v10_2.compareAndSet(v11_1, com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v11_1), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32639, 0)));
                                            Object v10_3 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.f(v0_20);
                                            this.a = v9_0;
                                            this.b = v0_20;
                                            this.c = v8_4;
                                            this.d = 5;
                                            if (v10_3.send("保存成功", this) != v2_0) {
                                                v8_6 = v0_20;
                                                v0_10 = v8_4;
                                                Object v10_5 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.e(v8_6);
                                                String v6_4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                this.a = v9_0;
                                                this.b = v8_6;
                                                this.c = v0_10;
                                                this.d = 6;
                                                if (v10_5.send(v6_4, this) != v2_0) {
                                                    v6_3 = v8_6;
                                                    v8_1 = v9_0;
                                                    Object v10_7 = new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$submit$2$3$2(v6_3, v0_10, 0);
                                                    this.a = v8_1;
                                                    this.b = 0;
                                                    this.c = 0;
                                                    this.d = 7;
                                                    if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.NonCancellable.INSTANCE, v10_7, this) != v2_0) {
                                                        v0_2 = v8_1;
                                                        v9_0 = v0_2;
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                }
                            } else {
                            }
                        } else {
                            Object v0_32 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.g(this.e);
                            do {
                                String v2_1 = v0_32.getValue();
                            } while(!v0_32.compareAndSet(v2_1, com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v2_1), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32639, 0)));
                            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.f(this.e).trySend-JP2dKIU("素材文件已失效，请重新选择");
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                    }
                case 1:
                    kotlin.ResultKt.throwOnFailure(p32);
                    v0_31 = p32;
                    break;
                case 2:
                    kotlin.ResultKt.throwOnFailure(p32);
                    v0_25 = p32;
                    break;
                case 3:
                    kotlin.ResultKt.throwOnFailure(p32);
                    return kotlin.Unit.INSTANCE;
                case 4:
                    kotlin.ResultKt.throwOnFailure(p32);
                    v0_12 = p32;
                    break;
                case 5:
                    v0_10 = ((String) this.c);
                    v8_6 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel) this.b);
                    v9_0 = this.a;
                    kotlin.ResultKt.throwOnFailure(p32);
                    break;
                case 6:
                    v0_10 = ((String) this.c);
                    v6_3 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel) this.b);
                    v8_1 = this.a;
                    kotlin.ResultKt.throwOnFailure(p32);
                    break;
                case 7:
                    v0_2 = this.a;
                    kotlin.ResultKt.throwOnFailure(p32);
                    break;
                case 8:
                    kotlin.ResultKt.throwOnFailure(p32);
                    return kotlin.Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (Object v0_48) {
            v0_44 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_48));
        } catch (Object v0_47) {
            throw v0_47;
        } catch (Object v0_45) {
            v0_44 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_45));
        } catch (Object v0_18) {
            v0_14 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_18));
        } catch (Object v0_17) {
            throw v0_17;
        } catch (Object v0_15) {
            v0_14 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_15));
        }
        return v2_0;
    }
}
