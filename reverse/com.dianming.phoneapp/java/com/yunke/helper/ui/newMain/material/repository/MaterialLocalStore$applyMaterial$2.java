package com.yunke.helper.ui.newMain.material.repository;
final class MaterialLocalStore$applyMaterial$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    Object b;
    int c;
    final synthetic com.yunke.common.net.entity.phrasery.NewPhraseryEntity d;
    final synthetic String e;

    MaterialLocalStore$applyMaterial$2(com.yunke.common.net.entity.phrasery.NewPhraseryEntity p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.d = p1;
        this.e = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$applyMaterial$2(this.d, this.e, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$applyMaterial$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        String v0_5;
        String v1_3;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = this.c;
        try {
            if (v1_1 == null) {
                kotlin.ResultKt.throwOnFailure(p8);
                v1_3 = this.d;
                Object v8_1 = com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore.a(com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore.a, v1_3, this.e);
                String v5_4 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "mContext");
                String v4_6 = com.yunke.repository.db.AppDB.Companion.get(v5_4).getNewPhraseryDao();
                String v5_5 = v8_1.getMaterial();
                StringBuilder v6_4 = v8_1.getTexts();
                this.a = v1_3;
                this.b = v8_1;
                this.c = 1;
                StringBuilder v3_2 = v4_6.applyMaterialIfNewer(v5_5, v6_4, this);
                if (v3_2 != v0_0) {
                    v0_5 = v8_1;
                    p8 = v3_2;
                    Object v8_12 = ((Boolean) p8).booleanValue();
                    String v1_4 = v1_3.getId();
                    String v0_8 = v0_5.getTexts();
                    StringBuilder v3_5 = new java.util.LinkedHashMap();
                    String v0_9 = v0_8.iterator();
                    while (v0_9.hasNext()) {
                        String v4_2 = v0_9.next();
                        String v5_3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(((com.yunke.repository.db.table.NewPhraseryMatchTextModel) v4_2).getFieldType());
                        StringBuilder v6_0 = v3_5.get(v5_3);
                        if (v6_0 == null) {
                            v6_0 = new java.util.ArrayList();
                            v3_5.put(v5_3, v6_0);
                        }
                        ((java.util.List) v6_0).add(v4_2);
                    }
                    String v0_11 = new java.util.ArrayList(v3_5.size());
                    StringBuilder v3_7 = v3_5.entrySet().iterator();
                    while (v3_7.hasNext()) {
                        String v4_12 = ((java.util.Map$Entry) v3_7.next());
                        String v5_6 = v4_12.getKey();
                        String v4_15 = ((java.util.List) v4_12.getValue()).size();
                        StringBuilder v6_6 = new StringBuilder();
                        v6_6.append(v5_6);
                        v6_6.append(":");
                        v6_6.append(v4_15);
                        v0_11.add(v6_6.toString());
                    }
                    StringBuilder v3_9 = new StringBuilder();
                    v3_9.append("applyMaterial id=");
                    v3_9.append(v1_4);
                    v3_9.append(" applied=");
                    v3_9.append(v8_12);
                    v3_9.append(" texts=");
                    v3_9.append(v0_11);
                    com.yunke.util.j.c("MaterialLocalStore", v3_9.toString());
                    Object v8_4 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_5 = ((com.yunke.repository.db.dao.NewPhraseryApplyRow) this.b);
                    v1_3 = ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) this.a);
                    kotlin.ResultKt.throwOnFailure(p8);
                }
            }
        } catch (Object v8_6) {
            v8_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v8_6));
        } catch (Object v8_5) {
            throw v8_5;
        } catch (Object v8_2) {
            v8_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v8_2));
        }
        String v0_1 = this.d;
        String v1_0 = kotlin.Result.exceptionOrNull-impl(v8_4);
        if (v1_0 != null) {
            String v0_2 = v0_1.getId();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("applyMaterial 失败 id=");
            v3_1.append(v0_2);
            v3_1.append("：");
            v3_1.append(v1_0);
            com.yunke.util.j.c("MaterialLocalStore", v3_1.toString());
        }
        return kotlin.Result.box-impl(v8_4);
    }
}
