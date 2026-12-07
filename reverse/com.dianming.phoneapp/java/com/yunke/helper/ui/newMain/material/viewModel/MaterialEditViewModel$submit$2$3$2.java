package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialEditViewModel$submit$2$3$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel c;
    final synthetic String d;

    MaterialEditViewModel$submit$2$3$2(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.c = p1;
        this.d = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$submit$2$3$2(this.c, this.d, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$submit$2$3$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlin.Unit v8_3;
        kotlin.Unit v0_1;
        kotlin.Unit v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v1_0 = this.b;
        try {
            if (v1_0 == null) {
                kotlin.ResultKt.throwOnFailure(p8);
                com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$submit$2$3$2$1$1 v4_1 = new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$submit$2$3$2$1$1(this.c, this.d, 0);
                this.b = 1;
                p8 = kotlinx.coroutines.TimeoutKt.withTimeout(10000, v4_1, this);
                if (p8 != v0_0) {
                    v8_3 = kotlin.Result.constructor-impl(((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) p8));
                    if (kotlin.Result.isSuccess-impl(v8_3)) {
                        StringBuilder v1_3 = ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) v8_3);
                        this.a = v8_3;
                        this.b = 2;
                        if (com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore.a.c(v1_3, this) != v0_0) {
                            v0_1 = v8_3;
                            v8_3 = v0_1;
                        } else {
                            return v0_0;
                        }
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 == 1) {
                    kotlin.ResultKt.throwOnFailure(p8);
                } else {
                    if (v1_0 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_1 = this.a;
                        kotlin.ResultKt.throwOnFailure(p8);
                    }
                }
            }
        } catch (kotlin.Unit v8_5) {
            v8_3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v8_5));
        } catch (kotlin.Unit v8_4) {
            throw v8_4;
        } catch (kotlin.Unit v8_1) {
            v8_3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v8_1));
        }
        kotlin.Unit v0_3 = this.d;
        kotlin.Unit v8_10 = kotlin.Result.exceptionOrNull-impl(v8_3);
        if (v8_10 != null) {
            StringBuilder v1_6 = new StringBuilder();
            v1_6.append("本地写直通失败 id=");
            v1_6.append(v0_3);
            v1_6.append("：");
            v1_6.append(v8_10);
            com.yunke.util.j.c("MaterialEditVM", v1_6.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
