package com.yunke.helper.ui.newMain.material.repository;
final class MaterialLocalStore$removeMaterials$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    Object b;
    Object c;
    int d;
    final synthetic java.util.List e;
    final synthetic String f;

    MaterialLocalStore$removeMaterials$2(java.util.List p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.e = p1;
        this.f = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$removeMaterials$2(this.e, this.f, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$removeMaterials$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        java.util.Iterator v4_1;
        String v3_1;
        String v1_1;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.d;
        try {
            if (v1_0 == null) {
                kotlin.ResultKt.throwOnFailure(p7);
                kotlin.Result v7_14 = this.e;
                String v1_4 = this.f;
                java.util.Iterator v4_0 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "mContext");
                v3_1 = com.yunke.repository.db.AppDB.Companion.get(v4_0).getNewPhraseryDao();
                v4_1 = v1_4;
                v1_1 = v7_14.iterator();
                while (v1_1.hasNext()) {
                    kotlin.Result v7_8 = ((String) v1_1.next());
                    this.a = v4_1;
                    this.b = v3_1;
                    this.c = v1_1;
                    this.d = 1;
                    if (v3_1.removeMaterial(v4_1, v7_8, this) == v0_0) {
                        return v0_0;
                    }
                }
                kotlin.Result v7_6 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } else {
                if (v1_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v1_1 = ((java.util.Iterator) this.c);
                    v3_1 = ((com.yunke.repository.db.dao.NewPhraseryDao) this.b);
                    v4_1 = ((String) this.a);
                    kotlin.ResultKt.throwOnFailure(p7);
                }
            }
        } catch (kotlin.Result v7_13) {
            v7_6 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v7_13));
        } catch (kotlin.Result v7_12) {
            throw v7_12;
        } catch (kotlin.Result v7_10) {
            v7_6 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v7_10));
        }
        String v0_2 = this.e;
        String v1_3 = kotlin.Result.exceptionOrNull-impl(v7_6);
        if (v1_3 != null) {
            String v0_3 = v0_2.size();
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append("removeMaterials 失败 count=");
            v2_2.append(v0_3);
            v2_2.append("：");
            v2_2.append(v1_3);
            com.yunke.util.j.c("MaterialLocalStore", v2_2.toString());
        }
        return kotlin.Result.box-impl(v7_6);
    }
}
