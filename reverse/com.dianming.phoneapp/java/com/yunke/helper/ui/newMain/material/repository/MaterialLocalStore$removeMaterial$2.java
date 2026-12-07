package com.yunke.helper.ui.newMain.material.repository;
final class MaterialLocalStore$removeMaterial$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic String c;

    MaterialLocalStore$removeMaterial$2(String p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$removeMaterial$2(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$removeMaterial$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.a;
        try {
            if (v1_0 == null) {
                kotlin.ResultKt.throwOnFailure(p7);
                kotlin.Result v7_11 = this.b;
                String v1_3 = this.c;
                android.app.Application v4 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4, "mContext");
                String v3_1 = com.yunke.repository.db.AppDB.Companion.get(v4).getNewPhraseryDao();
                this.a = 1;
                if (v3_1.removeMaterial(v7_11, v1_3, this) != v0_0) {
                    kotlin.Result v7_6 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p7);
                }
            }
        } catch (kotlin.Result v7_8) {
            v7_6 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v7_8));
        } catch (kotlin.Result v7_7) {
            throw v7_7;
        } catch (kotlin.Result v7_4) {
            v7_6 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v7_4));
        }
        String v0_2 = this.c;
        String v1_1 = kotlin.Result.exceptionOrNull-impl(v7_6);
        if (v1_1 != null) {
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append("removeMaterial 失败 id=");
            v2_2.append(v0_2);
            v2_2.append("：");
            v2_2.append(v1_1);
            com.yunke.util.j.c("MaterialLocalStore", v2_2.toString());
        }
        return kotlin.Result.box-impl(v7_6);
    }
}
