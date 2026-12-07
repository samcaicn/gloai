package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialLibraryViewModel$recordUse$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel b;
    final synthetic String c;
    final synthetic int d;

    MaterialLibraryViewModel$recordUse$1(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel p1, String p2, int p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$recordUse$1(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$recordUse$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_0 = this.a;
        try {
            if (v1_0 == 0) {
                kotlin.ResultKt.throwOnFailure(p6);
                int v1_2 = this.c;
                String v3_1 = this.d;
                kotlin.Unit v6_1 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.d(this.b);
                this.a = 1;
                if (v6_1.k(v1_2, v3_1, this) != v0_0) {
                    kotlin.Unit v6_7 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p6);
                }
            }
        } catch (kotlin.Unit v6_9) {
            v6_7 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_9));
        } catch (kotlin.Unit v6_8) {
            throw v6_8;
        } catch (kotlin.Unit v6_5) {
            v6_7 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_5));
        }
        String v0_2 = this.c;
        int v1_1 = this.d;
        kotlin.Unit v6_12 = kotlin.Result.exceptionOrNull-impl(v6_7);
        if (v6_12 != null) {
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append("使用记录上报失败 id=");
            v2_2.append(v0_2);
            v2_2.append(" useType=");
            v2_2.append(v1_1);
            v2_2.append("：");
            v2_2.append(v6_12);
            com.yunke.util.j.c("MaterialLibraryVM", v2_2.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
