package com.yunke.helper.ui.newMain.material.repository;
public final class MaterialLocalStore {
    public static final com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore a = None;
    private static final String b = "MaterialLocalStore";
    private static final int c = 2;
    private static final int d = 5;
    private static final int e = 20;
    private static final int f = 1;
    private static final int g = 4;
    private static final long h = 2592000000;
    private static final int i = 4;
    private static final int j = 3;
    private static final int k = 2;
    private static final int l = 1;
    public static final int m;

    static MaterialLocalStore()
    {
        com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore.a = new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore();
        return;
    }

    private MaterialLocalStore()
    {
        return;
    }

    public static final synthetic com.yunke.repository.db.dao.NewPhraseryApplyRow a(com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore p0, com.yunke.common.net.entity.phrasery.NewPhraseryEntity p1, String p2)
    {
        return p0.e(p1, p2);
    }

    public static final synthetic Object b(com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore p0, String p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return p0.l(p1, p2, p3);
    }

    private final com.yunke.repository.db.dao.NewPhraseryApplyRow e(com.yunke.common.net.entity.phrasery.NewPhraseryEntity p16, String p17)
    {
        return new com.yunke.repository.db.dao.NewPhraseryApplyRow(new com.yunke.repository.db.table.NewPhraseryMaterialModel(p16.getId(), p17, p16.getMaterialTitle(), p16.getGroupId(), p16.getGroupName(), p16.getPhraseryType(), p16.getSupportMoments(), p16.getMaterialTimeEnabled(), p16.getMaterialStartTime(), p16.getMaterialEndTime(), com.yunke.util.GsonUtils.a.d(p16), p16.getUpdateTime()), this.h(p16, p17));
    }

    private final String g()
    {
        String v0_1 = com.yunke.login.l0.C().userId;
        if ((v0_1 == null) || (v0_1.length() == 0)) {
            com.yunke.util.j.c("MaterialLocalStore", "userId 为空，跳过本地库操作");
        }
        if ((v0_1 == null) || (v0_1.length() <= 0)) {
            return 0;
        } else {
            return v0_1;
        }
    }

    private final java.util.List h(com.yunke.common.net.entity.phrasery.NewPhraseryEntity p8, String p9)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v1_0 = kotlin.text.StringsKt.trim(p8.getMaterialTitle()).toString();
        if (v1_0.length() <= 0) {
            v1_0 = 0;
        }
        if (v1_0 != null) {
            v0_1.add(com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore.a.n(p9, p8.getId(), com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType.c, v1_0));
        }
        java.util.Iterator v1_3 = p8.getKeywords().iterator();
        while (v1_3.hasNext()) {
            com.yunke.repository.db.table.NewPhraseryMatchTextModel v2_12 = kotlin.text.StringsKt.trim(((String) v1_3.next())).toString();
            if (v2_12.length() <= 0) {
                v2_12 = 0;
            }
            if (v2_12 != null) {
                v0_1.add(com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore.a.n(p9, p8.getId(), com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType.d, v2_12));
            }
        }
        java.util.Iterator v1_6 = p8.getMsgs().iterator();
        while (v1_6.hasNext()) {
            com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore v4_1 = com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore.a;
            com.yunke.repository.db.table.NewPhraseryMatchTextModel v2_5 = v4_1.i(((com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity) v1_6.next()));
            if (v2_5 != null) {
                com.yunke.repository.db.table.NewPhraseryMatchTextModel v2_7 = kotlin.text.StringsKt.trim(v2_5).toString();
                if (v2_7.length() <= 0) {
                    v2_7 = 0;
                }
                if (v2_7 != null) {
                    v0_1.add(v4_1.n(p9, p8.getId(), com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType.e, v2_7));
                }
            }
        }
        return v0_1;
    }

    private final String i(com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity p3)
    {
        int v0 = p3.getType();
        if (v0 == 1) {
            return p3.getContent();
        } else {
            if (v0 == 4) {
                return p3.getTitle();
            } else {
                return 0;
            }
        }
    }

    private final int k(int p5, String p6, String p7)
    {
        if (p5 != com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType.e.b()) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p6, p7)) {
                if (!kotlin.text.StringsKt.contains$default(p6, p7, 0, 2, 0)) {
                    if (!kotlin.text.StringsKt.contains$default(p7, p6, 0, 2, 0)) {
                        return 1;
                    } else {
                        return 2;
                    }
                } else {
                    return 3;
                }
            } else {
                return 4;
            }
        } else {
            return 1;
        }
    }

    private final Object l(String p30, String p31, kotlin.coroutines.Continuation p32)
    {
        int v3_3;
        java.util.List v1_0 = p30;
        java.util.LinkedHashMap v2_0 = p31;
        if (!(p32 instanceof com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$matchInternal$1)) {
            v3_3 = new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$matchInternal$1(this, p32);
        } else {
            v3_3 = ((com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$matchInternal$1) p32);
            java.util.LinkedHashMap v4_11 = ((com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$matchInternal$1) p32).h;
            if ((v4_11 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$matchInternal$1) p32).h = (v4_11 - -2147483648);
            }
        }
        int v3_0;
        java.util.LinkedHashMap v2_5;
        java.util.LinkedHashMap v4_1;
        Object v0_0;
        java.util.LinkedHashMap v2_1;
        java.util.List v1_2;
        int v3_27;
        int v3_19;
        java.util.List v1_8;
        com.yunke.repository.entity.NewPhraseryMatchRaw v15_0;
        java.util.LinkedHashMap v4_9;
        java.util.List v1_10;
        java.util.List v1_1;
        com.yunke.repository.db.table.NewPhraseryMaterialModel v5_0 = v3_3;
        Object v0_6 = v5_0.f;
        com.yunke.helper.ui.newMain.material.model.MaterialMatchResultUiModel v7_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v3_5 = v5_0.h;
        int v12_0 = 10;
        if (v3_5 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_6);
            int v3_7 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_7, "mContext");
            Object v0_24 = com.yunke.repository.db.AppDB.Companion.get(v3_7).getNewPhraseryDao();
            int v3_24 = kotlin.collections.CollectionsKt.listOf(new Integer[] {kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType.c.b()), kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType.d.b())}));
            v15_0 = 0;
            if (p31.codePointCount(0, p31.length()) == 1) {
                v15_0 = 1;
            }
            if (v15_0 == null) {
                v5_0.a = p30;
                v5_0.b = p31;
                v5_0.c = v0_24;
                v5_0.e = v15_0;
                v5_0.h = 2;
                int v3_25 = v0_24.queryLayerHits(p30, p31, v3_24, 2, v5_0);
                if (v3_25 != v7_0) {
                    v4_1 = p30;
                    v2_1 = v0_24;
                    v0_6 = v3_25;
                    v1_1 = v15_0;
                    v3_0 = p31;
                    v0_0 = ((java.util.List) v0_6);
                    v15_0 = v1_1;
                    v1_2 = v0_0;
                    if (v15_0 != null) {
                        Object v0_9 = new java.util.LinkedHashMap();
                        java.util.List v1_4 = v1_2.iterator();
                        while (v1_4.hasNext()) {
                            java.util.List v9_20 = v1_4.next();
                            String v11_8 = ((com.yunke.repository.entity.NewPhraseryMatchRaw) v9_20).getMaterialId();
                            String v13_12 = v0_9.get(v11_8);
                            if (v13_12 == null) {
                                v13_12 = new java.util.ArrayList();
                                v0_9.put(v11_8, v13_12);
                            }
                            ((java.util.List) v13_12).add(v9_20);
                        }
                        java.util.List v1_6 = new java.util.ArrayList(v0_9.size());
                        Object v0_11 = v0_9.entrySet().iterator();
                        while (v0_11.hasNext()) {
                            java.util.List v9_15 = ((java.util.Map$Entry) v0_11.next());
                            String v11_5 = ((String) v9_15.getKey());
                            java.util.List v9_17 = ((java.util.List) v9_15.getValue());
                            String v13_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v9_17, v12_0));
                            int v14_3 = v9_17.iterator();
                            while (v14_3.hasNext()) {
                                com.yunke.repository.entity.NewPhraseryMatchRaw v15_6 = ((com.yunke.repository.entity.NewPhraseryMatchRaw) v14_3.next());
                                v13_3.add(kotlin.TuplesKt.to(v15_6, kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore.a.k(v15_6.getFieldType(), v15_6.getText(), v3_0))));
                                int v10 = 5;
                            }
                            int v8_8 = v13_3.iterator();
                            if (!v8_8.hasNext()) {
                                throw new java.util.NoSuchElementException();
                            } else {
                                int v10_3 = v8_8.next();
                                if (v8_8.hasNext()) {
                                    int v12_6 = ((Number) ((kotlin.Pair) v10_3).getSecond()).intValue();
                                    do {
                                        String v13_5 = v8_8.next();
                                        int v14_8 = ((Number) ((kotlin.Pair) v13_5).getSecond()).intValue();
                                        if (v12_6 < v14_8) {
                                            v10_3 = v13_5;
                                            v12_6 = v14_8;
                                        }
                                    } while(v8_8.hasNext());
                                }
                                int v10_4 = ((kotlin.Pair) v10_3);
                                int v8_11 = ((Number) v10_4.getSecond()).intValue();
                                int v10_8 = com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType.b.a(((com.yunke.repository.entity.NewPhraseryMatchRaw) v10_4.getFirst()).getFieldType());
                                if (v10_8 == 0) {
                                    v10_8 = com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType.e;
                                }
                                int v12_9 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v9_17, 10));
                                java.util.List v9_18 = v9_17.iterator();
                                while (v9_18.hasNext()) {
                                    v12_9.add(((com.yunke.repository.entity.NewPhraseryMatchRaw) v9_18.next()).getText());
                                }
                                v1_6.add(kotlin.TuplesKt.to(v11_5, new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$matchInternal$Aggregate(v8_11, v10_8, kotlin.collections.CollectionsKt.distinct(v12_9))));
                                v10 = 5;
                                v12_0 = 10;
                            }
                        }
                        if (!v1_6.isEmpty()) {
                            v1_8 = kotlin.collections.CollectionsKt.take(kotlin.collections.CollectionsKt.sortedWith(v1_6, new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$matchInternal$$inlined$thenBy$1(new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$matchInternal$$inlined$compareByDescending$1())), 20);
                            Object v0_18 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_8, 10));
                            int v8_3 = v1_8.iterator();
                            while (v8_3.hasNext()) {
                                v0_18.add(((String) ((kotlin.Pair) v8_3.next()).getFirst()));
                            }
                            int v8_6 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.US).format(new java.util.Date());
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_6, "now");
                            v5_0.a = v4_1;
                            v5_0.b = v3_0;
                            v5_0.c = v2_1;
                            v5_0.d = v1_8;
                            v5_0.h = 4;
                            v0_6 = v2_1.getAliveMaterialsByIds(v4_1, v0_18, v8_6, v5_0);
                            if (v0_6 != v7_0) {
                                int v23 = v3_0;
                                String v19 = v4_1;
                                Object v0_25 = ((Iterable) v0_6);
                                v4_9 = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_25, 10)), 16));
                                Object v0_26 = v0_25.iterator();
                                while (v0_26.hasNext()) {
                                    int v3_21 = v0_26.next();
                                    v4_9.put(((com.yunke.repository.db.table.NewPhraseryMaterialModel) v3_21).getId(), v3_21);
                                }
                                v1_10 = kotlin.collections.CollectionsKt.sortedWith(v1_8, new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$matchInternal$$inlined$thenBy$3(new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$matchInternal$$inlined$thenBy$2(new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$matchInternal$$inlined$compareByDescending$2(), v4_9)));
                                long v24 = System.currentTimeMillis();
                                Object v0_32 = new java.util.ArrayList();
                                int v3_17 = v1_10.iterator();
                                while (v3_17.hasNext()) {
                                    int v8_26;
                                    int v8_20 = ((kotlin.Pair) v3_17.next());
                                    java.util.List v9_22 = ((String) v8_20.component1());
                                    int v8_22 = ((com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$matchInternal$Aggregate) v8_20.component2());
                                    if (((com.yunke.repository.db.table.NewPhraseryMaterialModel) v4_9.get(v9_22)) != null) {
                                        int v21 = v8_22.f().b();
                                        int v8_25 = ((String) kotlin.collections.CollectionsKt.firstOrNull(v8_22.h()));
                                        if (v8_25 == 0) {
                                            v8_25 = "";
                                        }
                                        v8_26 = new com.yunke.repository.db.table.NewPhraseryHitLogModel(0, v19, v9_22, v21, v8_25, v23, v24, 1, 0);
                                    } else {
                                        v8_26 = 0;
                                    }
                                    if (v8_26 != 0) {
                                        v0_32.add(v8_26);
                                    }
                                }
                                if (v0_32.isEmpty()) {
                                    v3_19 = 0;
                                } else {
                                    v5_0.a = v4_9;
                                    v5_0.b = v1_10;
                                    v3_19 = 0;
                                    v5_0.c = 0;
                                    v5_0.d = 0;
                                    v5_0.h = 5;
                                    if (v2_1.insertHitLogs(v0_32, v5_0) != v7_0) {
                                        v2_5 = v4_9;
                                        v4_9 = v2_5;
                                    } else {
                                        return v7_0;
                                    }
                                }
                            }
                        } else {
                            return kotlin.collections.CollectionsKt.emptyList();
                        }
                    } else {
                        Object v0_2 = new java.util.LinkedHashMap();
                        String v13_0 = v1_2.iterator();
                        while (v13_0.hasNext()) {
                            int v14_1 = v13_0.next();
                            com.yunke.repository.entity.NewPhraseryMatchRaw v15_3 = ((com.yunke.repository.entity.NewPhraseryMatchRaw) v14_1).getMaterialId();
                            java.util.ArrayList v16 = v0_2.get(v15_3);
                            if (v16 == null) {
                                String v11_1 = new java.util.ArrayList();
                                v0_2.put(v15_3, v11_1);
                                v16 = v11_1;
                            }
                            ((java.util.List) v16).add(v14_1);
                        }
                        if (v0_2.size() >= 5) {
                        } else {
                            Object v0_5 = com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType.e.b();
                            v5_0.a = v4_1;
                            v5_0.b = v3_0;
                            v5_0.c = v2_1;
                            v5_0.d = v1_2;
                            v5_0.h = 3;
                            v0_6 = v2_1.queryContentHits(v4_1, v3_0, v0_5, v5_0);
                            if (v0_6 != v7_0) {
                                v1_2 = kotlin.collections.CollectionsKt.plus(v1_2, ((Iterable) v0_6));
                            }
                        }
                    }
                }
            } else {
                v5_0.a = p30;
                v5_0.b = p31;
                v5_0.c = v0_24;
                v5_0.e = v15_0;
                v5_0.h = 1;
                int v3_26 = v0_24.queryExactHits(p30, p31, v5_0);
                if (v3_26 != v7_0) {
                    v3_27 = v0_24;
                    v0_6 = v3_26;
                    v0_0 = ((java.util.List) v0_6);
                    v3_0 = v2_0;
                    v2_1 = v3_27;
                    v4_1 = v1_0;
                }
            }
        } else {
            if (v3_5 == 1) {
                java.util.List v1_14 = v5_0.e;
                java.util.LinkedHashMap v2_13 = ((com.yunke.repository.db.dao.NewPhraseryDao) v5_0.c);
                int v3_29 = ((String) v5_0.b);
                java.util.LinkedHashMap v4_13 = ((String) v5_0.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
                v3_27 = v2_13;
                v2_0 = v3_29;
                v15_0 = v1_14;
                v1_0 = v4_13;
            } else {
                if (v3_5 == 2) {
                    v1_1 = v5_0.e;
                    v2_1 = ((com.yunke.repository.db.dao.NewPhraseryDao) v5_0.c);
                    v3_0 = ((String) v5_0.b);
                    v4_1 = ((String) v5_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_6);
                } else {
                    if (v3_5 == 3) {
                        v1_2 = ((java.util.Collection) v5_0.d);
                        v2_1 = ((com.yunke.repository.db.dao.NewPhraseryDao) v5_0.c);
                        v3_0 = ((String) v5_0.b);
                        v4_1 = ((String) v5_0.a);
                        kotlin.ResultKt.throwOnFailure(v0_6);
                    } else {
                        if (v3_5 == 4) {
                            v1_8 = ((java.util.List) v5_0.d);
                            v2_1 = ((com.yunke.repository.db.dao.NewPhraseryDao) v5_0.c);
                            v3_0 = ((String) v5_0.b);
                            v4_1 = ((String) v5_0.a);
                            kotlin.ResultKt.throwOnFailure(v0_6);
                        } else {
                            if (v3_5 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v1_10 = ((java.util.List) v5_0.b);
                                v2_5 = ((java.util.Map) v5_0.a);
                                kotlin.ResultKt.throwOnFailure(v0_6);
                                v3_19 = 0;
                            }
                        }
                    }
                }
            }
        }
        Object v0_37 = new java.util.ArrayList();
        java.util.List v1_13 = v1_10.iterator();
        while (v1_13.hasNext()) {
            com.yunke.helper.ui.newMain.material.model.MaterialMatchResultUiModel v7_2;
            java.util.LinkedHashMap v2_9 = ((kotlin.Pair) v1_13.next());
            int v8_31 = ((String) v2_9.component1());
            java.util.LinkedHashMap v2_11 = ((com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$matchInternal$Aggregate) v2_9.component2());
            com.yunke.repository.db.table.NewPhraseryMaterialModel v5_3 = ((com.yunke.repository.db.table.NewPhraseryMaterialModel) v4_9.get(v8_31));
            if (v5_3 != null) {
                v7_2 = new com.yunke.helper.ui.newMain.material.model.MaterialMatchResultUiModel(v8_31, v5_3.getTitle(), v5_3.getGroupId(), v5_3.getGroupName(), v2_11.g(), v2_11.f(), v2_11.h());
            } else {
                v7_2 = v3_19;
            }
            if (v7_2 != null) {
                v0_37.add(v7_2);
            }
        }
        return v0_37;
    }

    private final com.yunke.repository.db.table.NewPhraseryMatchTextModel n(String p9, String p10, com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType p11, String p12)
    {
        return new com.yunke.repository.db.table.NewPhraseryMatchTextModel(0, p9, p10, p11.b(), p12, 1, 0);
    }

    public final Object c(com.yunke.common.net.entity.phrasery.NewPhraseryEntity p5, kotlin.coroutines.Continuation p6)
    {
        String v0 = this.g();
        if (v0 != null) {
            kotlin.Unit v5_3 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$applyMaterial$2(p5, v0, 0), p6);
            if (v5_3 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return kotlin.Unit.INSTANCE;
            } else {
                return v5_3;
            }
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    public final Object d(String p4, java.util.List p5, kotlin.coroutines.Continuation p6)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$applyMaterials$2(p5, p4, 0), p6);
    }

    public final Object f(String p4, kotlin.coroutines.Continuation p5)
    {
        kotlin.Unit v4_2 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$clearForUser$2(p4, 0), p5);
        if (v4_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_2;
        }
    }

    public final Object j(java.util.List p5, kotlin.coroutines.Continuation p6)
    {
        if (!p5.isEmpty()) {
            String v0_1 = this.g();
            if (v0_1 != null) {
                return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$getMaterialsByIds$2(v0_1, p5, 0), p6);
            } else {
                return kotlin.collections.CollectionsKt.emptyList();
            }
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    public final Object m(String p5, kotlin.coroutines.Continuation p6)
    {
        Object v5_3 = kotlin.text.StringsKt.trim(p5).toString();
        if (v5_3.length() != 0) {
            int v0_0 = 0;
            while (v0_0 < v5_3.length()) {
                kotlinx.coroutines.CoroutineDispatcher v1_0 = v5_3.charAt(v0_0);
                if ((!Character.isLetterOrDigit(v1_0)) && (v1_0 <= 11904)) {
                    v0_0++;
                } else {
                    int v0_1 = this.g();
                    if (v0_1 != 0) {
                        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$matchMaterials$3(v0_1, v5_3, 0), p6);
                    } else {
                        return kotlin.collections.CollectionsKt.emptyList();
                    }
                }
            }
        }
        return kotlin.collections.CollectionsKt.emptyList();
    }

    public final Object o(kotlin.coroutines.Continuation p5)
    {
        Object v0_0 = this.g();
        if (v0_0 != null) {
            kotlin.Unit v5_3 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$pruneHitLogs$2(v0_0, 0), p5);
            if (v5_3 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return kotlin.Unit.INSTANCE;
            } else {
                return v5_3;
            }
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    public final Object p(String p4, java.util.Collection p5, kotlin.coroutines.Continuation p6)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$pruneMissingMaterials$2(p5, p4, 0), p6);
    }

    public final Object q(String p5, kotlin.coroutines.Continuation p6)
    {
        String v0 = this.g();
        if (v0 != null) {
            kotlin.Unit v5_3 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$removeMaterial$2(v0, p5, 0), p6);
            if (v5_3 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return kotlin.Unit.INSTANCE;
            } else {
                return v5_3;
            }
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    public final Object r(String p4, java.util.List p5, kotlin.coroutines.Continuation p6)
    {
        kotlin.Unit v4_2 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$removeMaterials$2(p5, p4, 0), p6);
        if (v4_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_2;
        }
    }
}
