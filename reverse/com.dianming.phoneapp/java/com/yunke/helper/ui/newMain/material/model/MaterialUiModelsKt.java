package com.yunke.helper.ui.newMain.material.model;
public final class MaterialUiModelsKt {
    public static final int MAX_GROUP_NAME_LENGTH = 10;
    private static final int MSG_TYPE_FILE = 5;
    private static final int MSG_TYPE_IMAGE = 2;
    private static final int MSG_TYPE_TEXT = 1;
    private static final int MSG_TYPE_VIDEO = 3;
    private static final int MSG_TYPE_VOICE = 6;
    private static final int USE_TYPE_MOMENTS = 2;
    private static final int USE_TYPE_SAVE = 3;
    private static final int USE_TYPE_SEND = 1;

    public static final com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel toGroupUi(com.yunke.common.net.entity.phrasery.NewPhraseryGroupEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "<this>");
        if (p3.getId() >= 0) {
            return new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(p3.getId(), p3.getName(), p3.getTotal());
        } else {
            return 0;
        }
    }

    public static final com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel toLibraryRow(com.yunke.common.net.entity.phrasery.NewPhraseryEntity p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "<this>");
        CharSequence v0_1 = com.yunke.helper.ui.newMain.material.model.MaterialUiModelsKt.toRecommendRow(p17);
        String v2 = v0_1.j();
        String v3 = v0_1.n();
        com.yunke.helper.ui.newMain.material.model.MaterialChgTag v4 = v0_1.i();
        java.util.List v5_1 = kotlin.collections.CollectionsKt.toList(p17.getKeywords());
        String v6_0 = p17.getKeywords();
        String v7_1 = new java.util.ArrayList();
        String v6_1 = v6_0.iterator();
        while (v6_1.hasNext()) {
            com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel v8_5 = v6_1.next();
            if (!kotlin.text.StringsKt.isBlank(((String) v8_5))) {
                v7_1.add(v8_5);
            }
        }
        com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel v1_2;
        String v6_2 = kotlin.collections.CollectionsKt.joinToString$default(v7_1, "  ", 0, 0, 0, 0, com.yunke.helper.ui.newMain.material.model.MaterialUiModelsKt$toLibraryRow$2.a, 30, 0);
        com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel v1_1 = p17.getPhraseryType();
        String v7_2 = 0;
        if ((v1_1 == null) || (v1_1.intValue() != 0)) {
            if ((v1_1 == null) || (v1_1.intValue() != 1)) {
                v1_2 = 0;
            } else {
                v1_2 = com.yunke.helper.ui.newMain.material.model.MaterialSource.b;
            }
        } else {
            v1_2 = com.yunke.helper.ui.newMain.material.model.MaterialSource.a;
        }
        com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel v8_4 = v0_1.m();
        java.util.List v9_1 = v0_1.l();
        CharSequence v0_3 = v0_1.l().iterator();
        while (v0_3.hasNext()) {
            String v10_2 = v0_3.next();
            if (((com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel) v10_2).p() == com.yunke.helper.ui.newMain.material.model.MaterialMsgType.c) {
            }
            String v10_3 = ((com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel) v10_2);
            if (v10_3 != null) {
                String v11_4 = v10_3.o();
                if (v11_4 != null) {
                    CharSequence v0_4 = kotlin.text.StringsKt.replace$default(v11_4, "\n", "", 0, 4, 0);
                    if (v0_4 != null) {
                        v7_2 = kotlin.text.StringsKt.trim(v0_4).toString();
                    }
                }
            }
            if (v7_2 == null) {
                v7_2 = "";
            }
            return new com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel(v2, v3, v4, v5_1, v6_2, v1_2, v8_4, v9_1, v7_2);
        }
        v10_2 = 0;
    }

    public static final com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity toMsgEntity(com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel p12, int p13)
    {
        int v0_4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "<this>");
        int v2 = p12.n();
        int v4 = p12.p().c();
        int v3_0 = com.yunke.helper.ui.newMain.material.model.MaterialUiModelsKt$WhenMappings.a;
        if (v3_0[p12.p().ordinal()] != 1) {
            v0_4 = p12.m();
        } else {
            v0_4 = p12.o();
        }
        String v12_1;
        String v7 = v0_4;
        int v0_7 = v3_0[p12.p().ordinal()];
        if (v0_7 == 2) {
            v12_1 = p12.k();
        } else {
            if (v0_7 == 3) {
                v12_1 = p12.j();
            } else {
                v12_1 = 0;
            }
        }
        return new com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity(v2, 0, v4, 0, 0, v7, v12_1, p13, 26, 0);
    }

    public static final com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel toMsgUi(com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "<this>");
        com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel v0_3 = p14.getType();
        if (v0_3 == 1) {
            int v6_1;
            com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel v1_0 = p14.getContent();
            if (v1_0 != null) {
                v6_1 = v1_0;
            } else {
                v6_1 = "";
            }
            return new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType.c, v6_1, 0, 0, 0, 0, p14.getId(), 60, 0);
        } else {
            if (v0_3 == 2) {
                int v6_2;
                com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel v1_2 = p14.getContent();
                if (v1_2 != null) {
                    v6_2 = v1_2;
                } else {
                    v6_2 = "";
                }
                return new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType.d, 0, v6_2, 0, 0, 0, p14.getId(), 58, 0);
            } else {
                if (v0_3 == 3) {
                    int v5_2;
                    com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel v1_5 = p14.getContent();
                    if (v1_5 != null) {
                        v5_2 = v1_5;
                    } else {
                        v5_2 = "";
                    }
                    return new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType.e, 0, v5_2, 0, 0, 0, p14.getId(), 58, 0);
                } else {
                    if (v0_3 == 5) {
                        int v5_3;
                        com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel v1_7 = p14.getDesc();
                        if (v1_7 != null) {
                            v5_3 = v1_7;
                        } else {
                            v5_3 = "";
                        }
                        int v4_4;
                        com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel v1_8 = p14.getContent();
                        if (v1_8 != null) {
                            v4_4 = v1_8;
                        } else {
                            v4_4 = "";
                        }
                        return new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType.f, 0, v4_4, v5_3, 0, 0, p14.getId(), 50, 0);
                    } else {
                        if (v0_3 == 6) {
                            int v3_4 = p14.getContent();
                            if (v3_4 == 0) {
                                v3_4 = "";
                            }
                            int v6_0;
                            int v4_6 = p14.getDesc();
                            if (v4_6 != 0) {
                                v6_0 = v4_6;
                            } else {
                                v6_0 = "";
                            }
                            return new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType.g, 0, v3_4, 0, 0, v6_0, p14.getId(), 26, 0);
                        } else {
                            return 0;
                        }
                    }
                }
            }
        }
    }

    public static final com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel toRecommendRow(com.yunke.common.net.entity.phrasery.NewPhraseryEntity p15)
    {
        String v5_1;
        String v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "<this>");
        String v0_12 = p15.isUpdated();
        com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel v1_2 = 0;
        if ((v0_12 == null) || (v0_12.intValue() != 1)) {
            if ((v0_12 == null) || (v0_12.intValue() != 0)) {
                v5_1 = 0;
            } else {
                v0_1 = com.yunke.helper.ui.newMain.material.model.MaterialChgTag.a;
                v5_1 = v0_1;
            }
        } else {
            v0_1 = com.yunke.helper.ui.newMain.material.model.MaterialChgTag.b;
        }
        com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel v8_1;
        String v0_9 = p15.getSupportMoments();
        if ((v0_9 == null) || (v0_9.intValue() != 1)) {
            v8_1 = 0;
        } else {
            String v4_1 = p15.getMaterialTitle();
            String v0_11 = p15.getMsgs();
            int v6_6 = new java.util.ArrayList();
            String v0_13 = v0_11.iterator();
            while (v0_13.hasNext()) {
                String v3_2 = v0_13.next();
                if (((com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity) v3_2).getType() == 1) {
                    v6_6.add(v3_2);
                }
            }
            String v7_6 = kotlin.collections.CollectionsKt.joinToString$default(v6_6, "\n", 0, 0, 0, 0, com.yunke.helper.ui.newMain.material.model.MaterialUiModelsKt$toRecommendRow$moments$2.a, 30, 0);
            String v0_14 = p15.getMsgs();
            com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity v2_5 = new java.util.ArrayList();
            String v0_15 = v0_14.iterator();
            while (v0_15.hasNext()) {
                String v3_1 = v0_15.next();
                if (((com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity) v3_1).getType() == 2) {
                    v2_5.add(v3_1);
                }
            }
            com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel v8_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v2_5, 10));
            String v0_18 = v2_5.iterator();
            while(true) {
                String v3_0 = "";
                if (!v0_18.hasNext()) {
                    break;
                }
                com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity v2_0 = ((com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity) v0_18.next()).getContent();
                if (v2_0 != null) {
                    v3_0 = v2_0;
                }
                v8_4.add(new com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel(v3_0));
            }
            String v0_20 = p15.getMsgs().iterator();
            while (v0_20.hasNext()) {
                com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity v2_9 = v0_20.next();
                if (((com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity) v2_9).getType() == 3) {
                }
                com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity v2_10 = ((com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity) v2_9);
                if (v2_10 != null) {
                    String v0_21 = v2_10.getContent();
                    if (v0_21 != null) {
                        v3_0 = v0_21;
                    }
                    v1_2 = new com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel(v3_0);
                }
                v8_1 = new com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel(v4_1, v5_1, 0, v7_6, v8_4, v1_2, 4, 0);
            }
            v2_9 = 0;
        }
        String v4_0 = p15.getId();
        int v6_4 = v5_1;
        String v5_0 = p15.getMaterialTitle();
        String v0_3 = p15.getKeywords();
        String v7_4 = new java.util.ArrayList();
        String v0_4 = v0_3.iterator();
        while (v0_4.hasNext()) {
            com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel v1_1 = v0_4.next();
            if (!kotlin.text.StringsKt.isBlank(((String) v1_1))) {
                v7_4.add(v1_1);
            }
        }
        java.util.Iterator v15_1 = p15.getMsgs();
        com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel v9_1 = new java.util.ArrayList();
        java.util.Iterator v15_2 = v15_1.iterator();
        while (v15_2.hasNext()) {
            String v0_8 = com.yunke.helper.ui.newMain.material.model.MaterialUiModelsKt.toMsgUi(((com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity) v15_2.next()));
            if (v0_8 != null) {
                v9_1.add(v0_8);
            }
        }
        return new com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel(v4_0, v5_0, v6_4, v7_4, v8_1, v9_1);
    }
}
