package com.yunke.helper.ui.newMain.material.repository;
public final class MaterialRepository {
    public static final com.yunke.helper.ui.newMain.material.repository.MaterialRepository$Companion a = None;
    public static final int b = 0;
    private static final String c = "MaterialRepository";
    public static final long d = 20000;
    public static final int e = 10;
    public static final int f = 20;
    public static final int g = 20;
    public static final int h = 255;

    static MaterialRepository()
    {
        com.yunke.helper.ui.newMain.material.repository.MaterialRepository.a = new com.yunke.helper.ui.newMain.material.repository.MaterialRepository$Companion(0);
        return;
    }

    public MaterialRepository()
    {
        return;
    }

    public static synthetic Object e(com.yunke.helper.ui.newMain.material.repository.MaterialRepository p0, Integer p1, kotlin.jvm.functions.Function1 p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = com.yunke.helper.ui.newMain.material.repository.MaterialRepository$getGroups$2.a;
        }
        return p0.d(p1, p2, p3);
    }

    public static synthetic Object h(com.yunke.helper.ui.newMain.material.repository.MaterialRepository p8, int p9, int p10, Integer p11, boolean p12, String p13, kotlin.jvm.functions.Function1 p14, kotlin.coroutines.Continuation p15, int p16, Object p17)
    {
        if ((p16 & 8) != 0) {
            p12 = 0;
        }
        String v5;
        if ((p16 & 16) == 0) {
            v5 = p13;
        } else {
            v5 = 0;
        }
        kotlin.coroutines.Continuation v7;
        int v2;
        kotlin.jvm.functions.Function1 v6;
        Integer v3;
        com.yunke.helper.ui.newMain.material.repository.MaterialRepository v0_1;
        int v1;
        if ((p16 & 32) == 0) {
            v6 = p14;
            v0_1 = p8;
            v1 = p9;
            v2 = p10;
            v3 = p11;
            v7 = p15;
        } else {
            v6 = 0;
            v1 = p9;
            v2 = p10;
            v3 = p11;
            v7 = p15;
            v0_1 = p8;
        }
        return v0_1.g(v1, v2, v3, p12, v5, v6, v7);
    }

    public final Object a(String p6, kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.ui.newMain.material.repository.MaterialRepository$createGroup$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.material.repository.MaterialRepository$createGroup$1(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.material.repository.MaterialRepository$createGroup$1) p7);
            Object v1_2 = ((com.yunke.helper.ui.newMain.material.repository.MaterialRepository$createGroup$1) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.material.repository.MaterialRepository$createGroup$1) p7).c = (v1_2 - -2147483648);
            }
        }
        String v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.common.net.request.phrasery.GroupAuBody v2_0 = v0_2.c;
        String v3_0 = 0;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            Integer v6_1 = com.yunke.common.net.d.witchNewWxz().P2(new com.yunke.common.net.request.phrasery.GroupAuBody(0, p6, 1, 0));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "witchNewWxz().auNewPhras…GroupAuBody(name = name))");
            v0_2.c = 1;
            v7_1 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v6_1, v0_2);
            if (v7_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        Integer v6_5 = ((com.yunke.common.net.entity.StringIdEntity) ((com.yunke.entity.YunkeDataEntity) v7_1).getData());
        if (v6_5 != null) {
            v3_0 = v6_5.getId();
        }
        if (v3_0 != null) {
            Integer v6_6 = kotlin.text.StringsKt.toIntOrNull(v3_0);
            if (v6_6 != null) {
                return kotlin.coroutines.jvm.internal.Boxing.boxInt(v6_6.intValue());
            }
        }
        String v7_7 = new StringBuilder();
        v7_7.append("新建分组未返回分组id：");
        v7_7.append(v3_0);
        throw new IllegalStateException(v7_7.toString());
    }

    public final Object b(int p3, kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v3_2 = com.yunke.common.net.d.witchNewWxz().U(new com.yunke.common.net.request.phrasery.GroupDelBody(p3));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "witchNewWxz().delNewPhra…up(GroupDelBody(id = id))");
        kotlin.Unit v3_3 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v3_2, p4);
        if (v3_3 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v3_3;
        }
    }

    public final Object c(String p4, kotlin.coroutines.Continuation p5)
    {
        kotlin.Unit v4_3 = com.yunke.common.net.d.witchNewWxz().l1(new com.yunke.common.net.request.phrasery.DelBody(p4, kotlin.collections.CollectionsKt.mutableListOf(new String[] {p4}))));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "witchNewWxz().delNewPhra…ids = mutableListOf(id)))");
        kotlin.Unit v4_1 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v4_3, p5);
        if (v4_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_1;
        }
    }

    public final Object d(Integer p12, kotlin.jvm.functions.Function1 p13, kotlin.coroutines.Continuation p14)
    {
        StringBuilder v0_3;
        if (!(p14 instanceof com.yunke.helper.ui.newMain.material.repository.MaterialRepository$getGroups$1)) {
            v0_3 = new com.yunke.helper.ui.newMain.material.repository.MaterialRepository$getGroups$1(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.ui.newMain.material.repository.MaterialRepository$getGroups$1) p14);
            String v1_2 = ((com.yunke.helper.ui.newMain.material.repository.MaterialRepository$getGroups$1) p14).h;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.material.repository.MaterialRepository$getGroups$1) p14).h = (v1_2 - -2147483648);
            }
        }
        String v13_5;
        kotlin.jvm.functions.Function1 v4_2;
        java.util.List v2_3;
        String v14_7;
        kotlin.jvm.functions.Function1 v4_0;
        kotlin.jvm.functions.Function1 v5_2;
        String v14_4 = v0_3.f;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.List v2_0 = v0_3.h;
        kotlin.jvm.functions.Function1 v3_0 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v14_4);
            String v14_6 = new java.util.ArrayList();
            java.util.List v2_2 = new kotlin.jvm.internal.Ref$IntRef();
            v2_2.element = 1;
            v4_0 = 0;
            v14_7 = p13;
            v13_5 = v2_2;
            v2_3 = v14_6;
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                String v12_4 = v0_3.e;
                v13_5 = ((kotlin.jvm.internal.Ref$IntRef) v0_3.d);
                v2_3 = ((java.util.List) v0_3.c);
                v4_2 = ((kotlin.jvm.functions.Function1) v0_3.b);
                kotlin.jvm.functions.Function1 v5_1 = ((Integer) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v14_4);
                v5_2 = v12_4;
                p12 = v5_1;
                String v14_8 = ((java.util.List) v14_4);
                if (v14_8 == null) {
                    throw new java.io.IOException("分组列表请求超时");
                } else {
                    int v6_1 = new java.util.ArrayList();
                    java.util.Iterator v7 = v14_8.iterator();
                    while (v7.hasNext()) {
                        com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel v8_1 = ((com.yunke.common.net.entity.phrasery.NewPhraseryGroupEntity) v7.next());
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "it");
                        com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel v8_2 = com.yunke.helper.ui.newMain.material.model.MaterialUiModelsKt.toGroupUi(v8_1);
                        if (v8_2 != null) {
                            v6_1.add(v8_2);
                        }
                    }
                    kotlin.collections.CollectionsKt.addAll(v2_3, v6_1);
                    v4_2.invoke(v6_1);
                    if (v14_8.size() < 20) {
                        v3_0 = v5_2;
                    } else {
                        String v14_10 = v13_5.element;
                        if (v14_10 < 20) {
                            v13_5.element = (v14_10 + 1);
                            v14_7 = v4_2;
                            v4_0 = v5_2;
                            kotlin.jvm.functions.Function1 v5_4 = new com.yunke.helper.ui.newMain.material.repository.MaterialRepository$getGroups$rawList$1(v13_5, p12, 0);
                            v0_3.a = p12;
                            v0_3.b = v14_7;
                            v0_3.c = v2_3;
                            v0_3.d = v13_5;
                            v0_3.e = v4_0;
                            v0_3.h = 1;
                            kotlin.jvm.functions.Function1 v5_5 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v5_4, v0_3);
                            if (v5_5 != v1_1) {
                                v4_2 = v14_7;
                                v14_4 = v5_5;
                                v5_2 = v4_0;
                            } else {
                                return v1_1;
                            }
                        }
                    }
                    String v12_1;
                    if (v3_0 == null) {
                        String v14_12 = v2_3.size();
                        String v13_9 = v13_5.element;
                        StringBuilder v0_6 = new StringBuilder();
                        v0_6.append("分组拉全 ");
                        v0_6.append(v14_12);
                        v0_6.append(" 条 / ");
                        v0_6.append(v13_9);
                        v0_6.append(" 页 / groupId=");
                        v0_6.append(p12);
                        v12_1 = v0_6.toString();
                    } else {
                        String v13_2 = v2_3.size();
                        String v14_3 = new StringBuilder();
                        v14_3.append("分组拉全达页数封顶(20页)，已拉 ");
                        v14_3.append(v13_2);
                        v14_3.append(" 条 groupId=");
                        v14_3.append(p12);
                        v12_1 = v14_3.toString();
                    }
                    com.yunke.util.j.a("MaterialRepository", v12_1);
                    return v2_3;
                }
            }
        }
    }

    public final Object f(String p5, kotlin.coroutines.Continuation p6)
    {
        StringBuilder v0_2;
        if (!(p6 instanceof com.yunke.helper.ui.newMain.material.repository.MaterialRepository$getMaterialDetails$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.material.repository.MaterialRepository$getMaterialDetails$1(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.material.repository.MaterialRepository$getMaterialDetails$1) p6);
            String v1_2 = ((com.yunke.helper.ui.newMain.material.repository.MaterialRepository$getMaterialDetails$1) p6).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.material.repository.MaterialRepository$getMaterialDetails$1) p6).d = (v1_2 - -2147483648);
            }
        }
        IllegalStateException v6_1 = v0_2.b;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            IllegalStateException v6_3 = com.yunke.common.net.d.witchNewWxz().Q(new com.yunke.common.net.request.phrasery.DetailsBody(p5));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "witchNewWxz()\n          …ils(DetailsBody(id = id))");
            v0_2.a = p5;
            v0_2.d = 1;
            v6_1 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v6_3, v0_2);
            if (v6_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p5 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        IllegalStateException v6_7 = ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) ((com.yunke.entity.YunkeDataEntity) v6_1).getData());
        if (v6_7 == null) {
            StringBuilder v0_4 = new StringBuilder();
            v0_4.append("素材详情未返回数据：");
            v0_4.append(p5);
            throw new IllegalStateException(v0_4.toString());
        } else {
            return v6_7;
        }
    }

    public final Object g(int p14, int p15, Integer p16, boolean p17, String p18, kotlin.jvm.functions.Function1 p19, kotlin.coroutines.Continuation p20)
    {
        Object v1_1;
        if (!(p20 instanceof com.yunke.helper.ui.newMain.material.repository.MaterialRepository$getMaterialPage$1)) {
            v1_1 = new com.yunke.helper.ui.newMain.material.repository.MaterialRepository$getMaterialPage$1(this, p20);
        } else {
            v1_1 = ((com.yunke.helper.ui.newMain.material.repository.MaterialRepository$getMaterialPage$1) p20);
            boolean v2_2 = ((com.yunke.helper.ui.newMain.material.repository.MaterialRepository$getMaterialPage$1) p20).c;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.material.repository.MaterialRepository$getMaterialPage$1) p20).c = (v2_2 - -2147483648);
            }
        }
        java.util.ArrayList v0_1 = v1_1.a;
        boolean v2_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v3_0 = v1_1.c;
        if (v3_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_1);
            com.yunke.helper.ui.newMain.material.repository.MaterialRepository$getMaterialPage$2 v5_1 = new com.yunke.helper.ui.newMain.material.repository.MaterialRepository$getMaterialPage$2(p19, p14, p15, p16, p17, p18, 0);
            v1_1.c = 1;
            v0_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(20000, v5_1, v1_1);
            if (v0_1 == v2_1) {
                return v2_1;
            }
        } else {
            if (v3_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v0_1);
            }
        }
        java.util.ArrayList v0_3 = ((java.util.List) v0_1);
        if (v0_3 == null) {
            throw new java.io.IOException("素材列表请求超时");
        } else {
            java.util.Iterator v14_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_3, 10));
            java.util.ArrayList v0_5 = v0_3.iterator();
            while (v0_5.hasNext()) {
                Object v1_9 = ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) v0_5.next());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "it");
                v14_6.add(com.yunke.helper.ui.newMain.material.model.MaterialUiModelsKt.toLibraryRow(v1_9));
            }
            java.util.ArrayList v0_7 = new java.util.ArrayList();
            java.util.Iterator v14_7 = v14_6.iterator();
            while (v14_7.hasNext()) {
                Object v1_7 = v14_7.next();
                if (!kotlin.text.StringsKt.isBlank(((com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel) v1_7).m())) {
                    v0_7.add(v1_7);
                }
            }
            return v0_7;
        }
    }

    public final Object i(int p3, String p4, kotlin.coroutines.Continuation p5)
    {
        kotlin.Unit v3_4 = com.yunke.common.net.d.witchNewWxz().P2(new com.yunke.common.net.request.phrasery.GroupAuBody(kotlin.coroutines.jvm.internal.Boxing.boxInt(p3), p4));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "witchNewWxz().auNewPhras…dy(id = id, name = name))");
        kotlin.Unit v3_1 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v3_4, p5);
        if (v3_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v3_1;
        }
    }

    public final Object j(String p12, Integer p13, java.util.List p14, java.util.List p15, String p16, kotlin.coroutines.Continuation p17)
    {
        com.yunke.helper.ui.newMain.material.repository.MaterialRepository$saveMaterial$1 v1_1;
        if (!(p17 instanceof com.yunke.helper.ui.newMain.material.repository.MaterialRepository$saveMaterial$1)) {
            v1_1 = new com.yunke.helper.ui.newMain.material.repository.MaterialRepository$saveMaterial$1(this, p17);
        } else {
            v1_1 = ((com.yunke.helper.ui.newMain.material.repository.MaterialRepository$saveMaterial$1) p17);
            Object v2_2 = ((com.yunke.helper.ui.newMain.material.repository.MaterialRepository$saveMaterial$1) p17).c;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.material.repository.MaterialRepository$saveMaterial$1) p17).c = (v2_2 - -2147483648);
            }
        }
        com.yunke.entity.YunkeDataEntity v0_1 = v1_1.a;
        Object v2_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v3_0 = v1_1.c;
        if (v3_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_1);
            IllegalStateException v12_1 = com.yunke.common.net.d.witchNewWxz().e(new com.yunke.common.net.request.phrasery.AuBody(p12, p13, kotlin.collections.CollectionsKt.toMutableList(p14), kotlin.collections.CollectionsKt.toMutableList(p15), p16));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_1, "witchNewWxz()\n          …     ),\n                )");
            v1_1.c = 1;
            v0_1 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v12_1, v1_1);
            if (v0_1 == v2_1) {
                return v2_1;
            }
        } else {
            if (v3_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v0_1);
            }
        }
        IllegalStateException v12_6;
        IllegalStateException v12_5 = ((com.yunke.common.net.entity.StringIdEntity) ((com.yunke.entity.YunkeDataEntity) v0_1).getData());
        IllegalStateException v13_3 = 0;
        if (v12_5 == null) {
            v12_6 = 0;
        } else {
            v12_6 = v12_5.getId();
        }
        if (v12_6 != null) {
            if (!kotlin.text.StringsKt.isBlank(v12_6)) {
                v13_3 = v12_6;
            }
            if (v13_3 != null) {
                return v13_3;
            }
        }
        throw new IllegalStateException("保存素材未返回话术id");
    }

    public final Object k(String p6, int p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.common.net.r v0 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.common.net.request.phrasery.UseRecordBody v1_1 = new com.yunke.common.net.request.phrasery.UseRecordBody(0, 0, 3, 0);
        v1_1.setPhraseryId(p6);
        v1_1.setUseType(p7);
        kotlin.Unit v6_1 = v0.I2(v1_1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "witchNewWxz()\n          …         },\n            )");
        kotlin.Unit v6_2 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v6_1, p8);
        if (v6_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v6_2;
        }
    }

    public final Object l(int p3, int p4, int p5, kotlin.coroutines.Continuation p6)
    {
        kotlin.Unit v3_2 = com.yunke.common.net.d.witchNewWxz().c2(new com.yunke.common.net.request.phrasery.GroupSortBody(p3, p4, p5));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "witchNewWxz()\n          …         ),\n            )");
        kotlin.Unit v3_3 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v3_2, p6);
        if (v3_3 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v3_3;
        }
    }

    public final Object m(java.util.List p9, kotlin.coroutines.Continuation p10)
    {
        com.yunke.helper.ui.newMain.material.repository.MaterialRepository$uploadFiles$1 v0_2;
        if (!(p10 instanceof com.yunke.helper.ui.newMain.material.repository.MaterialRepository$uploadFiles$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.material.repository.MaterialRepository$uploadFiles$1(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.material.repository.MaterialRepository$uploadFiles$1) p10);
            Object v1_2 = ((com.yunke.helper.ui.newMain.material.repository.MaterialRepository$uploadFiles$1) p10).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.material.repository.MaterialRepository$uploadFiles$1) p10).c = (v1_2 - -2147483648);
            }
        }
        Object v10_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            if (!p9.isEmpty()) {
                Object v10_4 = new okhttp3.MultipartBody$Builder(0, 1, 0);
                retrofit2.Call v9_1 = p9.iterator();
                while (v9_1.hasNext()) {
                    String v2_4 = ((kotlin.Pair) v9_1.next());
                    v10_4.addFormDataPart("files", ((String) v2_4.component2()), okhttp3.RequestBody.Companion.create(okhttp3.MediaType.Companion.parse("multipart/form-data"), ((java.io.File) v2_4.component1())));
                }
                retrofit2.Call v9_3 = com.yunke.common.net.d.witchNewWxz().e0(v10_4.build().parts());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "witchNewWxz()\n          …le(builder.build().parts)");
                v0_2.c = 1;
                v10_1 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v9_3, v0_2);
                if (v10_1 == v1_1) {
                    return v1_1;
                }
            } else {
                return kotlin.collections.CollectionsKt.emptyList();
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v10_1);
            }
        }
        retrofit2.Call v9_7 = ((com.yunke.entity.YunkeDataListEntity) v10_1).getData();
        if (v9_7 == null) {
            v9_7 = kotlin.collections.CollectionsKt.emptyList();
        }
        return v9_7;
    }
}
