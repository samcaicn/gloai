package com.yunke.helper.ui.newMain.material.repository;
final class MaterialLocalStore$getMaterialsByIds$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic String c;
    final synthetic java.util.List d;

    MaterialLocalStore$getMaterialsByIds$2(String p1, java.util.List p2, kotlin.coroutines.Continuation p3)
    {
        this.c = p1;
        this.d = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$getMaterialsByIds$2(this.c, this.d, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$getMaterialsByIds$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        String v0_5;
        Object v8_2;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_1 = this.b;
        try {
            if (v1_1 == null) {
                kotlin.ResultKt.throwOnFailure(p8);
                Object v8_15 = this.c;
                Object v1_10 = this.d;
                Class v4_0 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "mContext");
                com.yunke.common.net.entity.phrasery.NewPhraseryEntity v3_1 = com.yunke.repository.db.AppDB.Companion.get(v4_0).getNewPhraseryDao();
                Class v4_3 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.US).format(new java.util.Date());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "now");
                this.a = v1_10;
                this.b = 1;
                p8 = v3_1.getAliveMaterialsByIds(v8_15, v1_10, v4_3, this);
                if (p8 != v0_0) {
                    v0_5 = v1_10;
                    String v2_4 = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(kotlin.collections.CollectionsKt.collectionSizeOrDefault(((Iterable) p8), 10)), 16));
                    Object v8_12 = ((Iterable) p8).iterator();
                    while (v8_12.hasNext()) {
                        Object v1_15 = v8_12.next();
                        v2_4.put(((com.yunke.repository.db.table.NewPhraseryMaterialModel) v1_15).getId(), v1_15);
                    }
                    Object v8_14 = new java.util.ArrayList();
                    String v0_8 = v0_5.iterator();
                    while (v0_8.hasNext()) {
                        Object v1_12 = ((com.yunke.repository.db.table.NewPhraseryMaterialModel) v2_4.get(((String) v0_8.next())));
                        com.yunke.common.net.entity.phrasery.NewPhraseryEntity v3_2 = 0;
                        if (v1_12 != null) {
                            Object v1_13 = v1_12.getPayload();
                            if (v1_13 != null) {
                                if (v1_13.length() <= 0) {
                                    v1_13 = 0;
                                } else {
                                }
                                if (v1_13 != null) {
                                    v3_2 = ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) com.yunke.util.GsonUtils.a.a(v1_13, com.yunke.common.net.entity.phrasery.NewPhraseryEntity));
                                }
                            }
                        }
                        if (v3_2 != null) {
                            v8_14.add(v3_2);
                        }
                    }
                    v8_2 = kotlin.Result.constructor-impl(v8_14);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_5 = ((java.util.List) this.a);
                    kotlin.ResultKt.throwOnFailure(p8);
                }
            }
        } catch (Object v8_4) {
            v8_2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v8_4));
        } catch (Object v8_3) {
            throw v8_3;
        } catch (Object v8_16) {
            v8_2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v8_16));
        }
        String v0_1 = this.d;
        Object v1_0 = kotlin.Result.exceptionOrNull-impl(v8_2);
        if (v1_0 != null) {
            Object v8_6 = v0_1.size();
            String v0_3 = new StringBuilder();
            v0_3.append("getMaterialsByIds 失败 count=");
            v0_3.append(v8_6);
            v0_3.append("：");
            v0_3.append(v1_0);
            com.yunke.util.j.c("MaterialLocalStore", v0_3.toString());
            v8_2 = kotlin.collections.CollectionsKt.emptyList();
        }
        return v8_2;
    }
}
