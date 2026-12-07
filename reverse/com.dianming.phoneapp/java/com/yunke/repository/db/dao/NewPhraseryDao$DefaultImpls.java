package com.yunke.repository.db.dao;
public final class NewPhraseryDao$DefaultImpls {

    public static Object applyMaterialIfNewer(com.yunke.repository.db.dao.NewPhraseryDao p9, com.yunke.repository.db.table.NewPhraseryMaterialModel p10, java.util.List p11, kotlin.coroutines.Continuation p12)
    {
        com.yunke.repository.db.dao.NewPhraseryDao$applyMaterialIfNewer$1 v0_2;
        if (!(p12 instanceof com.yunke.repository.db.dao.NewPhraseryDao$applyMaterialIfNewer$1)) {
            v0_2 = new com.yunke.repository.db.dao.NewPhraseryDao$applyMaterialIfNewer$1(p12);
        } else {
            v0_2 = ((com.yunke.repository.db.dao.NewPhraseryDao$applyMaterialIfNewer$1) p12);
            Object v1_2 = ((com.yunke.repository.db.dao.NewPhraseryDao$applyMaterialIfNewer$1) p12).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.repository.db.dao.NewPhraseryDao$applyMaterialIfNewer$1) p12).label = (v1_2 - -2147483648);
            }
        }
        Object v9_8;
        String v10_3;
        boolean v11_2;
        int v12_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            int v12_2 = p10.getUserId();
            String v2_1 = p10.getId();
            v0_2.L$0 = p9;
            v0_2.L$1 = p10;
            v0_2.L$2 = p11;
            v0_2.label = 1;
            v12_1 = p9.getMaterialUpdateTime(v12_2, v2_1, v0_2);
            if (v12_1 != v1_1) {
                int v12_3 = ((String) v12_1);
                if (v12_3 != 0) {
                    String v2_2 = p10.getUpdateTime();
                    if (v2_2 == null) {
                        v2_2 = "";
                    }
                    if (v2_2.compareTo(v12_3) < 0) {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                }
                v0_2.L$0 = p9;
                v0_2.L$1 = p10;
                v0_2.L$2 = p11;
                v0_2.label = 2;
                if (p9.upsertMaterial(p10, v0_2) != v1_1) {
                    v10_3 = p9;
                    v9_8 = p11;
                    v11_2 = p10;
                    int v12_6 = v11_2.getUserId();
                    boolean v11_5 = v11_2.getId();
                    v0_2.L$0 = v10_3;
                    v0_2.L$1 = v9_8;
                    v0_2.L$2 = 0;
                    v0_2.label = 3;
                    if (v10_3.deleteMatchTexts(v12_6, v11_5, v0_2) != v1_1) {
                        if (!v9_8.isEmpty()) {
                            v0_2.L$0 = 0;
                            v0_2.L$1 = 0;
                            v0_2.label = 4;
                            if (v10_3.insertMatchTexts(v9_8, v0_2) == v1_1) {
                                return v1_1;
                            }
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                p11 = ((java.util.List) v0_2.L$2);
                p10 = ((com.yunke.repository.db.table.NewPhraseryMaterialModel) v0_2.L$1);
                p9 = ((com.yunke.repository.db.dao.NewPhraseryDao) v0_2.L$0);
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v2_0 == 2) {
                    v9_8 = ((java.util.List) v0_2.L$2);
                    String v10_5 = ((com.yunke.repository.db.table.NewPhraseryMaterialModel) v0_2.L$1);
                    boolean v11_4 = ((com.yunke.repository.db.dao.NewPhraseryDao) v0_2.L$0);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                    v11_2 = v10_5;
                    v10_3 = v11_4;
                } else {
                    if (v2_0 == 3) {
                        v9_8 = ((java.util.List) v0_2.L$1);
                        v10_3 = ((com.yunke.repository.db.dao.NewPhraseryDao) v0_2.L$0);
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v12_1);
                        }
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static Object applyMaterialsIfNewer(com.yunke.repository.db.dao.NewPhraseryDao p6, java.util.List p7, kotlin.coroutines.Continuation p8)
    {
        Object v0_2;
        if (!(p8 instanceof com.yunke.repository.db.dao.NewPhraseryDao$applyMaterialsIfNewer$1)) {
            v0_2 = new com.yunke.repository.db.dao.NewPhraseryDao$applyMaterialsIfNewer$1(p8);
        } else {
            v0_2 = ((com.yunke.repository.db.dao.NewPhraseryDao$applyMaterialsIfNewer$1) p8);
            Object v1_2 = ((com.yunke.repository.db.dao.NewPhraseryDao$applyMaterialsIfNewer$1) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.repository.db.dao.NewPhraseryDao$applyMaterialsIfNewer$1) p8).label = (v1_2 - -2147483648);
            }
        }
        Integer v6_1;
        boolean v8_3;
        Object v0_3;
        String v7_2;
        kotlin.jvm.internal.Ref$IntRef v5_1;
        boolean v8_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v8_3 = new kotlin.jvm.internal.Ref$IntRef();
            v7_2 = p6;
            v6_1 = p7.iterator();
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v6_1 = ((java.util.Iterator) v0_2.L$2);
                String v7_5 = ((kotlin.jvm.internal.Ref$IntRef) v0_2.L$1);
                Object v2_2 = ((com.yunke.repository.db.dao.NewPhraseryDao) v0_2.L$0);
                kotlin.ResultKt.throwOnFailure(v8_1);
                v5_1 = v0_2;
                v0_3 = v7_5;
                v7_2 = v2_2;
                Object v2_3 = v5_1;
                if (((Boolean) v8_1).booleanValue()) {
                    v0_3.element = (v0_3.element + 1);
                }
                v8_3 = v0_3;
                v0_2 = v2_3;
            }
        }
        if (!v6_1.hasNext()) {
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(v8_3.element);
        } else {
            Object v2_7 = ((com.yunke.repository.db.dao.NewPhraseryApplyRow) v6_1.next());
            com.yunke.repository.db.table.NewPhraseryMaterialModel v4 = v2_7.getMaterial();
            Object v2_8 = v2_7.getTexts();
            v0_2.L$0 = v7_2;
            v0_2.L$1 = v8_3;
            v0_2.L$2 = v6_1;
            v0_2.label = 1;
            Object v2_9 = v7_2.applyMaterialIfNewer(v4, v2_8, v0_2);
            if (v2_9 != v1_1) {
                v5_1 = v0_2;
                v0_3 = v8_3;
                v8_1 = v2_9;
            } else {
                return v1_1;
            }
        }
    }

    public static Object clearByUserId(com.yunke.repository.db.dao.NewPhraseryDao p7, String p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.repository.db.dao.NewPhraseryDao$clearByUserId$1 v0_2;
        if (!(p9 instanceof com.yunke.repository.db.dao.NewPhraseryDao$clearByUserId$1)) {
            v0_2 = new com.yunke.repository.db.dao.NewPhraseryDao$clearByUserId$1(p9);
        } else {
            v0_2 = ((com.yunke.repository.db.dao.NewPhraseryDao$clearByUserId$1) p9);
            Object v1_2 = ((com.yunke.repository.db.dao.NewPhraseryDao$clearByUserId$1) p9).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.repository.db.dao.NewPhraseryDao$clearByUserId$1) p9).label = (v1_2 - -2147483648);
            }
        }
        String v8_2;
        kotlin.Unit v7_3;
        int v9_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            v0_2.L$0 = p7;
            v0_2.L$1 = p8;
            v0_2.label = 1;
            if (p7.deleteAllMatchTextsByUserId(p8, v0_2) != v1_1) {
                v0_2.L$0 = p7;
                v0_2.L$1 = p8;
                v0_2.label = 2;
                if (p7.deleteAllMaterialsByUserId(p8, v0_2) != v1_1) {
                    v8_2 = p7;
                    v7_3 = p8;
                    v0_2.L$0 = 0;
                    v0_2.L$1 = 0;
                    v0_2.label = 3;
                    if (v8_2.deleteAllHitLogsByUserId(v7_3, v0_2) == v1_1) {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                p8 = ((String) v0_2.L$1);
                p7 = ((com.yunke.repository.db.dao.NewPhraseryDao) v0_2.L$0);
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 == 2) {
                    v7_3 = ((String) v0_2.L$1);
                    v8_2 = ((com.yunke.repository.db.dao.NewPhraseryDao) v0_2.L$0);
                    kotlin.ResultKt.throwOnFailure(v9_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v9_1);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public static Object removeMaterial(com.yunke.repository.db.dao.NewPhraseryDao p5, String p6, String p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.repository.db.dao.NewPhraseryDao$removeMaterial$1 v0_2;
        if (!(p8 instanceof com.yunke.repository.db.dao.NewPhraseryDao$removeMaterial$1)) {
            v0_2 = new com.yunke.repository.db.dao.NewPhraseryDao$removeMaterial$1(p8);
        } else {
            v0_2 = ((com.yunke.repository.db.dao.NewPhraseryDao$removeMaterial$1) p8);
            Object v1_2 = ((com.yunke.repository.db.dao.NewPhraseryDao$removeMaterial$1) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.repository.db.dao.NewPhraseryDao$removeMaterial$1) p8).label = (v1_2 - -2147483648);
            }
        }
        int v8_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v0_2.L$0 = p5;
            v0_2.L$1 = p6;
            v0_2.L$2 = p7;
            v0_2.label = 1;
            if (p5.deleteMatchTexts(p6, p7, v0_2) != v1_1) {
                v0_2.L$0 = 0;
                v0_2.L$1 = 0;
                v0_2.L$2 = 0;
                v0_2.label = 2;
                if (p5.deleteMaterialRow(p6, p7, v0_2) == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                p7 = ((String) v0_2.L$2);
                p6 = ((String) v0_2.L$1);
                p5 = ((com.yunke.repository.db.dao.NewPhraseryDao) v0_2.L$0);
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
