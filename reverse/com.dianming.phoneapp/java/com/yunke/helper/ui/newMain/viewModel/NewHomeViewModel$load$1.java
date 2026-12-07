package com.yunke.helper.ui.newMain.viewModel;
final class NewHomeViewModel$load$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel b;

    NewHomeViewModel$load$1(com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel$load$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel$load$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p13)
    {
        kotlin.Unit v13_20;
        boolean v1_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.Result$Companion v0_1 = this.a;
        try {
            if (v0_1 == null) {
                kotlin.ResultKt.throwOnFailure(p13);
                kotlin.Unit v13_1 = com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel.a(this.b);
                this.a = 1;
                if (v13_1.o(this) != v1_0) {
                    kotlin.Unit v13_6 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    kotlin.Unit v13_11 = kotlin.Result.exceptionOrNull-impl(v13_6);
                    if (v13_11 != null) {
                        kotlin.Result$Companion v0_5 = new StringBuilder();
                        v0_5.append("快捷功能配置刷新失败，走旧 SP：");
                        v0_5.append(v13_11);
                        com.yunke.util.j.a("NewHomeViewModel", v0_5.toString());
                    }
                    kotlin.Unit v13_14 = com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel.a(this.b);
                    this.a = 2;
                    p13 = v13_14.i(this);
                    if (p13 != v1_0) {
                        v13_20 = kotlin.Result.constructor-impl(((java.util.Set) p13));
                    } else {
                        return v1_0;
                    }
                } else {
                    return v1_0;
                }
            } else {
                if (v0_1 == 1) {
                    kotlin.ResultKt.throwOnFailure(p13);
                } else {
                    if (v0_1 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p13);
                    }
                }
            }
        } catch (kotlin.Result$Companion v0_3) {
            v13_6 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_3));
        } catch (kotlin.Result$Companion v0_2) {
            throw v0_2;
        } catch (kotlin.Result$Companion v0_0) {
            v13_6 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_0));
        } catch (kotlin.Result$Companion v0_10) {
            v13_20 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_10));
        } catch (kotlin.Result$Companion v0_9) {
            throw v0_9;
        } catch (kotlin.Result$Companion v0_8) {
            v13_20 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_8));
        }
        kotlin.Result$Companion v0_11 = kotlin.collections.SetsKt.emptySet();
        if (kotlin.Result.isFailure-impl(v13_20)) {
            v13_20 = v0_11;
        }
        kotlin.Unit v13_25 = ((java.util.Set) v13_20);
        kotlin.Result$Companion v0_13 = com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel.e(this.b);
        do {
            boolean v1_3 = v0_13.getValue();
        } while(!v0_13.compareAndSet(v1_3, com.yunke.helper.ui.newMain.model.HomeHeaderUiState.i(((com.yunke.helper.ui.newMain.model.HomeHeaderUiState) v1_3), com.yunke.helper.ui.newMain.model.HomeCommonFunctionModelsKt.assembleCommonFunctions(v13_25, 6), 0, 0, 0, 0, 0, 0, 126, 0)));
        return kotlin.Unit.INSTANCE;
    }
}
