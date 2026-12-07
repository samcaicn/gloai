package com.yunke.helper.ui.newMain.material.repository;
final class MaterialLocalStore$clearForUser$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;

    MaterialLocalStore$clearForUser$2(String p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$clearForUser$2(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$clearForUser$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_2 = this.a;
        try {
            if (v1_2 == null) {
                kotlin.ResultKt.throwOnFailure(p6);
                kotlin.Result v6_11 = this.b;
                String v3_1 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "mContext");
                String v1_1 = com.yunke.repository.db.AppDB.Companion.get(v3_1).getNewPhraseryDao();
                this.a = 1;
                if (v1_1.clearByUserId(v6_11, this) != v0_0) {
                    kotlin.Result v6_6 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p6);
                }
            }
        } catch (kotlin.Result v6_8) {
            v6_6 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_8));
        } catch (kotlin.Result v6_7) {
            throw v6_7;
        } catch (kotlin.Result v6_4) {
            v6_6 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_4));
        }
        String v0_2 = this.b;
        String v1_3 = kotlin.Result.exceptionOrNull-impl(v6_6);
        if (v1_3 != null) {
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append("clearForUser 失败 userId=");
            v2_2.append(v0_2);
            v2_2.append("：");
            v2_2.append(v1_3);
            com.yunke.util.j.c("MaterialLocalStore", v2_2.toString());
        }
        return kotlin.Result.box-impl(v6_6);
    }
}
