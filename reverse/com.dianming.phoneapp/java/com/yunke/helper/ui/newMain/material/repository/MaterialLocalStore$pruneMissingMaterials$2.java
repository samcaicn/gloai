package com.yunke.helper.ui.newMain.material.repository;
final class MaterialLocalStore$pruneMissingMaterials$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    final synthetic java.util.Collection f;
    final synthetic String g;

    MaterialLocalStore$pruneMissingMaterials$2(java.util.Collection p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.f = p1;
        this.g = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$pruneMissingMaterials$2(this.f, this.g, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$pruneMissingMaterials$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        String v1_3;
        java.util.Iterator v3_5;
        java.util.List v4_1;
        Integer v10_1;
        com.yunke.repository.db.dao.NewPhraseryDao v5_3;
        java.util.Iterator v3_1;
        java.util.List v4_2;
        String v1_6;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_4 = this.e;
        try {
            if (v1_4 == null) {
                kotlin.ResultKt.throwOnFailure(p10);
                Integer v10_15 = this.f;
                v4_1 = this.g;
                com.yunke.repository.db.dao.NewPhraseryDao v5_0 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_0, "mContext");
                v1_3 = com.yunke.repository.db.AppDB.Companion.get(v5_0).getNewPhraseryDao();
                Integer v10_9 = kotlin.collections.CollectionsKt.toSet(v10_15);
                this.a = v4_1;
                this.b = v10_9;
                this.c = v1_3;
                this.e = 1;
                java.util.Iterator v3_0 = v1_3.getAllMaterialIds(v4_1, this);
                if (v3_0 != v0_0) {
                    v3_1 = v10_9;
                    p10 = v3_0;
                    com.yunke.repository.db.dao.NewPhraseryDao v5_2 = new java.util.ArrayList();
                    Integer v10_11 = ((Iterable) p10).iterator();
                    while (v10_11.hasNext()) {
                        Object v6_2 = v10_11.next();
                        if (!v3_1.contains(((String) v6_2))) {
                            v5_2.add(v6_2);
                        }
                    }
                    v4_2 = v1_3;
                    v1_6 = v5_2;
                    v5_3 = v4_1;
                    v3_5 = v5_2.iterator();
                    while (v3_5.hasNext()) {
                        Integer v10_20 = ((String) v3_5.next());
                        this.a = v5_3;
                        this.b = v4_2;
                        this.c = v3_5;
                        this.d = v1_6;
                        this.e = 2;
                        if (v4_2.removeMaterial(v5_3, v10_20, this) == v0_0) {
                            return v0_0;
                        }
                    }
                    v10_1 = kotlin.Result.constructor-impl(kotlin.coroutines.jvm.internal.Boxing.boxInt(v1_6.size()));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_4 == 1) {
                    v1_3 = ((com.yunke.repository.db.dao.NewPhraseryDao) this.c);
                    v3_1 = ((java.util.Set) this.b);
                    v4_1 = ((String) this.a);
                    kotlin.ResultKt.throwOnFailure(p10);
                } else {
                    if (v1_4 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v1_6 = ((java.util.List) this.d);
                        v3_5 = ((java.util.Iterator) this.c);
                        v4_2 = ((com.yunke.repository.db.dao.NewPhraseryDao) this.b);
                        v5_3 = ((String) this.a);
                        kotlin.ResultKt.throwOnFailure(p10);
                    }
                }
            }
        } catch (Integer v10_3) {
            v10_1 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v10_3));
        } catch (Integer v10_2) {
            throw v10_2;
        } catch (Integer v10_22) {
            v10_1 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v10_22));
        }
        String v0_1 = kotlin.Result.exceptionOrNull-impl(v10_1);
        if (v0_1 != null) {
            Integer v10_6 = new StringBuilder();
            v10_6.append("pruneMissingMaterials 失败：");
            v10_6.append(v0_1);
            com.yunke.util.j.c("MaterialLocalStore", v10_6.toString());
            v10_1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
        }
        return v10_1;
    }
}
