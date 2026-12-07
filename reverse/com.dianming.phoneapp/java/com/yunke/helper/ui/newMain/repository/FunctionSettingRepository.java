package com.yunke.helper.ui.newMain.repository;
public final class FunctionSettingRepository {
    public static final com.yunke.helper.ui.newMain.repository.FunctionSettingRepository$Companion a = None;
    public static final int b = 0;
    private static volatile java.util.Map c = None;
    private static final int d = 1;

    static FunctionSettingRepository()
    {
        com.yunke.helper.ui.newMain.repository.FunctionSettingRepository.a = new com.yunke.helper.ui.newMain.repository.FunctionSettingRepository$Companion(0);
        com.yunke.helper.ui.newMain.repository.FunctionSettingRepository.c = kotlin.collections.MapsKt.emptyMap();
        return;
    }

    public FunctionSettingRepository()
    {
        return;
    }

    public static final synthetic java.util.List a(com.yunke.helper.ui.newMain.repository.FunctionSettingRepository p0, java.util.List p1)
    {
        return p0.g(p1);
    }

    public static final synthetic java.util.List b(com.yunke.helper.ui.newMain.repository.FunctionSettingRepository p0, java.util.List p1)
    {
        return p0.j(p1);
    }

    public static final synthetic java.util.List c(com.yunke.helper.ui.newMain.repository.FunctionSettingRepository p0, String p1)
    {
        return p0.l(p1);
    }

    public static final synthetic void d(com.yunke.helper.ui.newMain.repository.FunctionSettingRepository p0, java.util.List p1)
    {
        p0.m(p1);
        return;
    }

    public static final synthetic Object e(com.yunke.helper.ui.newMain.repository.FunctionSettingRepository p0, kotlin.coroutines.Continuation p1)
    {
        return p0.n(p1);
    }

    public static final synthetic java.util.List f(com.yunke.helper.ui.newMain.repository.FunctionSettingRepository p0, java.util.List p1)
    {
        return p0.q(p1);
    }

    private final java.util.List g(java.util.List p10)
    {
        java.util.List v0_2 = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"141"}));
        if (kotlin.jvm.internal.Intrinsics.areEqual("工具箱", com.blankj.utilcode.util.h.l())) {
            v0_2.add("94");
        }
        java.util.ArrayList v1_2 = new java.util.ArrayList();
        java.util.Iterator v10_1 = p10.iterator();
        while (v10_1.hasNext()) {
            com.yunke.repository.model.FunctionGroup v3_1 = ((com.yunke.repository.model.FunctionGroup) v10_1.next());
            int v2_2 = v3_1.getFunctions();
            int v4_1 = new java.util.ArrayList();
            int v2_3 = v2_2.iterator();
            while (v2_3.hasNext()) {
                int v5_2 = v2_3.next();
                boolean v6_2 = ((com.yunke.repository.model.HomeFunctionItem) v5_2);
                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v6_2.getValue(), "0")) && (!v0_2.contains(v6_2.getId()))) {
                    v4_1.add(v5_2);
                }
            }
            int v2_5;
            boolean v6_0 = kotlin.collections.CollectionsKt.toMutableList(v4_1);
            if (v6_0.isEmpty()) {
                v2_5 = 0;
            } else {
                v2_5 = com.yunke.repository.model.FunctionGroup.copy$default(v3_1, 0, 0, v6_0, 3, 0);
            }
            if (v2_5 != 0) {
                v1_2.add(v2_5);
            }
        }
        return v1_2;
    }

    private final java.util.List j(java.util.List p41)
    {
        int v1_0 = 10;
        java.util.NoSuchElementException v0_5 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p41, 10));
        java.util.Iterator v2_1 = p41.iterator();
        while (v2_1.hasNext()) {
            com.yunke.repository.model.FunctionGroup v4_1 = ((com.yunke.repository.model.FunctionGroup) v2_1.next());
            java.util.ArrayList v3_2 = kotlin.collections.CollectionsKt.toMutableList(v4_1.getFunctions());
            java.util.ArrayList v7_1 = new java.util.ArrayList();
            int v5_1 = new java.util.LinkedHashSet();
            int v6_2 = com.yunke.helper.utils.FunctionConfigHelper.a.d().iterator();
            while (v6_2.hasNext()) {
                String v8_19 = ((com.yunke.helper.utils.FunctionConfigHelper$IntegrationConfig) v6_2.next());
                Object v9_24 = new java.util.ArrayList();
                int v10_21 = v3_2.iterator();
                while (v10_21.hasNext()) {
                    com.yunke.repository.model.HomeFunctionItem v11_5 = kotlin.text.StringsKt.toIntOrNull(((com.yunke.repository.model.HomeFunctionItem) v10_21.next()).getId());
                    if (v11_5 != null) {
                        v9_24.add(v11_5);
                    }
                }
                int v10_0 = v8_19.m();
                com.yunke.repository.model.HomeFunctionItem v11_1 = new java.util.ArrayList();
                int v10_1 = v10_0.iterator();
                while (v10_1.hasNext()) {
                    int v12_11 = v10_1.next();
                    if (v9_24.contains(Integer.valueOf(((Number) v12_11).intValue()))) {
                        v11_1.add(v12_11);
                    }
                }
                if (!v11_1.isEmpty()) {
                    Object v9_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v11_1, v1_0));
                    int v10_3 = v11_1.iterator();
                    boolean v13_0 = 0;
                    while (v10_3.hasNext()) {
                        int v14_1 = v10_3.next();
                        int v16_0 = (v13_0 + 1);
                        if (v13_0) {
                            kotlin.collections.CollectionsKt.throwIndexOverflow();
                        }
                        Integer v15_3;
                        com.yunke.repository.model.TabItem v18_1 = ((com.yunke.repository.model.TabItem) v8_19.l().get(Integer.valueOf(((Number) v14_1).intValue())));
                        if (v18_1 == null) {
                            v15_3 = 0;
                        } else {
                            String v20_0;
                            int v14_6 = v11_1.size();
                            Integer v15_4 = "left";
                            if (v14_6 == 1) {
                                v20_0 = v15_4;
                            } else {
                                if (v14_6 == 2) {
                                    if (!v13_0) {
                                    }
                                } else {
                                    if (v14_6 == 3) {
                                        if (!v13_0) {
                                        } else {
                                            if (v13_0 != 1) {
                                                v15_4 = "right";
                                            }
                                        }
                                    } else {
                                        v15_4 = v18_1.getType();
                                    }
                                }
                                v20_0 = "center";
                            }
                            v15_3 = com.yunke.repository.model.TabItem.copy$default(v18_1, 0, v20_0, 0, 0, 0, 0, 0, 125, 0);
                        }
                        v9_2.add(v15_3);
                        v13_0 = v16_0;
                    }
                    java.util.List v29 = kotlin.collections.CollectionsKt.filterNotNull(v9_2);
                    String v30 = v8_19.k();
                    int v31 = v8_19.j();
                    int v32 = v8_19.n();
                    int v1_2 = v8_19.i().getName();
                    String v8_0 = v3_2.iterator();
                    while (v8_0.hasNext()) {
                        Object v9_5 = ((com.yunke.repository.model.HomeFunctionItem) v8_0.next());
                        if (kotlin.collections.CollectionsKt.contains(v11_1, kotlin.text.StringsKt.toIntOrNull(v9_5.getId()))) {
                            String v34 = v9_5.getId();
                            String v8_1 = v3_2.iterator();
                            while (v8_1.hasNext()) {
                                Object v9_8 = ((com.yunke.repository.model.HomeFunctionItem) v8_1.next());
                                if (kotlin.collections.CollectionsKt.contains(v11_1, kotlin.text.StringsKt.toIntOrNull(v9_8.getId()))) {
                                    int v35;
                                    String v39 = v9_8.getValue();
                                    if ((v3_2 == null) || (!v3_2.isEmpty())) {
                                        String v8_3 = v3_2.iterator();
                                        while (v8_3.hasNext()) {
                                            Object v9_11 = ((com.yunke.repository.model.HomeFunctionItem) v8_3.next());
                                            if ((kotlin.collections.CollectionsKt.contains(v11_1, kotlin.text.StringsKt.toIntOrNull(v9_11.getId()))) && (v9_11.isCheckVip())) {
                                                v35 = 1;
                                            }
                                        }
                                        v35 = 0;
                                    }
                                    if ((v3_2 == null) || (!v3_2.isEmpty())) {
                                        String v8_5 = v3_2.iterator();
                                        while (v8_5.hasNext()) {
                                            Object v9_15 = ((com.yunke.repository.model.HomeFunctionItem) v8_5.next());
                                            if ((kotlin.collections.CollectionsKt.contains(v11_1, kotlin.text.StringsKt.toIntOrNull(v9_15.getId()))) && (v9_15.isCheckSVip())) {
                                                int v36 = 1;
                                            }
                                        }
                                        v36 = 0;
                                    }
                                    String v8_7 = new java.util.ArrayList();
                                    Object v9_17 = v3_2.iterator();
                                    while (v9_17.hasNext()) {
                                        int v10_19 = v9_17.next();
                                        if (kotlin.collections.CollectionsKt.contains(v11_1, kotlin.text.StringsKt.toIntOrNull(((com.yunke.repository.model.HomeFunctionItem) v10_19).getId()))) {
                                            v8_7.add(v10_19);
                                        }
                                    }
                                    Object v9_19 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v8_7, 10));
                                    String v8_8 = v8_7.iterator();
                                    while (v8_8.hasNext()) {
                                        v9_19.add(Integer.valueOf(((com.yunke.repository.model.HomeFunctionItem) v8_8.next()).isCheckQY()));
                                    }
                                    String v8_9 = v9_19.iterator();
                                    do {
                                        Integer v15_0;
                                        int v10_14 = -1;
                                        if (!v8_9.hasNext()) {
                                            v15_0 = 0;
                                        } else {
                                            Object v9_21 = v8_9.next();
                                        }
                                        Integer v15_1 = ((Integer) v15_0);
                                        if (v15_1 != null) {
                                            v10_14 = v15_1.intValue();
                                        }
                                        int v37 = v10_14;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "name");
                                        v7_1.add(new com.yunke.repository.model.HomeFunctionItem(v29, v30, v31, v32, v1_2, v34, v35, v36, v37, 1, v39));
                                        v5_1.addAll(v11_1);
                                        v1_0 = 10;
                                    } while(((Number) v9_21).intValue() == -1);
                                    v15_0 = v9_21;
                                }
                            }
                            throw new java.util.NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                    }
                    throw new java.util.NoSuchElementException("Collection contains no element matching the predicate.");
                }
            }
            int v1_7 = new java.util.ArrayList();
            java.util.ArrayList v3_3 = v3_2.iterator();
            while (v3_3.hasNext()) {
                int v6_5 = v3_3.next();
                String v8_16 = kotlin.text.StringsKt.toIntOrNull(((com.yunke.repository.model.HomeFunctionItem) v6_5).getId());
                if ((v8_16 == null) || (!v5_1.contains(v8_16))) {
                    v1_7.add(v6_5);
                }
            }
            java.util.ArrayList v3_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_7, 10));
            int v1_8 = v1_7.iterator();
            while (v1_8.hasNext()) {
                v3_6.add(com.yunke.repository.model.HomeFunctionItem.copy$default(((com.yunke.repository.model.HomeFunctionItem) v1_8.next()), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1535, 0));
            }
            v7_1.addAll(v3_6);
            v0_5.add(com.yunke.repository.model.FunctionGroup.copy$default(v4_1, 0, 0, v7_1, 3, 0));
            v1_0 = 10;
        }
        return v0_5;
    }

    private final java.util.List l(String p3)
    {
        try {
            java.util.List v3_1 = ((java.util.ArrayList) new com.google.gson.Gson().fromJson(p3, new com.yunke.helper.ui.newMain.repository.FunctionSettingRepository$parseFunctionGroups$1().getType()));
        } catch (Exception) {
            return kotlin.collections.CollectionsKt.emptyList();
        }
        if (v3_1 == null) {
            v3_1 = kotlin.collections.CollectionsKt.emptyList();
        }
        return v3_1;
    }

    private final void m(java.util.List p4)
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        java.util.Iterator v4_1 = p4.iterator();
        while (v4_1.hasNext()) {
            com.yunke.repository.model.HomeFunctionItem v1_2 = ((com.yunke.helper.ui.newMain.model.WorkTool) v4_1.next()).i();
            if (v1_2 != null) {
                Integer v2_1 = kotlin.text.StringsKt.toIntOrNull(v1_2.getId());
                if (v2_1 != null) {
                    v0_1.put(v2_1, v1_2);
                }
            }
        }
        com.yunke.helper.ui.newMain.repository.FunctionSettingRepository.c = v0_1;
        return;
    }

    private final Object n(kotlin.coroutines.Continuation p3)
    {
        try {
            String v3_1 = kotlin.Result.constructor-impl(com.yunke.common.net.d.with().a1().execute());
        } catch (String v3_13) {
            v3_1 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_13));
        }
        java.util.List v1 = 0;
        if (kotlin.Result.isFailure-impl(v3_1)) {
            v3_1 = 0;
        }
        String v3_3 = ((retrofit2.Response) v3_1);
        if (v3_3 != null) {
            String v3_5 = ((com.yunke.entity.YunkeDataListEntity) v3_3.body());
            if (v3_5 != null) {
                v1 = v3_5.getData();
            }
            if ((v1 != null) && (!v1.isEmpty())) {
                com.yunke.common.utils.b0.s("KEY_NEW_FUNCTION_SETTING", com.yunke.util.GsonUtils.a.d(v1));
                com.yunke.helper.utils.j.c(v1);
            }
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    private final java.util.List q(java.util.List p23)
    {
        if (com.yunke.helper.utils.FunctionConfigHelper.a.j()) {
            java.util.List v1_6 = p23.iterator();
            while (v1_6.hasNext()) {
                com.yunke.repository.model.FunctionGroup v4_3 = v1_6.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.FunctionGroup) v4_3).getModuleId(), "wx_clear")) {
                }
                com.yunke.repository.model.FunctionGroup v4_9 = ((com.yunke.repository.model.FunctionGroup) v4_3);
                if (v4_9 != null) {
                    java.util.List v1_3 = v4_9.getFunctions();
                    if (v1_3 != null) {
                        com.yunke.repository.model.FunctionGroup v4_11 = new com.yunke.repository.model.HomeFunctionItem(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
                        v4_11.setId("170");
                        v4_11.setName("转账检测");
                        v4_11.setValue("1");
                        v1_3.add(v4_11);
                    }
                }
            }
            v4_3 = 0;
        }
        java.util.List v1_5 = com.yunke.helper.utils.FunctionConfigHelper.a;
        if ((v1_5.i()) && (!p23.isEmpty())) {
            com.yunke.repository.model.FunctionGroup v4_16 = ((com.yunke.repository.model.FunctionGroup) p23.get(0)).getFunctions();
            int v6_6 = new com.yunke.repository.model.HomeFunctionItem(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v6_6.setId("-100000");
            v6_6.setName("测试UI");
            v6_6.setValue("1");
            v4_16.add(v6_6);
        }
        if ((v1_5.l()) && (!p23.isEmpty())) {
            java.util.List v1_11 = ((com.yunke.repository.model.FunctionGroup) p23.get(0)).getFunctions();
            com.yunke.repository.model.FunctionGroup v4_1 = new com.yunke.repository.model.HomeFunctionItem(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v4_1.setId("-100001");
            v4_1.setName("发红包素材");
            v4_1.setValue("1");
            v1_11.add(v4_1);
        }
        java.util.List v1_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p23, 10));
        java.util.Iterator v0_1 = p23.iterator();
        while (v0_1.hasNext()) {
            String v5_3 = ((com.yunke.repository.model.FunctionGroup) v0_1.next());
            com.yunke.repository.model.FunctionGroup v4_6 = v5_3.getFunctions();
            int v6_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v4_6, 10));
            com.yunke.repository.model.FunctionGroup v4_7 = v4_6.iterator();
            while (v4_7.hasNext()) {
                java.util.List v8_3 = ((com.yunke.repository.model.HomeFunctionItem) v4_7.next());
                com.yunke.repository.model.HomeFunctionItem v7_5 = com.yunke.helper.utils.FunctionConfigHelper.a.a(kotlin.text.StringsKt.toIntOrNull(v8_3.getId()));
                int v9_5 = Integer.valueOf(v7_5.j());
                if (v9_5.intValue() == 0) {
                    v9_5 = 0;
                }
                int v9_6;
                if (v9_5 == 0) {
                    v9_6 = 2131232418;
                } else {
                    v9_6 = v9_5.intValue();
                }
                int v9_8;
                int v11_1 = v9_6;
                boolean v15_1 = v7_5.n();
                boolean v16_0 = v7_5.m();
                int v17_0 = v7_5.l();
                int v9_7 = v7_5.i();
                if (v9_7 == 0) {
                    v9_8 = 0;
                } else {
                    v9_8 = v9_7.getName();
                }
                if (v9_8 != 0) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_8, "taskInfo.activityClass?.name ?: \"\"");
                } else {
                    v9_8 = "";
                }
                v6_1.add(com.yunke.repository.model.HomeFunctionItem.copy$default(v8_3, 0, 0, v11_1, 0, v9_8, 0, v15_1, v16_0, v17_0, v7_5.k(), 0, 1067, 0));
            }
            v1_2.add(com.yunke.repository.model.FunctionGroup.copy$default(v5_3, 0, 0, kotlin.collections.CollectionsKt.toMutableList(v6_1), 3, 0));
        }
        return v1_2;
    }

    public final com.yunke.repository.model.HomeFunctionItem h(int p2)
    {
        if (p2 > null) {
            return ((com.yunke.repository.model.HomeFunctionItem) com.yunke.helper.ui.newMain.repository.FunctionSettingRepository.c.get(Integer.valueOf(p2)));
        } else {
            return 0;
        }
    }

    public final Object i(kotlin.coroutines.Continuation p4)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getDefault(), new com.yunke.helper.ui.newMain.repository.FunctionSettingRepository$getOpenFunctionIds$2(this, 0), p4);
    }

    public final Object k(kotlin.coroutines.Continuation p5)
    {
        String v0_1 = com.yunke.common.utils.b0.h("KEY_NEW_FUNCTION_SETTING", "");
        if ((v0_1 != null) && (v0_1.length() != 0)) {
            return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getDefault(), new com.yunke.helper.ui.newMain.repository.FunctionSettingRepository$loadSections$2(v0_1, this, 0), p5);
        } else {
            com.yunke.helper.ui.newMain.repository.FunctionSettingRepository.c = kotlin.collections.MapsKt.emptyMap();
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    public final Object o(kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v4_2 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.ui.newMain.repository.FunctionSettingRepository$refreshFunctionSetting$2(this, 0), p4);
        if (v4_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_2;
        }
    }

    public final Object p(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.ui.newMain.repository.FunctionSettingRepository$refreshFunctionalFrequency$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.repository.FunctionSettingRepository$refreshFunctionalFrequency$1(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.repository.FunctionSettingRepository$refreshFunctionalFrequency$1) p7);
            Object v1_2 = ((com.yunke.helper.ui.newMain.repository.FunctionSettingRepository$refreshFunctionalFrequency$1) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.repository.FunctionSettingRepository$refreshFunctionalFrequency$1) p7).c = (v1_2 - -2147483648);
            }
        }
        kotlin.Unit v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlinx.coroutines.CoroutineDispatcher v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            kotlin.Unit v7_3 = com.yunke.common.net.d.witchNewWxz().f3();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "witchNewWxz().functionalFrequency");
            v0_2.c = 1;
            v7_1 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v7_3, v0_2);
            if (v7_1 != v1_1) {
                kotlin.Unit v7_6 = ((com.yunke.repository.db.table.FunctionalFrequencyModel) ((com.yunke.entity.DataEntity) v7_1).getData());
                if (v7_6 != null) {
                    kotlinx.coroutines.CoroutineDispatcher v2_2 = kotlinx.coroutines.Dispatchers.getIO();
                    com.yunke.helper.ui.newMain.repository.FunctionSettingRepository$refreshFunctionalFrequency$2 v4_2 = new com.yunke.helper.ui.newMain.repository.FunctionSettingRepository$refreshFunctionalFrequency$2(v7_6, 0);
                    v0_2.c = 2;
                    if (kotlinx.coroutines.BuildersKt.withContext(v2_2, v4_2, v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
