package com.yunke.helper.ui.newMain.material.repository;
final class MaterialLocalStore$matchMaterials$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic String c;

    MaterialLocalStore$matchMaterials$3(String p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$matchMaterials$3(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$matchMaterials$3) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        java.util.List v5_5;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Throwable v1_0 = this.a;
        try {
            if (v1_0 == null) {
                kotlin.ResultKt.throwOnFailure(p5);
                java.util.List v5_13 = this.b;
                Throwable v1_2 = this.c;
                this.a = 1;
                p5 = com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore.b(com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore.a, v5_13, v1_2, this);
                if (p5 != v0_0) {
                    v5_5 = kotlin.Result.constructor-impl(((java.util.List) p5));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p5);
                }
            }
        } catch (java.util.List v5_7) {
            v5_5 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v5_7));
        } catch (java.util.List v5_6) {
            throw v5_6;
        } catch (java.util.List v5_3) {
            v5_5 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v5_3));
        }
        String v0_2 = this.c;
        Throwable v1_1 = kotlin.Result.exceptionOrNull-impl(v5_5);
        if (v1_1 != null) {
            java.util.List v5_11 = new StringBuilder();
            v5_11.append("matchMaterials 失败 msg=");
            v5_11.append(v0_2);
            v5_11.append("：");
            v5_11.append(v1_1);
            com.yunke.util.j.c("MaterialLocalStore", v5_11.toString());
            v5_5 = kotlin.collections.CollectionsKt.emptyList();
        }
        return v5_5;
    }
}
