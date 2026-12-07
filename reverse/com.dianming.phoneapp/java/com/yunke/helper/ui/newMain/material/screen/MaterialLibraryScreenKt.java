package com.yunke.helper.ui.newMain.material.screen;
public final class MaterialLibraryScreenKt {
    private static final androidx.compose.foundation.shape.GenericShape ExpandNotchLeftShape;
    private static final androidx.compose.foundation.shape.GenericShape ExpandNotchRightShape;

    static MaterialLibraryScreenKt()
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.ExpandNotchLeftShape = new androidx.compose.foundation.shape.GenericShape(com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$ExpandNotchLeftShape$1.a);
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.ExpandNotchRightShape = new androidx.compose.foundation.shape.GenericShape(com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$ExpandNotchRightShape$1.a);
        return;
    }

    private static final void MaterialLibraryContent(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState p72, androidx.paging.compose.LazyPagingItems p73, androidx.paging.compose.LazyPagingItems p74, boolean p75, kotlin.jvm.functions.Function0 p76, kotlin.jvm.functions.Function1 p77, kotlin.jvm.functions.Function0 p78, kotlin.jvm.functions.Function0 p79, kotlin.jvm.functions.Function1 p80, kotlin.jvm.functions.Function1 p81, kotlin.jvm.functions.Function0 p82, kotlin.jvm.functions.Function1 p83, kotlin.jvm.functions.Function2 p84, kotlin.jvm.functions.Function1 p85, kotlin.jvm.functions.Function0 p86, kotlin.jvm.functions.Function0 p87, kotlin.jvm.functions.Function0 p88, kotlin.jvm.functions.Function1 p89, kotlin.jvm.functions.Function1 p90, kotlin.jvm.functions.Function1 p91, kotlin.jvm.functions.Function1 p92, kotlin.jvm.functions.Function0 p93, kotlin.jvm.functions.Function0 p94, kotlin.jvm.functions.Function0 p95, kotlin.jvm.functions.Function1 p96, kotlin.jvm.functions.Function1 p97, kotlin.jvm.functions.Function2 p98, kotlin.jvm.functions.Function1 p99, kotlin.jvm.functions.Function2 p100, kotlin.jvm.functions.Function1 p101, kotlin.jvm.functions.Function0 p102, int p103, kotlin.jvm.functions.Function0 p104, boolean p105, androidx.compose.runtime.Composer p106, int p107, int p108, int p109, int p110, int p111, int p112)
    {
        String v17_31;
        int v5_25 = p106.startRestartGroup(-1431136889);
        if ((p111 & 1) == 0) {
            if ((p107 & 14) != 0) {
                v17_31 = p107;
            } else {
                String v17_36;
                if (!v5_25.changed(p72)) {
                    v17_36 = 2;
                } else {
                    v17_36 = 4;
                }
                v17_31 = (p107 | v17_36);
            }
        } else {
            v17_31 = (p107 | 6);
        }
        kotlin.jvm.functions.Function0 v19_19 = 16;
        if ((p111 & 2) == 0) {
            if ((p107 & 112) == 0) {
                kotlin.jvm.functions.Function0 v18_22;
                if (!v5_25.changed(p73)) {
                    v18_22 = 16;
                } else {
                    v18_22 = 32;
                }
                v17_31 |= v18_22;
            }
        } else {
            v17_31 |= 48;
        }
        androidx.compose.runtime.MutableState v6_89;
        androidx.compose.runtime.MutableState v6_86 = v17_31;
        kotlin.jvm.functions.Function0 v18_23 = 256;
        if ((p111 & 4) == 0) {
            String v17_57 = v6_86;
            if ((p107 & 896) == 0) {
                int v21_91;
                if (!v5_25.changed(p74)) {
                    v21_91 = 128;
                } else {
                    v21_91 = 256;
                }
                v17_57 |= v21_91;
            }
            v6_89 = v17_57;
        } else {
            v6_89 = (v6_86 | 384);
        }
        androidx.compose.runtime.MutableState v6_91;
        if ((p111 & 8) == 0) {
            String v17_61 = v6_89;
            if ((p107 & 7168) != 0) {
                v6_91 = v17_61;
            } else {
                androidx.compose.runtime.MutableState v6_95;
                if (!v5_25.changed(p75)) {
                    v6_95 = 1024;
                } else {
                    v6_95 = 2048;
                }
                v6_91 = (v17_61 | v6_95);
            }
        } else {
            v6_91 = (v6_89 | 3072);
        }
        String v17_1;
        if ((p111 & 16) == 0) {
            if ((p107 & 57344) != 0) {
                v17_1 = v6_91;
            } else {
                int v21_93;
                if (!v5_25.changedInstance(p76)) {
                    v21_93 = 8192;
                } else {
                    v21_93 = 16384;
                }
                v17_1 = (v6_91 | v21_93);
            }
        } else {
            v6_91 |= 24576;
        }
        int v21_0;
        if ((p111 & 32) == 0) {
            if ((p107 & 458752) == 0) {
                if (!v5_25.changedInstance(p77)) {
                    v21_0 = 65536;
                    v17_1 |= v21_0;
                } else {
                    v21_0 = 131072;
                }
            }
        } else {
            v21_0 = 196608;
        }
        int v21_6;
        if ((p111 & 64) == 0) {
            if ((p107 & 3670016) == 0) {
                if (!v5_25.changedInstance(p78)) {
                    v21_6 = 524288;
                    v17_1 |= v21_6;
                } else {
                    v21_6 = 1048576;
                }
            }
        } else {
            v21_6 = 1572864;
        }
        androidx.compose.runtime.MutableState v6_12;
        if ((p111 & 128) == 0) {
            if ((29360128 & p107) == 0) {
                if (!v5_25.changedInstance(p79)) {
                    v6_12 = 4194304;
                    v17_1 |= v6_12;
                } else {
                    v6_12 = 8388608;
                }
            }
        } else {
            v6_12 = 12582912;
        }
        androidx.compose.runtime.MutableState v6_21;
        if ((p111 & 256) == 0) {
            if ((234881024 & p107) == 0) {
                if (!v5_25.changedInstance(p80)) {
                    v6_21 = 33554432;
                    v17_1 |= v6_21;
                } else {
                    v6_21 = 67108864;
                }
            }
        } else {
            v6_21 = 100663296;
        }
        if ((p111 & 512) == 0) {
            if ((1879048192 & p107) == 0) {
                int v21_11;
                if (!v5_25.changedInstance(p81)) {
                    v21_11 = 268435456;
                } else {
                    v21_11 = 536870912;
                }
                v17_1 |= v21_11;
            }
        } else {
            v17_1 |= 805306368;
        }
        kotlin.jvm.functions.Function1 v11_8 = v17_1;
        androidx.compose.runtime.MutableState v6_48;
        if ((p111 & 1024) == 0) {
            if ((p108 & 14) != 0) {
                v6_48 = p108;
            } else {
                androidx.compose.runtime.MutableState v6_50;
                if (!v5_25.changedInstance(p82)) {
                    v6_50 = 2;
                } else {
                    v6_50 = 4;
                }
                v6_48 = (v6_50 | p108);
            }
        } else {
            v6_48 = (p108 | 6);
        }
        androidx.compose.runtime.MutableState v6_57;
        int v106_5 = v6_48;
        if ((p111 & 2048) == 0) {
            if ((p108 & 112) != 0) {
                v6_57 = v106_5;
            } else {
                String v17_11;
                if (!v5_25.changedInstance(p83)) {
                    v17_11 = 16;
                } else {
                    v17_11 = 32;
                }
                v6_57 = (v106_5 | v17_11);
            }
        } else {
            v6_57 = (v106_5 | 48);
        }
        if ((p111 & 4096) == 0) {
            if ((p108 & 896) == 0) {
                androidx.compose.runtime.internal.ComposableLambda v7_38;
                if (!v5_25.changedInstance(p84)) {
                    v7_38 = 128;
                } else {
                    v7_38 = 256;
                }
                v6_57 |= v7_38;
            }
        } else {
            v6_57 |= 384;
        }
        if ((p111 & 8192) == 0) {
            if ((p108 & 7168) == 0) {
                androidx.compose.runtime.internal.ComposableLambda v7_44;
                if (!v5_25.changedInstance(p85)) {
                    v7_44 = 1024;
                } else {
                    v7_44 = 2048;
                }
                v6_57 |= v7_44;
            }
        } else {
            v6_57 |= 3072;
        }
        if ((p111 & 16384) == 0) {
            if ((p108 & 57344) == 0) {
                String v17_21;
                if (!v5_25.changedInstance(p86)) {
                    v17_21 = 8192;
                } else {
                    v17_21 = 16384;
                }
                v6_57 |= v17_21;
            }
        } else {
            v6_57 |= 24576;
        }
        String v17_29;
        if ((p111 & 32768) == 0) {
            int v106_9 = v6_57;
            if ((p108 & 458752) != 0) {
                v17_29 = v106_9;
            } else {
                String v17_32;
                if (!v5_25.changedInstance(p87)) {
                    v17_32 = 65536;
                } else {
                    v17_32 = 131072;
                }
                v17_29 = (v106_9 | v17_32);
            }
        } else {
            v17_29 = (v6_57 | 196608);
        }
        int v21_28;
        if ((p111 & 65536) == 0) {
            if ((p108 & 3670016) == 0) {
                if (!v5_25.changedInstance(p88)) {
                    v21_28 = 524288;
                    v17_29 |= v21_28;
                } else {
                    v21_28 = 1048576;
                }
            }
        } else {
            v21_28 = 1572864;
        }
        int v21_34;
        if ((p111 & 131072) == 0) {
            if ((p108 & 29360128) == 0) {
                if (!v5_25.changedInstance(p89)) {
                    v21_34 = 4194304;
                    v17_29 |= v21_34;
                } else {
                    v21_34 = 8388608;
                }
            }
        } else {
            v21_34 = 12582912;
        }
        androidx.compose.runtime.MutableState v6_84;
        if ((p111 & 262144) == 0) {
            v6_84 = p90;
            if ((p108 & 234881024) == 0) {
                int v21_40;
                if (!v5_25.changedInstance(p90)) {
                    v21_40 = 33554432;
                } else {
                    v21_40 = 67108864;
                }
                v17_29 |= v21_40;
            }
        } else {
            v17_29 |= 100663296;
            v6_84 = p90;
        }
        androidx.compose.runtime.internal.ComposableLambda v7_51;
        if ((p111 & 524288) == 0) {
            v7_51 = p91;
            if ((p108 & 1879048192) == 0) {
                int v21_47;
                if (!v5_25.changedInstance(p91)) {
                    v21_47 = 268435456;
                } else {
                    v21_47 = 536870912;
                }
                v17_29 |= v21_47;
            }
        } else {
            v17_29 |= 805306368;
            v7_51 = p91;
        }
        int v13_3 = v17_29;
        String v17_40;
        kotlin.jvm.functions.Function0 v8_23;
        if ((p111 & 1048576) == 0) {
            v8_23 = p92;
            if ((p109 & 14) != 0) {
                v17_40 = p109;
            } else {
                String v17_42;
                if (!v5_25.changedInstance(p92)) {
                    v17_42 = 2;
                } else {
                    v17_42 = 4;
                }
                v17_40 = (p109 | v17_42);
            }
        } else {
            v17_40 = (p109 | 6);
            v8_23 = p92;
        }
        if ((p111 & 2097152) == 0) {
            if ((p109 & 112) == 0) {
                int v21_53;
                if (!v5_25.changedInstance(p93)) {
                    v21_53 = 16;
                } else {
                    v21_53 = 32;
                }
                v17_40 |= v21_53;
            }
        } else {
            v17_40 |= 48;
        }
        int v10_46 = v17_40;
        boolean v0_102;
        int v10_47;
        if ((p111 & 4194304) == 0) {
            String v17_45 = v10_46;
            v10_47 = p109;
            if ((p109 & 896) == 0) {
                int v21_55;
                if (!v5_25.changedInstance(p94)) {
                    v21_55 = 128;
                } else {
                    v21_55 = 256;
                }
                v17_45 |= v21_55;
            }
            v0_102 = v17_45;
        } else {
            v0_102 = (v10_46 | 384);
            v10_47 = p109;
        }
        boolean v0_105;
        if ((p111 & 8388608) == 0) {
            String v17_48 = v0_102;
            if ((v10_47 & 7168) == 0) {
                int v21_57;
                if (!v5_25.changedInstance(p95)) {
                    v21_57 = 1024;
                } else {
                    v21_57 = 2048;
                }
                v17_48 |= v21_57;
            }
            v0_105 = v17_48;
        } else {
            v0_105 = (v0_102 | 3072);
        }
        String v17_53;
        if ((p111 & 16777216) == 0) {
            if ((v10_47 & 57344) != 0) {
                v17_53 = v0_105;
            } else {
                int v21_59;
                if (!v5_25.changedInstance(p96)) {
                    v21_59 = 8192;
                } else {
                    v21_59 = 16384;
                }
                v17_53 = (v0_105 | v21_59);
            }
        } else {
            v0_105 |= 24576;
        }
        if ((p111 & 33554432) == 0) {
            if ((v10_47 & 458752) == 0) {
                int v21_65;
                if (!v5_25.changedInstance(p97)) {
                    v21_65 = 65536;
                } else {
                    v21_65 = 131072;
                }
                v17_53 |= v21_65;
            }
        } else {
            v17_53 |= 196608;
        }
        if ((p111 & 67108864) == 0) {
            if ((v10_47 & 3670016) == 0) {
                int v21_72;
                if (!v5_25.changedInstance(p98)) {
                    v21_72 = 524288;
                } else {
                    v21_72 = 1048576;
                }
                v17_53 |= v21_72;
            }
        } else {
            v17_53 |= 1572864;
        }
        boolean v0_109;
        if ((p111 & 134217728) == 0) {
            v0_109 = p99;
            if ((v10_47 & 29360128) == 0) {
                int v21_79;
                if (!v5_25.changedInstance(p99)) {
                    v21_79 = 4194304;
                } else {
                    v21_79 = 8388608;
                }
                v17_53 |= v21_79;
            }
        } else {
            v17_53 |= 12582912;
            v0_109 = p99;
        }
        if ((p111 & 268435456) == 0) {
            if ((v10_47 & 234881024) == 0) {
                int v21_86;
                if (!v5_25.changedInstance(p100)) {
                    v21_86 = 33554432;
                } else {
                    v21_86 = 67108864;
                }
                v17_53 |= v21_86;
            }
        } else {
            v17_53 |= 100663296;
        }
        int v21_89 = (p111 & 536870912);
        if (v21_89 == 0) {
            if ((p109 & 1879048192) == 0) {
                int v22_19;
                if (!v5_25.changedInstance(p101)) {
                    v22_19 = 268435456;
                } else {
                    v22_19 = 536870912;
                }
                v17_53 |= v22_19;
            }
        } else {
            v17_53 |= 805306368;
        }
        int v10_51;
        int v22_22;
        int v41 = v17_53;
        String v17_55 = (p111 & 1073741824);
        if (v17_55 == null) {
            v10_51 = p110;
            if ((p110 & 14) != 0) {
                v22_22 = p110;
            } else {
                int v22_24;
                if (!v5_25.changedInstance(p102)) {
                    v22_24 = 2;
                } else {
                    v22_24 = 4;
                }
                v22_22 = (p110 | v22_24);
            }
        } else {
            v10_51 = p110;
            v22_22 = (p110 | 6);
        }
        kotlin.jvm.functions.Function0 v23_12 = (p112 & 1);
        if (v23_12 == null) {
            if ((v10_51 & 112) == 0) {
                if (v5_25.changed(p103)) {
                    v19_19 = 32;
                }
                v22_22 |= v19_19;
            }
        } else {
            v22_22 |= 48;
        }
        kotlin.jvm.functions.Function1 v15_8;
        kotlin.jvm.functions.Function1 v15_6 = v22_22;
        kotlin.jvm.functions.Function0 v19_20 = (p112 & 2);
        if (v19_20 == null) {
            String v20_18 = v15_6;
            if ((v10_51 & 896) != 0) {
                v15_8 = v20_18;
            } else {
                if (!v5_25.changedInstance(p104)) {
                    v18_23 = 128;
                }
                v15_8 = (v20_18 | v18_23);
            }
        } else {
            v15_8 = (v15_6 | 384);
        }
        kotlin.jvm.functions.Function1 v15_12;
        kotlin.jvm.functions.Function0 v18_25 = (p112 & 4);
        if (v18_25 == null) {
            String v20_19 = v15_8;
            if ((v10_51 & 7168) == 0) {
                int v22_27;
                if (!v5_25.changed(p105)) {
                    v22_27 = 1024;
                } else {
                    v22_27 = 2048;
                }
                v20_19 |= v22_27;
            }
            v15_12 = v20_19;
        } else {
            v15_12 = (v15_8 | 3072);
        }
        if (((v11_8 & 1533916891) == 306783378) && (((1533916891 & v13_3) == 306783378) && (((v41 & 1533916891) == 306783378) && (((v15_12 & 5851) == 1170) && (v5_25.getSkipping()))))) {
            v5_25.skipToGroupEnd();
            kotlin.jvm.functions.Function1 v15_2 = p96;
            kotlin.jvm.functions.Function1 v30_5 = p101;
            kotlin.jvm.functions.Function0 v31_4 = p102;
            int v32_2 = p103;
            kotlin.jvm.functions.Function0 v33_1 = p104;
            int v34_1 = p105;
            kotlin.jvm.functions.Function0 v9_7 = v5_25;
        } else {
            kotlin.jvm.functions.Function1 v42;
            if (v21_89 == 0) {
                v42 = p101;
            } else {
                v42 = com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$1.a;
            }
            kotlin.jvm.functions.Function0 v43;
            if (v17_55 == null) {
                v43 = p102;
            } else {
                v43 = com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$2.a;
            }
            int v44;
            if (v23_12 == null) {
                v44 = p103;
            } else {
                v44 = 0;
            }
            kotlin.jvm.functions.Function0 v45;
            if (v19_20 == null) {
                v45 = p104;
            } else {
                v45 = com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$3.a;
            }
            boolean v46;
            if (v18_25 == null) {
                v46 = p105;
            } else {
                v46 = 1;
            }
            int v29_11;
            if (!androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                v29_11 = 0;
            } else {
                v29_11 = 0;
                androidx.compose.runtime.ComposerKt.traceEventStart(-1431136889, v11_8, v13_3, "com.yunke.helper.ui.newMain.material.screen.MaterialLibraryContent (MaterialLibraryScreen.kt:256)");
            }
            v5_25.startReplaceableGroup(-492369756);
            int v10_58 = v5_25.rememberedValue();
            String v17_59 = androidx.compose.runtime.Composer.Companion;
            kotlin.jvm.functions.Function1 v30_6 = v11_8;
            if (v10_58 == v17_59.getEmpty()) {
                v10_58 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(0, 0, 2, 0);
                v5_25.updateRememberedValue(v10_58);
            }
            v5_25.endReplaceableGroup();
            String v3_44 = ((androidx.compose.runtime.MutableState) v10_58);
            v5_25.startReplaceableGroup(511388516);
            kotlin.jvm.functions.Function0 v19_22 = (v5_25.changed(p84) | v5_25.changed(p89));
            kotlin.jvm.functions.Function1 v11_22 = v5_25.rememberedValue();
            if ((v19_22 != null) || (v11_22 == v17_59.getEmpty())) {
                v11_22 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$onCardAction$1$1(p89, p84, v3_44);
                v5_25.updateRememberedValue(v11_22);
            }
            v5_25.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v33_3 = ((kotlin.jvm.functions.Function2) v11_22);
            v5_25.startReplaceableGroup(511388516);
            int v10_63 = (v5_25.changed(p84) | v5_25.changed(v6_84));
            kotlin.jvm.functions.Function1 v11_25 = v5_25.rememberedValue();
            if ((v10_63 != 0) || (v11_25 == v17_59.getEmpty())) {
                v11_25 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$onDownload$1$1(v6_84, p84);
                v5_25.updateRememberedValue(v11_25);
            }
            v5_25.endReplaceableGroup();
            int v34_3 = ((kotlin.jvm.functions.Function1) v11_25);
            v5_25.startReplaceableGroup(511388516);
            int v10_67 = (v5_25.changed(p84) | v5_25.changed(v7_51));
            kotlin.jvm.functions.Function1 v11_28 = v5_25.rememberedValue();
            if ((v10_67 != 0) || (v11_28 == v17_59.getEmpty())) {
                v11_28 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$onShareMomentsAction$1$1(v7_51, p84);
                v5_25.updateRememberedValue(v11_28);
            }
            v5_25.endReplaceableGroup();
            int v35_3 = ((kotlin.jvm.functions.Function1) v11_28);
            v5_25.startReplaceableGroup(511388516);
            int v10_71 = (v5_25.changed(p84) | v5_25.changed(v8_23));
            kotlin.jvm.functions.Function1 v11_31 = v5_25.rememberedValue();
            if ((v10_71 != 0) || (v11_31 == v17_59.getEmpty())) {
                v11_31 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$onForwardAction$1$1(v8_23, p84);
                v5_25.updateRememberedValue(v11_31);
            }
            kotlin.jvm.functions.Function0 v37_2;
            v5_25.endReplaceableGroup();
            int v36_3 = ((kotlin.jvm.functions.Function1) v11_31);
            v5_25.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v11_33 = v5_25.rememberedValue();
            if (v11_33 != v17_59.getEmpty()) {
                v37_2 = v3_44;
                int v10 = 2;
            } else {
                v37_2 = v3_44;
                v11_33 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(0, 0, 2, 0);
                v5_25.updateRememberedValue(v11_33);
            }
            int v10_77;
            v5_25.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v11_34 = ((androidx.compose.runtime.MutableState) v11_33);
            v5_25.startReplaceableGroup(-492369756);
            String v3_47 = v5_25.rememberedValue();
            if (v3_47 != v17_59.getEmpty()) {
                v10_77 = 2;
            } else {
                v10_77 = 2;
                v3_47 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Integer.valueOf(v29_11), 0, 2, 0);
                v5_25.updateRememberedValue(v3_47);
            }
            v5_25.endReplaceableGroup();
            String v3_49 = ((androidx.compose.runtime.MutableState) v3_47);
            v5_25.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function2 v4_34 = v5_25.rememberedValue();
            if (v4_34 == v17_59.getEmpty()) {
                v4_34 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(0, 0, v10_77, 0);
                v5_25.updateRememberedValue(v4_34);
            }
            v5_25.endReplaceableGroup();
            kotlin.jvm.functions.Function2 v4_35 = ((androidx.compose.runtime.MutableState) v4_34);
            v5_25.startReplaceableGroup(-492369756);
            androidx.compose.runtime.MutableState v6_96 = v5_25.rememberedValue();
            if (v6_96 == v17_59.getEmpty()) {
                v6_96 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$onMessageMediaClick$1$1(v11_34, v3_49, v4_35);
                v5_25.updateRememberedValue(v6_96);
            }
            v5_25.endReplaceableGroup();
            int v38_4 = ((kotlin.jvm.functions.Function1) v6_96);
            v5_25.startReplaceableGroup(-492369756);
            androidx.compose.runtime.MutableState v6_98 = v5_25.rememberedValue();
            if (v6_98 == v17_59.getEmpty()) {
                v6_98 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$onImagesClick$1$1(v11_34, v3_49);
                v5_25.updateRememberedValue(v6_98);
            }
            v5_25.endReplaceableGroup();
            int v39_3 = ((kotlin.jvm.functions.Function2) v6_98);
            v5_25.startReplaceableGroup(-492369756);
            androidx.compose.runtime.MutableState v6_100 = v5_25.rememberedValue();
            if (v6_100 == v17_59.getEmpty()) {
                v6_100 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$onVideoClick$1$1(v4_35);
                v5_25.updateRememberedValue(v6_100);
            }
            int v47_1;
            v5_25.endReplaceableGroup();
            int v40_4 = ((kotlin.jvm.functions.Function1) v6_100);
            v5_25.startReplaceableGroup(-492369756);
            androidx.compose.runtime.MutableState v6_102 = v5_25.rememberedValue();
            if (v6_102 != v17_59.getEmpty()) {
                v47_1 = v3_49;
            } else {
                v47_1 = v3_49;
                v6_102 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(0, 0, 2, 0);
                v5_25.updateRememberedValue(v6_102);
            }
            v5_25.endReplaceableGroup();
            String v3_52 = ((androidx.compose.runtime.MutableState) v6_102);
            v5_25.startReplaceableGroup(1157296644);
            int v10_87 = v5_25.changed(v0_109);
            androidx.compose.runtime.MutableState v6_104 = v5_25.rememberedValue();
            if ((v10_87 != 0) || (v6_104 == v17_59.getEmpty())) {
                v6_104 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$onGroupDeleteRequest$1$1(v0_109, v3_52);
                v5_25.updateRememberedValue(v6_104);
            }
            v5_25.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v49_1 = ((kotlin.jvm.functions.Function1) v6_104);
            androidx.compose.runtime.MutableState v6_106 = (v30_6 >> 21);
            v5_25.startReplaceableGroup(1157296644);
            int v10_90 = v5_25.changed(p79);
            boolean v0_110 = v5_25.rememberedValue();
            if ((v10_90 != 0) || (v0_110 == v17_59.getEmpty())) {
                v0_110 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$4$1(p79);
                v5_25.updateRememberedValue(v0_110);
            }
            boolean v0_113;
            v5_25.endReplaceableGroup();
            int v10_92 = (v30_6 >> 9);
            androidx.compose.runtime.MutableState v50 = v3_52;
            androidx.activity.compose.BackHandlerKt.BackHandler(p75, ((kotlin.jvm.functions.Function0) v0_110), v5_25, (v10_92 & 14), v29_11);
            if (!p75) {
                v0_113 = p73;
            } else {
                v0_113 = p74;
            }
            int v51;
            StringBuilder v2_47 = v0_113.getLoadState().getRefresh();
            if (v0_113.getItemCount() != 0) {
                v51 = 0;
            } else {
                v51 = 1;
            }
            com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel v101_8 = v0_113;
            boolean v0_114 = (v13_3 >> 9);
            String v3_57 = com.yunke.helper.compose.components.PagingComponentsKt.rememberPagingPullRefreshState(v101_8, p86, 0, v5_25, (androidx.paging.compose.LazyPagingItems.$stable | (v0_114 & 112)), 4);
            androidx.compose.runtime.MutableState v52 = v11_34;
            kotlin.jvm.functions.Function1 v11_35 = v101_8;
            kotlin.jvm.functions.Function0 v12_4 = v3_57.a();
            boolean v53 = v3_57.b();
            v5_25.startReplaceableGroup(-492369756);
            String v3_59 = v5_25.rememberedValue();
            androidx.compose.runtime.MutableState v54 = v4_35;
            if (v3_59 == v17_59.getEmpty()) {
                v3_59 = androidx.compose.runtime.SnapshotStateKt.mutableStateMapOf();
                v5_25.updateRememberedValue(v3_59);
            }
            com.yunke.helper.compose.theme.AppDimensions v56_1;
            v5_25.endReplaceableGroup();
            String v3_60 = ((androidx.compose.runtime.snapshots.SnapshotStateMap) v3_59);
            int v55_1 = v6_106;
            kotlin.jvm.functions.Function2 v4_38 = kotlin.TuplesKt.to(p72.F(), p72.A());
            androidx.compose.runtime.MutableState v6_109 = v3_60.get(v4_38);
            if (v6_109 != null) {
                v56_1 = v10_92;
            } else {
                v56_1 = v10_92;
                v6_109 = new androidx.compose.foundation.lazy.LazyListState(0, 0, 3, 0);
                v3_60.put(v4_38, v6_109);
            }
            androidx.compose.runtime.MutableState v6_111 = ((androidx.compose.foundation.lazy.LazyListState) v6_109);
            v5_25.startReplaceableGroup(-492369756);
            androidx.compose.runtime.internal.ComposableLambda v7_54 = v5_25.rememberedValue();
            if (v7_54 == v17_59.getEmpty()) {
                v7_54 = androidx.compose.runtime.SnapshotStateKt.mutableStateMapOf();
                v5_25.updateRememberedValue(v7_54);
            }
            int v105_8;
            v5_25.endReplaceableGroup();
            androidx.compose.runtime.internal.ComposableLambda v7_55 = ((androidx.compose.runtime.snapshots.SnapshotStateMap) v7_54);
            v5_25.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v8_26 = v5_25.rememberedValue();
            if (v8_26 != v17_59.getEmpty()) {
                v105_8 = v6_111;
            } else {
                v105_8 = v6_111;
                v8_26 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(0, 0, 2, 0);
                v5_25.updateRememberedValue(v8_26);
            }
            v5_25.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v8_27 = ((androidx.compose.runtime.MutableState) v8_26);
            androidx.compose.runtime.MutableState v6_113 = new Object[] {v8_27, v4_38, v3_60, v7_55});
            v5_25.startReplaceableGroup(-568225417);
            int v10_44 = 0;
            int v16_27 = 0;
            while (v10_44 < 4) {
                v16_27 |= v5_25.changed(v6_113[v10_44]);
                v10_44++;
            }
            androidx.compose.runtime.MutableState v6_115 = v5_25.rememberedValue();
            if ((v16_27 != 0) || (v6_115 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v6_115 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$5$1(v8_27, v4_38, v3_60, v7_55);
                v5_25.updateRememberedValue(v6_115);
            }
            v5_25.endReplaceableGroup();
            androidx.compose.runtime.EffectsKt.SideEffect(((kotlin.jvm.functions.Function0) v6_115), v5_25, 0);
            int v103_6 = v4_38;
            int v57 = v105_8;
            androidx.compose.runtime.EffectsKt.LaunchedEffect(v103_6, new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$6(v7_55, v103_6, p73, v105_8, 0), v5_25, 64);
            String v3_65 = androidx.compose.foundation.lazy.LazyListStateKt.rememberLazyListState(0, 0, v5_25, 0, 3);
            kotlin.jvm.functions.Function2 v4_41 = Integer.valueOf(p72.y());
            v5_25.startReplaceableGroup(511388516);
            androidx.compose.runtime.MutableState v6_121 = (v5_25.changed(p72) | v5_25.changed(v3_65));
            androidx.compose.runtime.internal.ComposableLambda v7_57 = v5_25.rememberedValue();
            if ((v6_121 != null) || (v7_57 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v7_57 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$7$1(p72, v3_65, 0);
                v5_25.updateRememberedValue(v7_57);
            }
            v5_25.endReplaceableGroup();
            androidx.compose.runtime.EffectsKt.LaunchedEffect(v4_41, ((kotlin.jvm.functions.Function2) v7_57), v5_25, 64);
            v5_25.startReplaceableGroup(1157296644);
            androidx.compose.runtime.internal.ComposableLambda v7_60 = v5_25.changed(v11_35);
            kotlin.jvm.functions.Function0 v8_29 = v5_25.rememberedValue();
            if ((v7_60 != null) || (v8_29 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                androidx.compose.runtime.internal.ComposableLambda v7_64;
                if (v11_35.getItemCount() <= 0) {
                    v7_64 = 0;
                } else {
                    v7_64 = 1;
                }
                androidx.compose.runtime.internal.ComposableLambda v7_66 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(v7_64), 0, 2, 0);
                v5_25.updateRememberedValue(v7_66);
                v8_29 = v7_66;
            }
            v5_25.endReplaceableGroup();
            androidx.compose.runtime.MutableState v6_129 = ((androidx.compose.runtime.MutableState) v8_29);
            if (((v11_35.getLoadState().getRefresh() instanceof androidx.paging.LoadState$Loading)) || (((v11_35.getLoadState().getRefresh() instanceof androidx.paging.LoadState$Error)) || (v11_35.getItemCount() > 0))) {
                com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryContent$lambda$55(v6_129, 1);
            }
            int v16_0;
            if (!p75) {
                v16_0 = com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.emptySpec(p72);
            } else {
                androidx.compose.runtime.internal.ComposableLambda v7_2 = p72.E();
                kotlin.jvm.functions.Function0 v8_1 = new StringBuilder();
                v8_1.append("未找到“");
                v8_1.append(v7_2);
                v8_1.append("”相关素材");
                v16_0 = new com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec(v8_1.toString(), 0, 0, 0, 6, 0);
            }
            kotlin.jvm.functions.Function0 v59;
            com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec v58 = v16_0;
            v5_25.startReplaceableGroup(1616334026);
            if (!p75) {
                androidx.compose.runtime.internal.ComposableLambda v7_5 = p72.F();
                v5_25.startReplaceableGroup(1618982084);
                androidx.compose.runtime.internal.ComposableLambda v7_8 = ((v5_25.changed(v7_5) | v5_25.changed(p80)) | v5_25.changed(p88));
                int v10_2 = v5_25.rememberedValue();
                if ((v7_8 != null) || (v10_2 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    androidx.compose.runtime.internal.ComposableLambda v7_13;
                    if (p72.F() != com.yunke.helper.ui.newMain.material.model.MaterialViewType.h) {
                        if (p72.F() != com.yunke.helper.ui.newMain.material.model.MaterialViewType.i) {
                            v7_13 = 0;
                        } else {
                            v7_13 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$onEmptyOutlet$1$1(p80);
                        }
                    } else {
                        v7_13 = p88;
                    }
                    v5_25.updateRememberedValue(v7_13);
                    v10_2 = v7_13;
                }
                v5_25.endReplaceableGroup();
                v59 = ((kotlin.jvm.functions.Function0) v10_2);
            } else {
                v59 = 0;
            }
            v5_25.endReplaceableGroup();
            androidx.compose.runtime.internal.ComposableLambda v7_17 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.foundation.lazy.LazyListState v60 = v3_65;
            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$11$1 v1_2 = com.yunke.helper.compose.theme.AppColors.a;
            String v3_2 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v7_17, 0, 1, 0), v1_2.b3(), 0, 2, 0);
            v5_25.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v61 = androidx.compose.ui.Alignment.Companion;
            com.yunke.helper.compose.theme.AppColors v62 = v1_2;
            int v10_8 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v61.getTopStart(), 0, v5_25, 0);
            v5_25.startReplaceableGroup(-1323940314);
            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$11$1 v1_7 = ((androidx.compose.ui.unit.Density) v5_25.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel v101_2 = v3_2;
            String v3_5 = ((androidx.compose.ui.unit.LayoutDirection) v5_25.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v63 = androidx.paging.compose.LazyPagingItems.$stable;
            kotlin.jvm.functions.Function2 v4_3 = ((androidx.compose.ui.platform.ViewConfiguration) v5_25.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v64 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v65 = v6_129;
            androidx.compose.runtime.MutableState v6_0 = v64.getConstructor();
            kotlin.jvm.functions.Function0 v8_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v101_2);
            if (v5_25.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v5_25.startReusableNode();
            if (!v5_25.getInserting()) {
                v5_25.useNode();
            } else {
                v5_25.createNode(v6_0);
            }
            v5_25.disableReusing();
            androidx.compose.runtime.MutableState v6_1 = androidx.compose.runtime.Updater.constructor-impl(v5_25);
            androidx.compose.runtime.Updater.set-impl(v6_1, v10_8, v64.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_1, v1_7, v64.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_1, v3_5, v64.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_1, v4_3, v64.getSetViewConfiguration());
            v5_25.enableReusing();
            v8_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v5_25)), v5_25, Integer.valueOf(0));
            v5_25.startReplaceableGroup(2058660585);
            kotlin.jvm.functions.Function0 v23_0 = v5_25;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230971, v5_25, 0), 0, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v7_17, 0, 1, 0), 0, androidx.compose.ui.layout.ContentScale.Companion.getFillWidth(), 0, 0, v23_0, 25016, 104);
            kotlin.jvm.functions.Function0 v9_3 = v23_0;
            int v5_1 = com.yunke.helper.compose.components.AppStatusBarPaddingKt.appStatusBarPadding(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v7_17, 0, 1, 0), v9_3, 6);
            v9_3.startReplaceableGroup(-483455358);
            kotlin.jvm.functions.Function0 v23_1 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            kotlin.jvm.functions.Function0 v8_9 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v23_1.getTop(), v61.getStart(), v9_3, 0);
            v9_3.startReplaceableGroup(-1323940314);
            String v3_12 = ((androidx.compose.ui.unit.Density) v9_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v10_13 = ((androidx.compose.ui.unit.LayoutDirection) v9_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.runtime.MutableState v6_11 = ((androidx.compose.ui.platform.ViewConfiguration) v9_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$11$1 v1_13 = v64.getConstructor();
            int v5_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_1);
            if (v9_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_3.startReusableNode();
            if (!v9_3.getInserting()) {
                v9_3.useNode();
            } else {
                v9_3.createNode(v1_13);
            }
            v9_3.disableReusing();
            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$11$1 v1_14 = androidx.compose.runtime.Updater.constructor-impl(v9_3);
            androidx.compose.foundation.layout.BoxScopeInstance v66 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            androidx.compose.runtime.Updater.set-impl(v1_14, v8_9, v64.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v1_14, v3_12, v64.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v1_14, v10_13, v64.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v1_14, v6_11, v64.getSetViewConfiguration());
            v9_3.enableReusing();
            v5_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_3)), v9_3, Integer.valueOf(0));
            v9_3.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialTopBar(p72.F(), p76, p87, p88, v9_3, ((v0_114 & 7168) | ((v56_1 & 112) | (v0_114 & 896))));
            boolean v0_2 = com.yunke.helper.compose.theme.AppDimensions.a;
            String v3_18 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v7_17, v0_2.Ya(), 0, 2, 0);
            v9_3.startReplaceableGroup(-483455358);
            kotlin.jvm.functions.Function2 v4_12 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v23_1.getTop(), v61.getStart(), v9_3, 0);
            v9_3.startReplaceableGroup(-1323940314);
            int v5_8 = ((androidx.compose.ui.unit.Density) v9_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v10_18 = ((androidx.compose.ui.unit.LayoutDirection) v9_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.runtime.MutableState v6_19 = ((androidx.compose.ui.platform.ViewConfiguration) v9_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            kotlin.jvm.functions.Function0 v8_12 = v64.getConstructor();
            String v3_19 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_18);
            if (v9_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_3.startReusableNode();
            if (!v9_3.getInserting()) {
                v9_3.useNode();
            } else {
                v9_3.createNode(v8_12);
            }
            boolean v0_14;
            int v16_10;
            int v67;
            String v3_22;
            int v68;
            androidx.compose.foundation.layout.BoxScopeInstance v69;
            int v48;
            int v47_0;
            v9_3.disableReusing();
            kotlin.jvm.functions.Function0 v8_13 = androidx.compose.runtime.Updater.constructor-impl(v9_3);
            com.yunke.helper.compose.theme.AppDimensions v56_0 = v0_2;
            androidx.compose.runtime.Updater.set-impl(v8_13, v4_12, v64.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_13, v5_8, v64.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_13, v10_18, v64.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_13, v6_19, v64.getSetViewConfiguration());
            v9_3.enableReusing();
            v3_19.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_3)), v9_3, Integer.valueOf(0));
            v9_3.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialSearchBar(p72.x(), p77, p78, v9_3, ((v30_6 >> 12) & 1008));
            v9_3.startReplaceableGroup(-1695029163);
            if (p75) {
                v3_22 = p82;
                v16_10 = v7_17;
                v67 = v11_35;
                v0_14 = 0;
                v48 = v47_1;
                v68 = v63;
                v69 = v66;
                v47_0 = v37_2;
            } else {
                v16_10 = v7_17;
                com.yunke.helper.ui.newMain.material.components.MaterialTabRowKt.MaterialTabRow(p72.F(), p80, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v16_10, 0, v56_0.Eb(), 0, 0, 13, 0), v9_3, ((v55_1 & 112) | 384), 0);
                if (p72.F() == com.yunke.helper.ui.newMain.material.model.MaterialViewType.j) {
                    v3_22 = p82;
                } else {
                    v67 = v11_35;
                    v0_14 = 0;
                    v48 = v47_1;
                    v68 = v63;
                    v69 = v66;
                    v47_0 = v37_2;
                    com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt.MaterialChipRow(p72.s(), p72.A(), p72.r(), p81, p82, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v16_10, 0, v56_0.Xa(), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 5)), 5, 0), v9_3, ((((v30_6 >> 18) & 7168) | 196616) | ((v13_3 << 12) & 57344)), 0);
                    v3_22 = p82;
                }
            }
            v9_3.endReplaceableGroup();
            v9_3.endReplaceableGroup();
            v9_3.endNode();
            v9_3.endReplaceableGroup();
            v9_3.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v102_4 = v16_10;
            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$11$1 v1_19 = androidx.compose.foundation.layout.ColumnScope.weight$default(androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE, v102_4, 1065353216, 0, 2, 0);
            kotlin.jvm.functions.Function2 v4_17 = v102_4;
            v9_3.startReplaceableGroup(733328855);
            int v5_14 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v61.getTopStart(), v0_14, v9_3, v0_14);
            v9_3.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.MutableState v6_37 = ((androidx.compose.ui.unit.Density) v9_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.runtime.internal.ComposableLambda v7_23 = ((androidx.compose.ui.unit.LayoutDirection) v9_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function0 v8_17 = ((androidx.compose.ui.platform.ViewConfiguration) v9_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v10_20 = v64.getConstructor();
            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$11$1 v1_20 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_19);
            if (v9_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_3.startReusableNode();
            if (!v9_3.getInserting()) {
                v9_3.useNode();
            } else {
                v9_3.createNode(v10_20);
            }
            kotlin.jvm.functions.Function0 v8_18;
            int v5_22;
            v9_3.disableReusing();
            int v10_21 = androidx.compose.runtime.Updater.constructor-impl(v9_3);
            androidx.compose.runtime.Updater.set-impl(v10_21, v5_14, v64.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_21, v6_37, v64.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_21, v7_23, v64.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_21, v8_17, v64.getSetViewConfiguration());
            v9_3.enableReusing();
            v1_20.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_3)), v9_3, Integer.valueOf(v0_14));
            v9_3.startReplaceableGroup(2058660585);
            if (!p75) {
                v8_18 = 0;
                v5_22 = com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt.pullRefresh(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v4_17, 0, 1, 0), v12_4);
            } else {
                v8_18 = 0;
                v5_22 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v4_17, 0, 1, 0);
            }
            v9_3.startReplaceableGroup(733328855);
            androidx.compose.runtime.internal.ComposableLambda v7_26 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v61.getTopStart(), v0_14, v9_3, v0_14);
            v9_3.startReplaceableGroup(-1323940314);
            int v10_25 = ((androidx.compose.ui.unit.Density) v9_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function1 v11_7 = ((androidx.compose.ui.unit.LayoutDirection) v9_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v55_0 = v0_14;
            boolean v0_23 = ((androidx.compose.ui.platform.ViewConfiguration) v9_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$11$1 v1_24 = v64.getConstructor();
            int v5_23 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_22);
            if (v9_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_3.startReusableNode();
            if (!v9_3.getInserting()) {
                v9_3.useNode();
            } else {
                v9_3.createNode(v1_24);
            }
            int v27_0;
            v9_3.disableReusing();
            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$11$1 v1_25 = androidx.compose.runtime.Updater.constructor-impl(v9_3);
            androidx.compose.runtime.Updater.set-impl(v1_25, v7_26, v64.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v1_25, v10_25, v64.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v1_25, v11_7, v64.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v1_25, v0_23, v64.getSetViewConfiguration());
            v9_3.enableReusing();
            v5_23.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_3)), v9_3, Integer.valueOf(v55_0));
            v9_3.startReplaceableGroup(2058660585);
            if ((v51 == 0) || (!(v2_47 instanceof androidx.paging.LoadState$Loading))) {
                if ((v51 == 0) || (!(v2_47 instanceof androidx.paging.LoadState$Error))) {
                    if ((v51 == 0) || (com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryContent$lambda$54(v65))) {
                        if (!p75) {
                            int v21_12 = v33_3;
                            int v22_4 = v34_3;
                            kotlin.jvm.functions.Function0 v23_2 = v35_3;
                            int v24_1 = v36_3;
                            kotlin.jvm.functions.Function0 v19_5 = v38_4;
                            int v26_0 = v46;
                            int v25_1 = v58;
                            androidx.compose.runtime.internal.ComposableLambda v7_27 = v59;
                            boolean v0_29 = v68;
                            if (p72.F() != com.yunke.helper.ui.newMain.material.model.MaterialViewType.i) {
                                String v17_6 = v57;
                                v9_3.startReplaceableGroup(246869702);
                                v27_0 = v26_0;
                                com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryList(p73, v17_6, p72.q(), v19_5, p83, v21_12, v22_4, v23_2, v24_1, v25_1, v7_27, v27_0, v9_3, (((v0_29 | 3072) | ((v30_6 >> 3) & 14)) | ((v13_3 << 9) & 57344)), ((v15_12 >> 6) & 112), 0);
                                v9_3.endReplaceableGroup();
                            } else {
                                v9_3.startReplaceableGroup(246868851);
                                com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialMomentsList(p73, v57, v21_12, v22_4, v23_2, v24_1, v39_3, v40_4, v25_1, v7_27, v26_0, v9_3, ((v0_29 | 14155776) | ((v30_6 >> 3) & 14)), ((v15_12 >> 9) & 14), 0);
                                v9_3.endReplaceableGroup();
                                v27_0 = v26_0;
                            }
                        } else {
                            v9_3.startReplaceableGroup(246867882);
                            v27_0 = v46;
                            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryList(p74, v60, p72.q(), v38_4, p83, v33_3, v34_3, v35_3, v36_3, v58, v59, v27_0, v9_3, (((v68 | 3072) | ((v30_6 >> 6) & 14)) | ((v13_3 << 9) & 57344)), ((v15_12 >> 6) & 112), 0);
                            v9_3.endReplaceableGroup();
                        }
                    } else {
                        v9_3.startReplaceableGroup(246867626);
                        androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v4_17, v8_18, 1, 0), v9_3, 6);
                        v9_3.endReplaceableGroup();
                        v27_0 = v46;
                    }
                } else {
                    v9_3.startReplaceableGroup(246866250);
                    boolean v0_43 = v61.getCenterHorizontally();
                    com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$11$1 v1_43 = v23_1.getCenter();
                    StringBuilder v2_3 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v4_17, v8_18, 1, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v9_3, 0, 1), 0, 0, 0, 14, 0), 0, 0, 0, new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$1$2$1$2(v67), 7, 0);
                    v9_3.startReplaceableGroup(-483455358);
                    boolean v0_44 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v1_43, v0_43, v9_3, 54);
                    v9_3.startReplaceableGroup(-1323940314);
                    com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$11$1 v1_46 = ((androidx.compose.ui.unit.Density) v9_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                    androidx.compose.runtime.MutableState v6_60 = ((androidx.compose.ui.unit.LayoutDirection) v9_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                    androidx.compose.runtime.internal.ComposableLambda v7_31 = ((androidx.compose.ui.platform.ViewConfiguration) v9_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                    int v10_28 = v64.getConstructor();
                    StringBuilder v2_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_3);
                    if (v9_3.getApplier() == null) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    v9_3.startReusableNode();
                    if (!v9_3.getInserting()) {
                        v9_3.useNode();
                    } else {
                        v9_3.createNode(v10_28);
                    }
                    v9_3.disableReusing();
                    int v10_29 = androidx.compose.runtime.Updater.constructor-impl(v9_3);
                    androidx.compose.runtime.Updater.set-impl(v10_29, v0_44, v64.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.set-impl(v10_29, v1_46, v64.getSetDensity());
                    androidx.compose.runtime.Updater.set-impl(v10_29, v6_60, v64.getSetLayoutDirection());
                    androidx.compose.runtime.Updater.set-impl(v10_29, v7_31, v64.getSetViewConfiguration());
                    v9_3.enableReusing();
                    v2_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_3)), v9_3, Integer.valueOf(0));
                    v9_3.startReplaceableGroup(2058660585);
                    kotlin.jvm.functions.Function0 v37_0 = v9_3;
                    androidx.compose.material3.TextKt.Text--4IGK_g("网络异常,稍后重试", 0, v62.J3(), v56_0.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v37_0, 3462, 0, 131058);
                    androidx.compose.material3.TextKt.Text--4IGK_g("点击重试", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v4_17, 0, v56_0.Se(), 0, 0, 13, 0), v62.I0(), v56_0.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v37_0, 3510, 0, 131056);
                    v9_3.endReplaceableGroup();
                    v9_3.endNode();
                    v9_3.endReplaceableGroup();
                    v9_3.endReplaceableGroup();
                    v9_3.endReplaceableGroup();
                }
            } else {
                v9_3.startReplaceableGroup(246865559);
                boolean v0_52 = v61.getCenter();
                int v10_30 = v55_0;
                com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$11$1 v1_50 = androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v4_17, v8_18, 1, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(v10_30, v9_3, v10_30, 1), 0, 0, 0, 14, 0);
                v9_3.startReplaceableGroup(733328855);
                boolean v0_53 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v0_52, v10_30, v9_3, 6);
                v9_3.startReplaceableGroup(-1323940314);
                StringBuilder v2_8 = ((androidx.compose.ui.unit.Density) v9_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                androidx.compose.runtime.MutableState v6_67 = ((androidx.compose.ui.unit.LayoutDirection) v9_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                androidx.compose.runtime.internal.ComposableLambda v7_36 = ((androidx.compose.ui.platform.ViewConfiguration) v9_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v10_32 = v64.getConstructor();
                com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$11$1 v1_51 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_50);
                if (v9_3.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v9_3.startReusableNode();
                if (!v9_3.getInserting()) {
                    v9_3.useNode();
                } else {
                    v9_3.createNode(v10_32);
                }
                v9_3.disableReusing();
                int v10_33 = androidx.compose.runtime.Updater.constructor-impl(v9_3);
                androidx.compose.runtime.Updater.set-impl(v10_33, v0_53, v64.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v10_33, v2_8, v64.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v10_33, v6_67, v64.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v10_33, v7_36, v64.getSetViewConfiguration());
                v9_3.enableReusing();
                v1_51.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_3)), v9_3, Integer.valueOf(0));
                v9_3.startReplaceableGroup(2058660585);
                androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(0, v62.I0(), 0, 0, 0, v9_3, 48, 29);
                v9_3.endReplaceableGroup();
                v9_3.endNode();
                v9_3.endReplaceableGroup();
                v9_3.endReplaceableGroup();
                v9_3.endReplaceableGroup();
            }
            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$11$1 v1_53;
            v9_3.startReplaceableGroup(1713278901);
            if (p75) {
                v1_53 = v69;
            } else {
                v1_53 = v69;
                com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt.PullRefreshIndicator-jB83MbM(v53, v12_4, v1_53.align(v4_17, v61.getTopCenter()), 0, 0, 0, v9_3, 0, 56);
            }
            androidx.compose.runtime.internal.ComposableLambda v7_40;
            v9_3.endReplaceableGroup();
            v9_3.endReplaceableGroup();
            v9_3.endNode();
            v9_3.endReplaceableGroup();
            v9_3.endReplaceableGroup();
            v9_3.startReplaceableGroup(-1695021868);
            if (!p72.r()) {
                v7_40 = 1;
            } else {
                androidx.compose.foundation.layout.BoxKt.Box(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(v1_53.matchParentSize(v4_17), v62.V1(), 0, 2, 0), v3_22, v9_3, ((v13_3 << 3) & 112)), v9_3, 0);
                androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.OffsetKt.offset-VpY3zN4$default(v1_53.align(v4_17, v61.getTopStart()), v8_18, androidx.compose.ui.unit.Dp.constructor-impl((- v56_0.db())), 1, 0), v56_0.db()), v62.V1(), com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.ExpandNotchLeftShape), v9_3, 0);
                v7_40 = 1;
                androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.OffsetKt.offset-VpY3zN4$default(v1_53.align(v4_17, v61.getTopEnd()), v8_18, androidx.compose.ui.unit.Dp.constructor-impl((- v56_0.db())), 1, 0), v56_0.db()), v62.V1(), com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.ExpandNotchRightShape), v9_3, 0);
            }
            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$11$1 v1_60;
            v9_3.endReplaceableGroup();
            v9_3.endReplaceableGroup();
            v9_3.endNode();
            v9_3.endReplaceableGroup();
            v9_3.endReplaceableGroup();
            v9_3.endReplaceableGroup();
            v9_3.endNode();
            v9_3.endReplaceableGroup();
            v9_3.endReplaceableGroup();
            boolean v0_76 = com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryContent$lambda$31(v52);
            v9_3.startReplaceableGroup(-1670310511);
            if (v0_76) {
                v1_60 = 1157296644;
                v9_3.startReplaceableGroup(1157296644);
                kotlin.jvm.functions.Function1 v11_17 = v52;
                StringBuilder v2_18 = v9_3.changed(v11_17);
                kotlin.jvm.functions.Function2 v4_19 = v9_3.rememberedValue();
                if ((v2_18 != null) || (v4_19 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v4_19 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$2$1$1(v11_17);
                    v9_3.updateRememberedValue(v4_19);
                }
                v9_3.endReplaceableGroup();
                com.yunke.helper.ui.newMain.material.components.MediaViewerKt.MediaImageViewerPager(v0_76, ((kotlin.jvm.functions.Function0) v4_19), com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryContent$lambda$34(v48), v9_3, 8, 0);
            } else {
                v1_60 = 1157296644;
            }
            int v10_38;
            v9_3.endReplaceableGroup();
            boolean v0_77 = com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryContent$lambda$37(v54);
            v9_3.startReplaceableGroup(-1670310280);
            if (v0_77) {
                v9_3.startReplaceableGroup(v1_60);
                kotlin.jvm.functions.Function2 v4_22 = v54;
                StringBuilder v2_23 = v9_3.changed(v4_22);
                androidx.compose.runtime.MutableState v6_73 = v9_3.rememberedValue();
                if ((v2_23 != null) || (v6_73 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v6_73 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$3$1$1(v4_22);
                    v9_3.updateRememberedValue(v6_73);
                }
                v9_3.endReplaceableGroup();
                v10_38 = 0;
                com.yunke.helper.ui.newMain.material.components.MediaViewerKt.MediaVideoViewer(v0_77, ((kotlin.jvm.functions.Function0) v6_73), v9_3, 0);
            } else {
                v10_38 = 0;
            }
            int v16_23;
            v9_3.endReplaceableGroup();
            if (com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryContent$lambda$24(v47_0) == null) {
                v16_23 = v10_38;
            } else {
                v16_23 = v7_40;
            }
            v9_3.startReplaceableGroup(v1_60);
            boolean v0_79 = v47_0;
            StringBuilder v2_26 = v9_3.changed(v0_79);
            kotlin.jvm.functions.Function2 v4_23 = v9_3.rememberedValue();
            if ((v2_26 != null) || (v4_23 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v4_23 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$4$1(v0_79);
                v9_3.updateRememberedValue(v4_23);
            }
            v9_3.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v18_14 = ((kotlin.jvm.functions.Function0) v4_23);
            v9_3.startReplaceableGroup(511388516);
            StringBuilder v2_31 = (v9_3.changed(v0_79) | v9_3.changed(p85));
            kotlin.jvm.functions.Function2 v4_26 = v9_3.rememberedValue();
            if ((v2_31 != null) || (v4_26 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v4_26 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$5$1(p85, v0_79);
                v9_3.updateRememberedValue(v4_26);
            }
            v9_3.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v19_14 = ((kotlin.jvm.functions.Function0) v4_26);
            v9_3.startReplaceableGroup(v1_60);
            StringBuilder v2_34 = v9_3.changed(v0_79);
            kotlin.jvm.functions.Function2 v4_28 = v9_3.rememberedValue();
            if ((v2_34 != null) || (v4_28 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v4_28 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$6$1(v0_79);
                v9_3.updateRememberedValue(v4_28);
            }
            int v16_25;
            v9_3.endReplaceableGroup();
            com.yunke.helper.ui.newMain.material.components.MaterialConfirmDialogKt.MaterialConfirmDialog(v16_23, "删除后不可恢复，对应关键词将不再触发推荐。", v18_14, v19_14, "删除", "取消", ((kotlin.jvm.functions.Function0) v4_28), v9_3, 221232, 0);
            int v14_1 = v7_40;
            int v29_9 = v10_38;
            int v13_1 = v41;
            androidx.compose.runtime.internal.ComposableLambda v7_48 = v42;
            StringBuilder v2_37 = v43;
            int v10_39 = v44;
            kotlin.jvm.functions.Function1 v11_18 = v45;
            kotlin.jvm.functions.Function1 v15_1 = v9_3;
            kotlin.jvm.functions.Function0 v12_1 = v2_37;
            int v28_5 = v10_39;
            kotlin.jvm.functions.Function1 v30_4 = v11_18;
            kotlin.jvm.functions.Function1 v11_19 = v7_48;
            int v24_8 = v15_1;
            com.yunke.helper.ui.newMain.material.components.MaterialOverlayKt.MaterialOverlay-hYmLsZ8(p72.D(), p93, 0, 0, 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v15_1, -306873079, v14_1, new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$7(p72, v2_37, p97, p98, v49_1, p100, v7_48, p94, p93, v10_39, v11_18, v15_12, v13_1)), v24_8, ((v13_1 & 112) | 1572864), 60);
            kotlin.jvm.functions.Function0 v9_5 = v24_8;
            v15_2 = p96;
            kotlin.jvm.functions.Function0 v8_21 = v9_5;
            com.yunke.helper.ui.newMain.material.components.MaterialOverlayKt.MaterialOverlay-hYmLsZ8(p72.C(), p95, 0, 0, 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v9_5, -1517125454, v14_1, new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$8(p96, p95, v13_1)), v8_21, (((v13_1 >> 6) & 112) | 1572864), 60);
            v9_7 = v8_21;
            if (com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryContent$lambda$43(v50) == null) {
                v16_25 = v29_9;
            } else {
                v16_25 = v14_1;
            }
            boolean v0_88;
            boolean v0_85 = com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryContent$lambda$43(v50);
            if (!v0_85) {
                v0_88 = "";
            } else {
                com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$11$1 v1_70 = v0_85.h();
                boolean v0_86 = v0_85.f();
                StringBuilder v2_42 = new StringBuilder();
                v2_42.append("【");
                v2_42.append(v1_70);
                v2_42.append("】下还有 ");
                v2_42.append(v0_86);
                v2_42.append(" 条素材，只能删除空分组；可先把这些素材移到其他分组，再来删除。");
                v0_88 = v2_42.toString();
                if (!v0_88) {
                }
            }
            String v17_28 = v0_88;
            v9_7.startReplaceableGroup(1157296644);
            androidx.compose.runtime.MutableState v6_79 = v50;
            boolean v0_89 = v9_7.changed(v6_79);
            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$11$1 v1_72 = v9_7.rememberedValue();
            if ((v0_89) || (v1_72 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v1_72 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$10$1(v6_79);
                v9_7.updateRememberedValue(v1_72);
            }
            v9_7.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v18_17 = ((kotlin.jvm.functions.Function0) v1_72);
            v9_7.startReplaceableGroup(1157296644);
            boolean v0_92 = v9_7.changed(v6_79);
            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$11$1 v1_74 = v9_7.rememberedValue();
            if ((v0_92) || (v1_74 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v1_74 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$8$11$1(v6_79);
                v9_7.updateRememberedValue(v1_74);
            }
            v9_7.endReplaceableGroup();
            com.yunke.helper.ui.newMain.material.components.MaterialConfirmDialogKt.MaterialConfirmDialog(v16_25, v17_28, v18_17, ((kotlin.jvm.functions.Function0) v1_74), "知道了", 0, 0, v9_7, 1794048, 0);
            v9_7.endReplaceableGroup();
            v9_7.endNode();
            v9_7.endReplaceableGroup();
            v9_7.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v31_4 = v12_1;
            v34_1 = v27_0;
            v32_2 = v28_5;
            v33_1 = v30_4;
            v30_5 = v11_19;
        }
        boolean v0_96 = v9_7.endRestartGroup();
        if (v0_96) {
            v0_96.updateScope(new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryContent$9(p72, p73, p74, p75, p76, p77, p78, p79, p80, p81, p82, p83, p84, p85, p86, p87, p88, p89, p90, p91, p92, p93, p94, p95, v15_2, p97, p98, p99, p100, v30_5, v31_4, v32_2, v33_1, v34_1, p107, p108, p109, p110, p111, p112));
            return;
        } else {
            return;
        }
    }

    private static final String MaterialLibraryContent$lambda$24(androidx.compose.runtime.MutableState p0)
    {
        return ((String) p0.getValue());
    }

    private static final void MaterialLibraryContent$lambda$25(androidx.compose.runtime.MutableState p0, String p1)
    {
        p0.setValue(p1);
        return;
    }

    private static final java.util.List MaterialLibraryContent$lambda$31(androidx.compose.runtime.MutableState p0)
    {
        return ((java.util.List) p0.getValue());
    }

    private static final void MaterialLibraryContent$lambda$32(androidx.compose.runtime.MutableState p0, java.util.List p1)
    {
        p0.setValue(p1);
        return;
    }

    private static final int MaterialLibraryContent$lambda$34(androidx.compose.runtime.MutableState p0)
    {
        return ((Number) p0.getValue()).intValue();
    }

    private static final void MaterialLibraryContent$lambda$35(androidx.compose.runtime.MutableState p0, int p1)
    {
        p0.setValue(Integer.valueOf(p1));
        return;
    }

    private static final com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel MaterialLibraryContent$lambda$37(androidx.compose.runtime.MutableState p0)
    {
        return ((com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel) p0.getValue());
    }

    private static final void MaterialLibraryContent$lambda$38(androidx.compose.runtime.MutableState p0, com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p1)
    {
        p0.setValue(p1);
        return;
    }

    private static final com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel MaterialLibraryContent$lambda$43(androidx.compose.runtime.MutableState p0)
    {
        return ((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) p0.getValue());
    }

    private static final void MaterialLibraryContent$lambda$44(androidx.compose.runtime.MutableState p0, com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel p1)
    {
        p0.setValue(p1);
        return;
    }

    private static final boolean MaterialLibraryContent$lambda$54(androidx.compose.runtime.MutableState p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final void MaterialLibraryContent$lambda$55(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        p0.setValue(Boolean.valueOf(p1));
        return;
    }

    private static final void MaterialLibraryEmptyState(com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec p36, kotlin.jvm.functions.Function0 p37, androidx.compose.runtime.Composer p38, int p39)
    {
        int v3_0;
        int v2_9 = p38.startRestartGroup(998036572);
        if ((p39 & 14) != 0) {
            v3_0 = p39;
        } else {
            int v3_2;
            if (!v2_9.changed(p36)) {
                v3_2 = 2;
            } else {
                v3_2 = 4;
            }
            v3_0 = (v3_2 | p39);
        }
        if ((p39 & 112) == 0) {
            int v6_5;
            if (!v2_9.changedInstance(p37)) {
                v6_5 = 16;
            } else {
                v6_5 = 32;
            }
            v3_0 |= v6_5;
        }
        if (((v3_0 & 91) == 18) && (v2_9.getSkipping())) {
            v2_9.skipToGroupEnd();
            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryEmptyState$2 v30_2 = v2_9;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(998036572, p39, -1, "com.yunke.helper.ui.newMain.material.screen.MaterialLibraryEmptyState (MaterialLibraryScreen.kt:1125)");
            }
            boolean v1_15 = androidx.compose.ui.Alignment.Companion.getCenterHorizontally();
            int v3_10 = androidx.compose.ui.Modifier.Companion;
            int v6_10 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v3_10, 0, 1, 0);
            v2_9.startReplaceableGroup(-483455358);
            boolean v1_16 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v1_15, v2_9, 48);
            v2_9.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v10_16 = ((androidx.compose.ui.unit.Density) v2_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v11_11 = ((androidx.compose.ui.unit.LayoutDirection) v2_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_6 = ((androidx.compose.ui.platform.ViewConfiguration) v2_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v13_7 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v14_4 = v13_7.getConstructor();
            int v6_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_10);
            if (v2_9.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v2_9.startReusableNode();
            if (!v2_9.getInserting()) {
                v2_9.useNode();
            } else {
                v2_9.createNode(v14_4);
            }
            boolean v1_6;
            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryEmptyState$2 v30_0;
            v2_9.disableReusing();
            int v14_5 = androidx.compose.runtime.Updater.constructor-impl(v2_9);
            androidx.compose.runtime.Updater.set-impl(v14_5, v1_16, v13_7.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_5, v10_16, v13_7.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_5, v11_11, v13_7.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_5, v12_6, v13_7.getSetViewConfiguration());
            v2_9.enableReusing();
            v6_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v2_9)), v2_9, Integer.valueOf(0));
            v2_9.startReplaceableGroup(2058660585);
            v2_9.startReplaceableGroup(2083442516);
            if (!p36.i()) {
                v30_0 = v2_9;
                v1_6 = 0;
            } else {
                int v6_0 = com.yunke.helper.compose.theme.AppDimensions.a;
                v1_6 = 0;
                int v16_1 = v2_9;
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231514, v2_9, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v3_10, v6_0.d8(), v6_0.b8()), 0, 0, 0, 0, v16_1, 440, 120);
                v30_0 = v16_1;
            }
            androidx.compose.ui.Modifier v35;
            androidx.compose.ui.Modifier v10_3;
            v30_0.endReplaceableGroup();
            int v2_0 = p36.g();
            int v6_2 = com.yunke.helper.compose.theme.AppColors.a;
            int v16_2 = v6_2.S0();
            com.yunke.helper.compose.theme.AppDimensions v34 = com.yunke.helper.compose.theme.AppDimensions.a;
            long v18_1 = v34.xg();
            if (!p36.i()) {
                v35 = v3_10;
                v10_3 = v35;
            } else {
                String v9_2 = v3_10;
                v35 = v9_2;
                v10_3 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v9_2, 0, v34.c8(), 0, 0, 13, 0);
            }
            boolean v1_9;
            androidx.compose.material3.TextKt.Text--4IGK_g(v2_0, v10_3, v16_2, v18_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v30_0, 3456, 0, 131056);
            int v2_1 = v30_0;
            int v3_4 = p36.j();
            v2_1.startReplaceableGroup(2083443338);
            if (v3_4 != 0) {
                com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryEmptyState$2 v30_1 = v2_1;
                androidx.compose.material3.TextKt.Text--4IGK_g(v3_4, androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v35, 0, v34.uf(), 0, 0, 13, 0), v34.jf(), 0, 2, v1_6), v6_2.J3(), v34.wg(), 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(androidx.compose.ui.text.style.TextAlign.Companion.getCenter-e0LSkKk()), 0, 0, 0, 0, 0, 0, 0, v30_1, 3504, 0, 130544);
                v1_9 = v30_1;
            } else {
                v1_9 = v2_1;
            }
            v1_9.endReplaceableGroup();
            v1_9.startReplaceableGroup(-2056627309);
            if ((p36.h() == null) || (p37 == null)) {
                v30_2 = v1_9;
            } else {
                v30_2 = v1_9;
                androidx.compose.material3.TextKt.Text--4IGK_g(p36.h(), androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v35, 0, v34.Se(), 0, 0, 13, 0), 0, 0, 0, p37, 7, 0), v6_2.I0(), v34.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v30_2, 3456, 0, 131056);
            }
            v30_2.endReplaceableGroup();
            v30_2.endReplaceableGroup();
            v30_2.endNode();
            v30_2.endReplaceableGroup();
            v30_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_13 = v30_2.endRestartGroup();
        if (v1_13) {
            v1_13.updateScope(new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryEmptyState$2(p36, p37, p39));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialLibraryList(androidx.paging.compose.LazyPagingItems p31, androidx.compose.foundation.lazy.LazyListState p32, String p33, kotlin.jvm.functions.Function1 p34, kotlin.jvm.functions.Function1 p35, kotlin.jvm.functions.Function2 p36, kotlin.jvm.functions.Function1 p37, kotlin.jvm.functions.Function1 p38, kotlin.jvm.functions.Function1 p39, com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec p40, kotlin.jvm.functions.Function0 p41, boolean p42, androidx.compose.runtime.Composer p43, int p44, int p45, int p46)
    {
        kotlin.jvm.functions.Function1 v4_0;
        com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec v10_1 = p43.startRestartGroup(-1145993807);
        if ((p46 & 1) == 0) {
            if ((p44 & 14) != 0) {
                v4_0 = p44;
            } else {
                kotlin.jvm.functions.Function1 v4_2;
                if (!v10_1.changed(p31)) {
                    v4_2 = 2;
                } else {
                    v4_2 = 4;
                }
                v4_0 = (v4_2 | p44);
            }
        } else {
            v4_0 = (p44 | 6);
        }
        kotlin.jvm.functions.Function1 v5_3;
        if ((p46 & 2) == 0) {
            if ((p44 & 112) != 0) {
                v5_3 = p32;
            } else {
                kotlin.jvm.functions.Function1 v8_3;
                v5_3 = p32;
                if (!v10_1.changed(p32)) {
                    v8_3 = 16;
                } else {
                    v8_3 = 32;
                }
                v4_0 |= v8_3;
            }
        } else {
            v4_0 |= 48;
        }
        kotlin.jvm.functions.Function1 v8_6;
        if ((p46 & 4) == 0) {
            if ((p44 & 896) != 0) {
                v8_6 = p33;
            } else {
                kotlin.jvm.functions.Function1 v9_3;
                v8_6 = p33;
                if (!v10_1.changed(p33)) {
                    v9_3 = 128;
                } else {
                    v9_3 = 256;
                }
                v4_0 |= v9_3;
            }
        } else {
            v4_0 |= 384;
        }
        kotlin.jvm.functions.Function1 v9_6;
        if ((p46 & 8) == 0) {
            if ((p44 & 7168) != 0) {
                v9_6 = p34;
            } else {
                kotlin.jvm.functions.Function0 v11_3;
                v9_6 = p34;
                if (!v10_1.changedInstance(p34)) {
                    v11_3 = 1024;
                } else {
                    v11_3 = 2048;
                }
                v4_0 |= v11_3;
            }
        } else {
            v4_0 |= 3072;
        }
        kotlin.jvm.functions.Function0 v11_7;
        if ((p46 & 16) == 0) {
            if ((57344 & p44) != 0) {
                v11_7 = p35;
            } else {
                boolean v12_3;
                v11_7 = p35;
                if (!v10_1.changedInstance(p35)) {
                    v12_3 = 8192;
                } else {
                    v12_3 = 16384;
                }
                v4_0 |= v12_3;
            }
        } else {
            v4_0 |= 24576;
        }
        boolean v12_7;
        if ((p46 & 32) == 0) {
            if ((458752 & p44) != 0) {
                v12_7 = p36;
            } else {
                int v14_4;
                v12_7 = p36;
                if (!v10_1.changedInstance(p36)) {
                    v14_4 = 65536;
                } else {
                    v14_4 = 131072;
                }
                v4_0 |= v14_4;
            }
        } else {
            v4_0 |= 196608;
        }
        int v14_1;
        if ((p46 & 64) == 0) {
            if ((3670016 & p44) != 0) {
                v14_1 = p37;
            } else {
                com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryList$1 v16_0;
                v14_1 = p37;
                if (!v10_1.changedInstance(p37)) {
                    v16_0 = 524288;
                } else {
                    v16_0 = 1048576;
                }
                v4_0 |= v16_0;
            }
        } else {
            v4_0 |= 1572864;
        }
        if ((p46 & 128) == 0) {
            if ((29360128 & p44) == 0) {
                com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryList$1 v16_2;
                if (!v10_1.changedInstance(p38)) {
                    v16_2 = 4194304;
                } else {
                    v16_2 = 8388608;
                }
                v4_0 |= v16_2;
            }
        } else {
            v4_0 |= 12582912;
        }
        kotlin.jvm.functions.Function2 v6_3;
        if ((p46 & 256) == 0) {
            if ((234881024 & p44) != 0) {
                v6_3 = p39;
            } else {
                androidx.paging.compose.LazyPagingItems v17_1;
                v6_3 = p39;
                if (!v10_1.changedInstance(p39)) {
                    v17_1 = 33554432;
                } else {
                    v17_1 = 67108864;
                }
                v4_0 |= v17_1;
            }
        } else {
            v4_0 |= 100663296;
        }
        kotlin.jvm.functions.Function1 v7_3;
        if ((p46 & 512) == 0) {
            if ((1879048192 & p44) != 0) {
                v7_3 = p40;
            } else {
                com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec v18_1;
                v7_3 = p40;
                if (!v10_1.changed(p40)) {
                    v18_1 = 268435456;
                } else {
                    v18_1 = 536870912;
                }
                v4_0 |= v18_1;
            }
        } else {
            v4_0 |= 805306368;
        }
        kotlin.jvm.functions.Function0 v19_0;
        if ((p46 & 1024) == 0) {
            if ((p45 & 14) != 0) {
                v19_0 = p45;
            } else {
                kotlin.jvm.functions.Function0 v19_2;
                if (!v10_1.changedInstance(p41)) {
                    v19_2 = 2;
                } else {
                    v19_2 = 4;
                }
                v19_0 = (p45 | v19_2);
            }
        } else {
            v19_0 = (p45 | 6);
        }
        androidx.compose.runtime.ScopeUpdateScope v21_1;
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryList$2 v0_0 = (p46 & 2048);
        if (v0_0 == null) {
            if ((p45 & 112) != 0) {
                v21_1 = v0_0;
            } else {
                com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryList$1 v16_3;
                v21_1 = v0_0;
                if (!v10_1.changed(p42)) {
                    v16_3 = 16;
                } else {
                    v16_3 = 32;
                }
                v19_0 |= v16_3;
            }
        } else {
            v19_0 |= 48;
            v21_1 = v0_0;
        }
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryList$2 v0_2 = v19_0;
        if (((v4_0 & 1533916891) == 306783378) && (((v0_2 & 91) == 18) && (v10_1.getSkipping()))) {
            v10_1.skipToGroupEnd();
            boolean v12_0 = p42;
        } else {
            boolean v28;
            if (v21_1 == null) {
                v28 = p42;
            } else {
                v28 = 1;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1145993807, v4_0, v0_2, "com.yunke.helper.ui.newMain.material.screen.MaterialLibraryList (MaterialLibraryScreen.kt:892)");
            }
            com.yunke.helper.compose.theme.AppDimensions v42_1 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v20 = v4_0;
            androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), v42_1.Ya(), 0, 2, 0), v5_3, androidx.compose.foundation.layout.PaddingKt.PaddingValues-a9UjIt4$default(0, v42_1.fb(), 0, v42_1.Bf(), 5, 0), 0, androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(v42_1.gb()), 0, 0, 0, new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryList$1(p31, v7_3, p41, v20, v0_2, v11_7, v12_7, v14_1, p38, v6_3, v8_6, v28, v9_6), v10_1, ((v20 & 112) | 24966), 232);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v12_0 = v28;
        }
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryList$2 v0_8 = v10_1.endRestartGroup();
        if (v0_8 != null) {
            v0_8.updateScope(new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryList$2(p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, v12_0, p44, p45, p46));
            return;
        } else {
            return;
        }
    }

    public static final void MaterialLibraryScreen(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel p53, kotlin.jvm.functions.Function0 p54, kotlin.jvm.functions.Function0 p55, kotlin.jvm.functions.Function0 p56, kotlin.jvm.functions.Function1 p57, kotlin.jvm.functions.Function1 p58, kotlin.jvm.functions.Function1 p59, kotlin.jvm.functions.Function1 p60, kotlin.jvm.functions.Function1 p61, boolean p62, androidx.compose.runtime.Composer p63, int p64, int p65)
    {
        boolean v45;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p53, "viewModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p54, "onBack");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p55, "onManageGroupsClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p56, "onCreateMaterialClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p57, "onEditMaterial");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p58, "onDownloadMaterial");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p59, "onShareMoments");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p60, "onForwardMaterial");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p61, "onShowToast");
        androidx.compose.runtime.Composer v16_1 = p63.startRestartGroup(-1445307452);
        if ((p65 & 512) == 0) {
            v45 = p62;
        } else {
            v45 = 1;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1445307452, p64, -1, "com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreen (MaterialLibraryScreen.kt:154)");
        }
        kotlin.jvm.functions.Function0 v19_12 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(p53.y(), 0, 0, 0, v16_1, 8, 7);
        int v12_12 = v16_1;
        androidx.compose.runtime.ScopeUpdateScope v13_6 = p53.G(com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryScreen$lambda$0(v19_12).F(), com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryScreen$lambda$0(v19_12).A());
        v12_12.startMovableGroup(-635565971, v13_6);
        androidx.compose.runtime.ScopeUpdateScope v13_7 = androidx.paging.compose.LazyPagingItemsKt.collectAsLazyPagingItems(v13_6, 0, v12_12, 8, 1);
        v12_12.endMovableGroup();
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$2 v0_62 = androidx.paging.compose.LazyPagingItemsKt.collectAsLazyPagingItems(p53.v(), 0, v12_12, 8, 1);
        kotlin.jvm.functions.Function0 v2_63 = com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryScreen$lambda$0(v19_12).z();
        androidx.paging.compose.LazyPagingItems v62_1 = v0_62;
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$2 v0_64 = v13_7;
        androidx.compose.runtime.ScopeUpdateScope v13_9 = v16_1;
        androidx.paging.compose.LazyPagingItems v14_12 = androidx.paging.compose.LazyPagingItems.$stable;
        com.yunke.helper.compose.components.PagingComponentsKt.rememberPagingRefresher(com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryScreen$lambda$1(androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(p53.u(), 0, 0, 0, v16_1, 8, 7)), v0_64, v13_9, (v14_12 << 3));
        androidx.compose.runtime.EffectsKt.LaunchedEffect(p53, new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$1(p53, p61, 0), v13_9, 72);
        v13_9.startReplaceableGroup(-492369756);
        boolean v15_1 = v13_9.rememberedValue();
        androidx.compose.runtime.Composer v16_0 = androidx.compose.runtime.Composer.Companion;
        if (v15_1 == v16_0.getEmpty()) {
            v15_1 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$onSearchQueryChange$1$1(p53);
            v13_9.updateRememberedValue(v15_1);
        }
        v13_9.endReplaceableGroup();
        boolean v15_3 = ((kotlin.reflect.KFunction) v15_1);
        v13_9.startReplaceableGroup(-492369756);
        int v12_3 = v13_9.rememberedValue();
        kotlin.jvm.functions.Function1 v21_0 = v0_64;
        if (v12_3 == v16_0.getEmpty()) {
            v12_3 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$onSelectView$1$1(p53);
            v13_9.updateRememberedValue(v12_3);
        }
        v13_9.endReplaceableGroup();
        int v12_5 = ((kotlin.reflect.KFunction) v12_3);
        v13_9.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$2 v0_3 = v13_9.rememberedValue();
        kotlin.jvm.functions.Function1 v17_0 = v2_63;
        if (v0_3 == v16_0.getEmpty()) {
            v0_3 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$onSelectGroup$1$1(p53);
            v13_9.updateRememberedValue(v0_3);
        }
        v13_9.endReplaceableGroup();
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$2 v0_6 = ((kotlin.reflect.KFunction) v0_3);
        v13_9.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_2 = v13_9.rememberedValue();
        kotlin.jvm.functions.Function0 v18_0 = v0_6;
        if (v2_2 == v16_0.getEmpty()) {
            v2_2 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$onToggleGroupExpand$1$1(p53);
            v13_9.updateRememberedValue(v2_2);
        }
        v13_9.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v2_4 = ((kotlin.reflect.KFunction) v2_2);
        v13_9.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$2 v0_9 = v13_9.rememberedValue();
        kotlin.jvm.functions.Function1 v20_0 = v2_4;
        if (v0_9 == v16_0.getEmpty()) {
            v0_9 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$onToggleExpand$1$1(p53);
            v13_9.updateRememberedValue(v0_9);
        }
        v13_9.endReplaceableGroup();
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$2 v0_11 = ((kotlin.reflect.KFunction) v0_9);
        v13_9.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_7 = v13_9.rememberedValue();
        kotlin.jvm.functions.Function0 v22_0 = v0_11;
        if (v2_7 == v16_0.getEmpty()) {
            v2_7 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$onRecordUse$1$1(p53);
            v13_9.updateRememberedValue(v2_7);
        }
        v13_9.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v2_9 = ((kotlin.reflect.KFunction) v2_7);
        v13_9.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$2 v0_15 = v13_9.rememberedValue();
        kotlin.jvm.functions.Function1 v23_0 = v2_9;
        if (v0_15 == v16_0.getEmpty()) {
            v0_15 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$onDeleteMaterial$1$1(p53);
            v13_9.updateRememberedValue(v0_15);
        }
        v13_9.endReplaceableGroup();
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$2 v0_17 = ((kotlin.reflect.KFunction) v0_15);
        v13_9.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_12 = v13_9.rememberedValue();
        kotlin.jvm.functions.Function2 v24_0 = v0_17;
        if (v2_12 == v16_0.getEmpty()) {
            v2_12 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$onSearchSubmit$1$1(p53);
            v13_9.updateRememberedValue(v2_12);
        }
        v13_9.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v2_14 = ((kotlin.reflect.KFunction) v2_12);
        v13_9.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$2 v0_21 = v13_9.rememberedValue();
        kotlin.jvm.functions.Function1 v25_0 = v2_14;
        if (v0_21 == v16_0.getEmpty()) {
            v0_21 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$onSearchExit$1$1(p53);
            v13_9.updateRememberedValue(v0_21);
        }
        v13_9.endReplaceableGroup();
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$2 v0_23 = ((kotlin.reflect.KFunction) v0_21);
        v13_9.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_17 = v13_9.rememberedValue();
        kotlin.jvm.functions.Function0 v26_0 = v0_23;
        if (v2_17 == v16_0.getEmpty()) {
            v2_17 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$onRefresh$1$1(p53);
            v13_9.updateRememberedValue(v2_17);
        }
        v13_9.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v2_19 = ((kotlin.reflect.KFunction) v2_17);
        v13_9.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$2 v0_27 = v13_9.rememberedValue();
        kotlin.jvm.functions.Function0 v27_0 = v2_19;
        if (v0_27 == v16_0.getEmpty()) {
            v0_27 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$onDismissManageSheet$1$1(p53);
            v13_9.updateRememberedValue(v0_27);
        }
        v13_9.endReplaceableGroup();
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$2 v0_29 = ((kotlin.reflect.KFunction) v0_27);
        v13_9.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_22 = v13_9.rememberedValue();
        kotlin.jvm.functions.Function0 v28_0 = v0_29;
        if (v2_22 == v16_0.getEmpty()) {
            v2_22 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$onManageCreateClick$1$1(p53);
            v13_9.updateRememberedValue(v2_22);
        }
        v13_9.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v2_24 = ((kotlin.reflect.KFunction) v2_22);
        v13_9.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$2 v0_33 = v13_9.rememberedValue();
        kotlin.jvm.functions.Function1 v29_0 = v2_24;
        if (v0_33 == v16_0.getEmpty()) {
            v0_33 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$onDismissCreateSheet$1$1(p53);
            v13_9.updateRememberedValue(v0_33);
        }
        v13_9.endReplaceableGroup();
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$2 v0_35 = ((kotlin.reflect.KFunction) v0_33);
        v13_9.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_27 = v13_9.rememberedValue();
        kotlin.jvm.functions.Function1 v30_0 = v0_35;
        if (v2_27 == v16_0.getEmpty()) {
            v2_27 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$onCreateGroup$1$1(p53);
            v13_9.updateRememberedValue(v2_27);
        }
        v13_9.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v2_29 = ((kotlin.reflect.KFunction) v2_27);
        v13_9.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$2 v0_39 = v13_9.rememberedValue();
        kotlin.jvm.functions.Function1 v31_0 = v2_29;
        if (v0_39 == v16_0.getEmpty()) {
            v0_39 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$onRenameStart$1$1(p53);
            v13_9.updateRememberedValue(v0_39);
        }
        v13_9.endReplaceableGroup();
        kotlin.jvm.functions.Function1 v37_1 = ((kotlin.jvm.functions.Function1) v0_39);
        v13_9.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_31 = v13_9.rememberedValue();
        if (v2_31 == v16_0.getEmpty()) {
            v2_31 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$onRenameConfirm$1$1(p53);
            v13_9.updateRememberedValue(v2_31);
        }
        v13_9.endReplaceableGroup();
        kotlin.jvm.functions.Function2 v38_1 = ((kotlin.jvm.functions.Function2) v2_31);
        v13_9.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_33 = v13_9.rememberedValue();
        if (v2_33 == v16_0.getEmpty()) {
            v2_33 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$onDeleteGroup$1$1(p53);
            v13_9.updateRememberedValue(v2_33);
        }
        v13_9.endReplaceableGroup();
        kotlin.jvm.functions.Function1 v39_1 = ((kotlin.jvm.functions.Function1) v2_33);
        v13_9.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_35 = v13_9.rememberedValue();
        if (v2_35 == v16_0.getEmpty()) {
            v2_35 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$onMoveGroup$1$1(p53);
            v13_9.updateRememberedValue(v2_35);
        }
        v13_9.endReplaceableGroup();
        kotlin.jvm.functions.Function2 v40_1 = ((kotlin.jvm.functions.Function2) v2_35);
        v13_9.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_37 = v13_9.rememberedValue();
        if (v2_37 == v16_0.getEmpty()) {
            v2_37 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$onGroupDragEnd$1$1(p53);
            v13_9.updateRememberedValue(v2_37);
        }
        v13_9.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v2_39 = ((kotlin.reflect.KFunction) v2_37);
        v13_9.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$2 v0_51 = v13_9.rememberedValue();
        kotlin.jvm.functions.Function1 v32_0 = v2_39;
        if (v0_51 == v16_0.getEmpty()) {
            v0_51 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$onManageRetry$1$1(p53);
            v13_9.updateRememberedValue(v0_51);
        }
        v13_9.endReplaceableGroup();
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$2 v0_53 = ((kotlin.reflect.KFunction) v0_51);
        v13_9.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_42 = v13_9.rememberedValue();
        kotlin.reflect.KFunction v63_1 = v0_53;
        if (v2_42 == v16_0.getEmpty()) {
            v2_42 = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$onManageRevealLast$1$1(p53);
            v13_9.updateRememberedValue(v2_42);
        }
        v13_9.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v2_44 = ((kotlin.reflect.KFunction) v2_42);
        androidx.paging.compose.LazyPagingItems v14_1 = (p64 << 9);
        androidx.compose.runtime.Composer v46 = v13_9;
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryContent(com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryScreen$lambda$0(v19_12), v21_0, v62_1, v17_0, p54, ((kotlin.jvm.functions.Function1) v12_5), ((kotlin.jvm.functions.Function0) v12_5), ((kotlin.jvm.functions.Function0) v12_5), ((kotlin.jvm.functions.Function1) p64), ((kotlin.jvm.functions.Function1) v12_5), ((kotlin.jvm.functions.Function0) v12_5), ((kotlin.jvm.functions.Function1) v12_5), ((kotlin.jvm.functions.Function2) v12_5), ((kotlin.jvm.functions.Function1) v12_5), ((kotlin.jvm.functions.Function0) v12_5), p55, p56, p57, p58, p59, p60, ((kotlin.jvm.functions.Function0) v12_5), ((kotlin.jvm.functions.Function0) v12_5), ((kotlin.jvm.functions.Function0) v12_5), ((kotlin.jvm.functions.Function1) v12_5), v37_1, v38_1, v39_1, v40_1, ((kotlin.jvm.functions.Function1) p64), ((kotlin.jvm.functions.Function0) p64), com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryScreen$lambda$0(v19_12).v(), ((kotlin.jvm.functions.Function0) p64), v45, v46, ((((v14_12 << 3) | 920322048) | (v14_12 << 6)) | (v14_1 & 57344)), ((((((458752 & v14_1) | 28086) | (v14_1 & 3670016)) | (v14_1 & 29360128)) | (v14_1 & 234881024)) | (v14_1 & 1879048192)), (((p64 >> 21) & 14) | 920350128), (((p64 >> 18) & 7168) | 390), 0, 0);
        androidx.compose.runtime.Composer v16_5 = v46;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v13_2 = v16_5.endRestartGroup();
        if (v13_2 != null) {
            v13_2.updateScope(new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreen$2(p53, p54, p55, p56, p57, p58, p59, p60, p61, v45, p64, p65));
            return;
        } else {
            return;
        }
    }

    private static final com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState MaterialLibraryScreen$lambda$0(androidx.compose.runtime.State p0)
    {
        return ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) p0.getValue());
    }

    private static final int MaterialLibraryScreen$lambda$1(androidx.compose.runtime.State p0)
    {
        return ((Number) p0.getValue()).intValue();
    }

    private static final void MaterialLibraryScreenMomentsPreview(androidx.compose.runtime.Composer p43, int p44)
    {
        androidx.compose.runtime.Composer v36;
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$26 v2_4 = p43.startRestartGroup(-1627544822);
        if ((p44 == 0) && (v2_4.getSkipping())) {
            v2_4.skipToGroupEnd();
            v36 = v2_4;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1627544822, p44, -1, "com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenMomentsPreview (MaterialLibraryScreen.kt:1319)");
            }
            v2_4.startReplaceableGroup(-492369756);
            boolean v1_4 = v2_4.rememberedValue();
            if (v1_4 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                v1_4 = new androidx.paging.Pager(new androidx.paging.PagingConfig(3, 0, 0, 3, 0, 0, 50, 0), 0, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$pagingItems$1$1.a, 2, 0).getFlow();
                v2_4.updateRememberedValue(v1_4);
            }
            v2_4.endReplaceableGroup();
            androidx.paging.compose.LazyPagingItems v3_5 = androidx.paging.compose.LazyPagingItemsKt.collectAsLazyPagingItems(((kotlinx.coroutines.flow.Flow) v1_4), 0, v2_4, 8, 1);
            boolean v1_6 = androidx.paging.compose.LazyPagingItems.$stable;
            v36 = v2_4;
            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryContent(new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState(com.yunke.helper.ui.newMain.material.model.MaterialViewType.i, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16382, 0), v3_5, v3_5, 0, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$1.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$2.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$3.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$4.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$5.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$6.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$7.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$8.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$9.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$10.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$11.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$12.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$13.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$14.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$15.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$16.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$17.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$18.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$19.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$20.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$21.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$22.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$23.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$24.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$25.a, 0, 0, 0, 0, 0, v36, (((v1_6 << 3) | 920349702) | (v1_6 << 6)), 920350134, 115043766, 0, 1610612736, 7);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_2 = v36.endRestartGroup();
        if (v1_2) {
            v1_2.updateScope(new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenMomentsPreview$26(p44));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialLibraryScreenPersonalPreview(androidx.compose.runtime.Composer p43, int p44)
    {
        androidx.compose.runtime.Composer v36;
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$26 v2_4 = p43.startRestartGroup(1983687609);
        if ((p44 == 0) && (v2_4.getSkipping())) {
            v2_4.skipToGroupEnd();
            v36 = v2_4;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1983687609, p44, -1, "com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenPersonalPreview (MaterialLibraryScreen.kt:1257)");
            }
            v2_4.startReplaceableGroup(-492369756);
            boolean v1_6 = v2_4.rememberedValue();
            if (v1_6 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                v1_6 = new androidx.paging.Pager(new androidx.paging.PagingConfig(4, 0, 0, 4, 0, 0, 50, 0), 0, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$pagingItems$1$1.a, 2, 0).getFlow();
                v2_4.updateRememberedValue(v1_6);
            }
            v2_4.endReplaceableGroup();
            androidx.paging.compose.LazyPagingItems v3_5 = androidx.paging.compose.LazyPagingItemsKt.collectAsLazyPagingItems(((kotlinx.coroutines.flow.Flow) v1_6), 0, v2_4, 8, 1);
            boolean v1_1 = androidx.paging.compose.LazyPagingItems.$stable;
            v36 = v2_4;
            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryContent(new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState(com.yunke.helper.ui.newMain.material.model.MaterialViewType.h, 0, kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel[] {new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(1, "新加好友欢迎语", 0, 4, 0), new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(2, "节日祝福", 0, 4, 0), new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(3, "产品话术", 0, 4, 0)})), 0, 0, "row_2", 0, 0, 1, 0, kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel[] {new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(11, "新加好友欢迎语", 3), new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(12, "售后应答", 4), new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(13, "活动促销推广", 0)})), 0, 0, 0, 15066, 0), v3_5, v3_5, 0, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$1.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$2.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$3.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$4.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$5.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$6.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$7.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$8.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$9.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$10.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$11.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$12.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$13.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$14.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$15.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$16.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$17.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$18.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$19.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$20.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$21.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$22.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$23.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$24.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$25.a, 0, 0, 0, 0, 0, v36, (((v1_1 << 3) | 920349702) | (v1_1 << 6)), 920350134, 115043766, 0, 1610612736, 7);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_4 = v36.endRestartGroup();
        if (v1_4) {
            v1_4.updateScope(new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$26(p44));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialMomentsList(androidx.paging.compose.LazyPagingItems p29, androidx.compose.foundation.lazy.LazyListState p30, kotlin.jvm.functions.Function2 p31, kotlin.jvm.functions.Function1 p32, kotlin.jvm.functions.Function1 p33, kotlin.jvm.functions.Function1 p34, kotlin.jvm.functions.Function2 p35, kotlin.jvm.functions.Function1 p36, com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec p37, kotlin.jvm.functions.Function0 p38, boolean p39, androidx.compose.runtime.Composer p40, int p41, int p42, int p43)
    {
        kotlin.jvm.functions.Function1 v5_0;
        androidx.paging.compose.LazyPagingItems v1_8 = p40.startRestartGroup(1246331607);
        if ((p43 & 1) == 0) {
            if ((p41 & 14) != 0) {
                v5_0 = p41;
            } else {
                kotlin.jvm.functions.Function1 v5_2;
                if (!v1_8.changed(p29)) {
                    v5_2 = 2;
                } else {
                    v5_2 = 4;
                }
                v5_0 = (v5_2 | p41);
            }
        } else {
            v5_0 = (p41 | 6);
        }
        kotlin.jvm.functions.Function1 v6_2;
        if ((p43 & 2) == 0) {
            if ((p41 & 112) != 0) {
                v6_2 = p30;
            } else {
                kotlin.jvm.functions.Function2 v7_2;
                v6_2 = p30;
                if (!v1_8.changed(p30)) {
                    v7_2 = 16;
                } else {
                    v7_2 = 32;
                }
                v5_0 |= v7_2;
            }
        } else {
            v5_0 |= 48;
        }
        kotlin.jvm.functions.Function2 v7_5;
        if ((p43 & 4) == 0) {
            if ((p41 & 896) != 0) {
                v7_5 = p31;
            } else {
                kotlin.jvm.functions.Function1 v8_2;
                v7_5 = p31;
                if (!v1_8.changedInstance(p31)) {
                    v8_2 = 128;
                } else {
                    v8_2 = 256;
                }
                v5_0 |= v8_2;
            }
        } else {
            v5_0 |= 384;
        }
        kotlin.jvm.functions.Function1 v8_5;
        if ((p43 & 8) == 0) {
            if ((p41 & 7168) != 0) {
                v8_5 = p32;
            } else {
                com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec v9_2;
                v8_5 = p32;
                if (!v1_8.changedInstance(p32)) {
                    v9_2 = 1024;
                } else {
                    v9_2 = 2048;
                }
                v5_0 |= v9_2;
            }
        } else {
            v5_0 |= 3072;
        }
        com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec v9_6;
        if ((p43 & 16) == 0) {
            if ((57344 & p41) != 0) {
                v9_6 = p33;
            } else {
                kotlin.jvm.functions.Function0 v10_2;
                v9_6 = p33;
                if (!v1_8.changedInstance(p33)) {
                    v10_2 = 8192;
                } else {
                    v10_2 = 16384;
                }
                v5_0 |= v10_2;
            }
        } else {
            v5_0 |= 24576;
        }
        kotlin.jvm.functions.Function0 v10_6;
        if ((p43 & 32) == 0) {
            if ((458752 & p41) != 0) {
                v10_6 = p34;
            } else {
                boolean v11_4;
                v10_6 = p34;
                if (!v1_8.changedInstance(p34)) {
                    v11_4 = 65536;
                } else {
                    v11_4 = 131072;
                }
                v5_0 |= v11_4;
            }
        } else {
            v5_0 |= 196608;
        }
        boolean v11_1;
        if ((p43 & 64) == 0) {
            if ((3670016 & p41) != 0) {
                v11_1 = p35;
            } else {
                int v13_0;
                v11_1 = p35;
                if (!v1_8.changedInstance(p35)) {
                    v13_0 = 524288;
                } else {
                    v13_0 = 1048576;
                }
                v5_0 |= v13_0;
            }
        } else {
            v5_0 |= 1572864;
        }
        int v13_4;
        if ((p43 & 128) == 0) {
            if ((29360128 & p41) != 0) {
                v13_4 = p36;
            } else {
                androidx.compose.runtime.ScopeUpdateScope v15_1;
                v13_4 = p36;
                if (!v1_8.changedInstance(p36)) {
                    v15_1 = 4194304;
                } else {
                    v15_1 = 8388608;
                }
                v5_0 |= v15_1;
            }
        } else {
            v5_0 |= 12582912;
        }
        androidx.compose.runtime.ScopeUpdateScope v15_5;
        if ((p43 & 256) == 0) {
            if ((234881024 & p41) != 0) {
                v15_5 = p37;
            } else {
                androidx.compose.foundation.lazy.LazyListState v16_1;
                v15_5 = p37;
                if (!v1_8.changed(p37)) {
                    v16_1 = 33554432;
                } else {
                    v16_1 = 67108864;
                }
                v5_0 |= v16_1;
            }
        } else {
            v5_0 |= 100663296;
        }
        if ((p43 & 512) == 0) {
            if ((1879048192 & p41) == 0) {
                androidx.compose.foundation.lazy.LazyListState v16_3;
                if (!v1_8.changedInstance(p38)) {
                    v16_3 = 268435456;
                } else {
                    v16_3 = 536870912;
                }
                v5_0 |= v16_3;
            }
        } else {
            v5_0 |= 805306368;
        }
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialMomentsList$2 v0_1;
        int v18_0;
        kotlin.jvm.functions.Function1 v4_0;
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialMomentsList$2 v0_0 = (p43 & 1024);
        if (v0_0 == null) {
            v4_0 = p39;
            if ((p42 & 14) != 0) {
                v18_0 = v0_0;
                v0_1 = p42;
            } else {
                int v18_2;
                if (!v1_8.changed(p39)) {
                    v18_2 = 2;
                } else {
                    v18_2 = 4;
                }
                v18_0 = v0_0;
                v0_1 = (p42 | v18_2);
            }
        } else {
            v4_0 = p39;
            v18_0 = v0_0;
            v0_1 = (p42 | 6);
        }
        androidx.compose.runtime.Composer v24_0;
        androidx.compose.runtime.Composer v40_1 = v1_8;
        if (((v5_0 & 1533916891) == 306783378) && (((v0_1 & 11) == 2) && (v40_1.getSkipping()))) {
            v40_1.skipToGroupEnd();
            v24_0 = v40_1;
        } else {
            int v26_0;
            if (v18_0 == 0) {
                v26_0 = v4_0;
            } else {
                v26_0 = 1;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1246331607, v5_0, v0_1, "com.yunke.helper.ui.newMain.material.screen.MaterialMomentsList (MaterialLibraryScreen.kt:997)");
            }
            com.yunke.helper.compose.theme.AppDimensions v39_1 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical v19_2 = v5_0;
            v4_0 = v26_0;
            v24_0 = v40_1;
            androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), v39_1.Ya(), 0, 2, 0), v6_2, androidx.compose.foundation.layout.PaddingKt.PaddingValues-a9UjIt4$default(0, v39_1.fb(), 0, v39_1.Bf(), 5, 0), 0, androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(v39_1.Nb()), 0, 0, 0, new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialMomentsList$1(p29, v15_5, p38, v19_2, v7_5, v8_5, v9_6, v10_6, v11_1, v13_4, v26_0, v0_1), v24_0, ((v19_2 & 112) | 24966), 232);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v11_2 = v4_0;
        androidx.compose.runtime.ScopeUpdateScope v15_10 = v24_0.endRestartGroup();
        if (v15_10 != null) {
            v15_10.updateScope(new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialMomentsList$2(p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, v11_2, p41, p42, p43));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialSearchBar(String p48, kotlin.jvm.functions.Function1 p49, kotlin.jvm.functions.Function0 p50, androidx.compose.runtime.Composer p51, int p52)
    {
        int v5_0;
        kotlin.jvm.functions.Function1 v1_0 = p49;
        androidx.compose.runtime.Composer v12_1 = p51.startRestartGroup(238336143);
        if ((p52 & 14) != 0) {
            v5_0 = p52;
        } else {
            int v5_2;
            if (!v12_1.changed(p48)) {
                v5_2 = 2;
            } else {
                v5_2 = 4;
            }
            v5_0 = (v5_2 | p52);
        }
        if ((p52 & 112) == 0) {
            androidx.compose.foundation.text.KeyboardOptions v6_14;
            if (!v12_1.changedInstance(p49)) {
                v6_14 = 16;
            } else {
                v6_14 = 32;
            }
            v5_0 |= v6_14;
        }
        if ((p52 & 896) == 0) {
            androidx.compose.foundation.text.KeyboardOptions v6_17;
            if (!v12_1.changedInstance(p50)) {
                v6_17 = 128;
            } else {
                v6_17 = 256;
            }
            v5_0 |= v6_17;
        }
        androidx.compose.runtime.internal.ComposableLambda v15_2 = v5_0;
        if (((v15_2 & 731) == 146) && (v12_1.getSkipping())) {
            v12_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(238336143, v15_2, -1, "com.yunke.helper.ui.newMain.material.screen.MaterialSearchBar (MaterialLibraryScreen.kt:829)");
            }
            int v4_9 = ((androidx.compose.ui.focus.FocusManager) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalFocusManager()));
            com.yunke.helper.compose.theme.AppDimensions v46 = com.yunke.helper.compose.theme.AppDimensions.a;
            com.yunke.helper.compose.theme.AppColors v47 = com.yunke.helper.compose.theme.AppColors.a;
            int v5_25 = androidx.compose.ui.text.TextStyle.copy-CXVQc50$default(((androidx.compose.ui.text.TextStyle) v12_1.consume(androidx.compose.material3.TextKt.getLocalTextStyle())), v47.y1(), v46.tb(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932156, 0);
            androidx.compose.foundation.text.KeyboardActions v7_8 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            int v8_2 = androidx.compose.ui.Modifier.Companion;
            int v9_1 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v8_2, 0, 1, 0), v47.W1(), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()), v46.rb(), v46.sb());
            v12_1.startReplaceableGroup(693286680);
            androidx.compose.foundation.text.KeyboardActions v7_0 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v7_8, v12_1, 48);
            v12_1.startReplaceableGroup(-1323940314);
            int v10_8 = ((androidx.compose.ui.unit.Density) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v13_5 = ((androidx.compose.ui.unit.LayoutDirection) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.graphics.SolidColor v14_2 = ((androidx.compose.ui.platform.ViewConfiguration) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v16_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v11_0 = v16_0.getConstructor();
            int v9_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v9_1);
            if (v12_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_1.startReusableNode();
            if (!v12_1.getInserting()) {
                v12_1.useNode();
            } else {
                v12_1.createNode(v11_0);
            }
            v12_1.disableReusing();
            int v11_1 = androidx.compose.runtime.Updater.constructor-impl(v12_1);
            androidx.compose.runtime.Updater.set-impl(v11_1, v7_0, v16_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_1, v10_8, v16_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_1, v13_5, v16_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_1, v14_2, v16_0.getSetViewConfiguration());
            v12_1.enableReusing();
            v9_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_1)), v12_1, Integer.valueOf(0));
            v12_1.startReplaceableGroup(2058660585);
            int v22_0 = v15_2;
            int v3_0 = v8_2;
            kotlin.jvm.functions.Function1 v1_1 = v5_25;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231498, v12_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v8_2, v46.pb()), 0, 0, 0, 0, v12_1, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v3_0, v46.qb()), v12_1, 6);
            androidx.compose.ui.graphics.SolidColor v14_5 = new androidx.compose.ui.graphics.SolidColor(v47.I0(), 0);
            androidx.compose.foundation.text.KeyboardOptions v6_13 = new androidx.compose.foundation.text.KeyboardOptions;
            v6_13(0, 0, 0, androidx.compose.ui.text.input.ImeAction.Companion.getSearch-eUduSuo(), 7, 0);
            androidx.compose.runtime.Composer v16_2 = v12_1;
            v1_0 = p49;
            androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(p48, p49, androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v3_0, 1065353216, 0, 2, 0), 0, 0, v1_1, v6_13, new androidx.compose.foundation.text.KeyboardActions(0, 0, 0, 0, new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialSearchBar$1$1(p50, v4_9), 0, 47, 0), 1, 0, 0, 0, 0, 0, v14_5, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v12_1, 569326077, 1, new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialSearchBar$1$2(p48, v1_1)), v16_2, ((102236160 | (v22_0 & 14)) | (v22_0 & 112)), 221184, 15896);
            v12_1 = v16_2;
            v12_1.endReplaceableGroup();
            v12_1.endNode();
            v12_1.endReplaceableGroup();
            v12_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v2_3 = v12_1.endRestartGroup();
        if (v2_3) {
            v2_3.updateScope(new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialSearchBar$2(p48, v1_0, p50, p52));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialTopBar(com.yunke.helper.ui.newMain.material.model.MaterialViewType p10, kotlin.jvm.functions.Function0 p11, kotlin.jvm.functions.Function0 p12, kotlin.jvm.functions.Function0 p13, androidx.compose.runtime.Composer p14, int p15)
    {
        kotlin.jvm.functions.Function0 v14_2;
        androidx.compose.runtime.Composer v7 = p14.startRestartGroup(1244391052);
        if ((p15 & 14) != 0) {
            v14_2 = p15;
        } else {
            kotlin.jvm.functions.Function0 v14_1;
            if (!v7.changed(p10)) {
                v14_1 = 2;
            } else {
                v14_1 = 4;
            }
            v14_2 = (v14_1 | p15);
        }
        if ((p15 & 112) == 0) {
            String v1_2;
            if (!v7.changedInstance(p11)) {
                v1_2 = 16;
            } else {
                v1_2 = 32;
            }
            v14_2 |= v1_2;
        }
        if ((p15 & 896) == 0) {
            String v1_5;
            if (!v7.changedInstance(p12)) {
                v1_5 = 128;
            } else {
                v1_5 = 256;
            }
            v14_2 |= v1_5;
        }
        if ((p15 & 7168) == 0) {
            String v1_8;
            if (!v7.changedInstance(p13)) {
                v1_8 = 1024;
            } else {
                v1_8 = 2048;
            }
            v14_2 |= v1_8;
        }
        if (((v14_2 & 5851) == 1170) && (v7.getSkipping())) {
            v7.skipToGroupEnd();
            kotlin.jvm.functions.Function0 v2_1 = p11;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1244391052, v14_2, -1, "com.yunke.helper.ui.newMain.material.screen.MaterialTopBar (MaterialLibraryScreen.kt:771)");
            }
            v2_1 = p11;
            com.yunke.helper.compose.components.CommonTopBarKt.CommonTopBar-WH-ejsw("素材库", p11, 2131231884, 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v7, -232349999, 1, new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialTopBar$1(p10, p12, v14_2, p13)), v7, ((v14_2 & 112) | 196614), 24);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v0_4 = v7.endRestartGroup();
        if (v0_4 != null) {
            v0_4.updateScope(new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialTopBar$2(p10, v2_1, p12, p13, p15));
            return;
        } else {
            return;
        }
    }

    private static final void TopBarAction(int p17, String p18, kotlin.jvm.functions.Function0 p19, androidx.compose.runtime.Composer p20, int p21)
    {
        androidx.compose.ui.Modifier v3_0;
        androidx.compose.runtime.Composer v8 = p20.startRestartGroup(82886891);
        if ((p21 & 14) != 0) {
            v3_0 = p21;
        } else {
            androidx.compose.ui.Modifier v3_4;
            if (!v8.changed(p17)) {
                v3_4 = 2;
            } else {
                v3_4 = 4;
            }
            v3_0 = (v3_4 | p21);
        }
        if ((p21 & 112) == 0) {
            int v4_4;
            if (!v8.changed(p18)) {
                v4_4 = 16;
            } else {
                v4_4 = 32;
            }
            v3_0 |= v4_4;
        }
        if ((p21 & 896) == 0) {
            int v4_7;
            if (!v8.changedInstance(p19)) {
                v4_7 = 128;
            } else {
                v4_7 = 256;
            }
            v3_0 |= v4_7;
        }
        if (((v3_0 & 731) == 146) && (v8.getSkipping())) {
            v8.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(82886891, v3_0, -1, "com.yunke.helper.ui.newMain.material.screen.TopBarAction (MaterialLibraryScreen.kt:807)");
            }
            boolean v1_12 = androidx.compose.ui.Alignment.Companion.getCenter();
            int v4_12 = androidx.compose.ui.Modifier.Companion;
            int v5_4 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v6_3 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v4_12, v5_4.pf()), p19, v8, (((v3_0 >> 3) & 112) | 6));
            v8.startReplaceableGroup(733328855);
            boolean v1_13 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v1_12, 0, v8, 6);
            v8.startReplaceableGroup(-1323940314);
            int v9_5 = ((androidx.compose.ui.unit.Density) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v10_3 = ((androidx.compose.ui.unit.LayoutDirection) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v13_2 = ((androidx.compose.ui.platform.ViewConfiguration) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v14 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v15_1 = v14.getConstructor();
            int v6_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_3);
            if (v8.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8.startReusableNode();
            if (!v8.getInserting()) {
                v8.useNode();
            } else {
                v8.createNode(v15_1);
            }
            v8.disableReusing();
            androidx.compose.runtime.Composer v15_0 = androidx.compose.runtime.Updater.constructor-impl(v8);
            androidx.compose.runtime.Updater.set-impl(v15_0, v1_13, v14.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_0, v9_5, v14.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_0, v10_3, v14.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_0, v13_2, v14.getSetViewConfiguration());
            v8.enableReusing();
            v6_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8)), v8, Integer.valueOf(0));
            v8.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p17, v8, (v3_0 & 14)), p18, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v4_12, v5_4.Fb()), 0, 0, 0, 0, v8, ((v3_0 & 112) | 392), 120);
            v8.endReplaceableGroup();
            v8.endNode();
            v8.endReplaceableGroup();
            v8.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_9 = v8.endRestartGroup();
        if (v1_9) {
            v1_9.updateScope(new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$TopBarAction$2(p17, p18, p19, p21));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$MaterialLibraryContent(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState p0, androidx.paging.compose.LazyPagingItems p1, androidx.paging.compose.LazyPagingItems p2, boolean p3, kotlin.jvm.functions.Function0 p4, kotlin.jvm.functions.Function1 p5, kotlin.jvm.functions.Function0 p6, kotlin.jvm.functions.Function0 p7, kotlin.jvm.functions.Function1 p8, kotlin.jvm.functions.Function1 p9, kotlin.jvm.functions.Function0 p10, kotlin.jvm.functions.Function1 p11, kotlin.jvm.functions.Function2 p12, kotlin.jvm.functions.Function1 p13, kotlin.jvm.functions.Function0 p14, kotlin.jvm.functions.Function0 p15, kotlin.jvm.functions.Function0 p16, kotlin.jvm.functions.Function1 p17, kotlin.jvm.functions.Function1 p18, kotlin.jvm.functions.Function1 p19, kotlin.jvm.functions.Function1 p20, kotlin.jvm.functions.Function0 p21, kotlin.jvm.functions.Function0 p22, kotlin.jvm.functions.Function0 p23, kotlin.jvm.functions.Function1 p24, kotlin.jvm.functions.Function1 p25, kotlin.jvm.functions.Function2 p26, kotlin.jvm.functions.Function1 p27, kotlin.jvm.functions.Function2 p28, kotlin.jvm.functions.Function1 p29, kotlin.jvm.functions.Function0 p30, int p31, kotlin.jvm.functions.Function0 p32, boolean p33, androidx.compose.runtime.Composer p34, int p35, int p36, int p37, int p38, int p39, int p40)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryContent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18, p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40);
        return;
    }

    public static final synthetic String access$MaterialLibraryContent$lambda$24(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryContent$lambda$24(p0);
    }

    public static final synthetic void access$MaterialLibraryContent$lambda$25(androidx.compose.runtime.MutableState p0, String p1)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryContent$lambda$25(p0, p1);
        return;
    }

    public static final synthetic void access$MaterialLibraryContent$lambda$32(androidx.compose.runtime.MutableState p0, java.util.List p1)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryContent$lambda$32(p0, p1);
        return;
    }

    public static final synthetic void access$MaterialLibraryContent$lambda$35(androidx.compose.runtime.MutableState p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryContent$lambda$35(p0, p1);
        return;
    }

    public static final synthetic void access$MaterialLibraryContent$lambda$38(androidx.compose.runtime.MutableState p0, com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p1)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryContent$lambda$38(p0, p1);
        return;
    }

    public static final synthetic void access$MaterialLibraryContent$lambda$44(androidx.compose.runtime.MutableState p0, com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel p1)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryContent$lambda$44(p0, p1);
        return;
    }

    public static final synthetic void access$MaterialLibraryEmptyState(com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryEmptyState(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$MaterialLibraryList(androidx.paging.compose.LazyPagingItems p0, androidx.compose.foundation.lazy.LazyListState p1, String p2, kotlin.jvm.functions.Function1 p3, kotlin.jvm.functions.Function1 p4, kotlin.jvm.functions.Function2 p5, kotlin.jvm.functions.Function1 p6, kotlin.jvm.functions.Function1 p7, kotlin.jvm.functions.Function1 p8, com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec p9, kotlin.jvm.functions.Function0 p10, boolean p11, androidx.compose.runtime.Composer p12, int p13, int p14, int p15)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryList(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15);
        return;
    }

    public static final synthetic void access$MaterialLibraryScreenMomentsPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryScreenMomentsPreview(p0, p1);
        return;
    }

    public static final synthetic void access$MaterialLibraryScreenPersonalPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialLibraryScreenPersonalPreview(p0, p1);
        return;
    }

    public static final synthetic void access$MaterialMomentsList(androidx.paging.compose.LazyPagingItems p0, androidx.compose.foundation.lazy.LazyListState p1, kotlin.jvm.functions.Function2 p2, kotlin.jvm.functions.Function1 p3, kotlin.jvm.functions.Function1 p4, kotlin.jvm.functions.Function1 p5, kotlin.jvm.functions.Function2 p6, kotlin.jvm.functions.Function1 p7, com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec p8, kotlin.jvm.functions.Function0 p9, boolean p10, androidx.compose.runtime.Composer p11, int p12, int p13, int p14)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialMomentsList(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public static final synthetic void access$MaterialSearchBar(String p0, kotlin.jvm.functions.Function1 p1, kotlin.jvm.functions.Function0 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialSearchBar(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$MaterialTopBar(com.yunke.helper.ui.newMain.material.model.MaterialViewType p0, kotlin.jvm.functions.Function0 p1, kotlin.jvm.functions.Function0 p2, kotlin.jvm.functions.Function0 p3, androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.MaterialTopBar(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$TopBarAction(int p0, String p1, kotlin.jvm.functions.Function0 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.TopBarAction(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic java.util.List access$previewLibraryRows()
    {
        return com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.previewLibraryRows();
    }

    public static final synthetic java.util.List access$previewMomentsRows()
    {
        return com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.previewMomentsRows();
    }

    private static final com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec emptySpec(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState p11)
    {
        String v0_0 = p11.A();
        if (v0_0 == null) {
            switch (com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$WhenMappings.a[p11.F().ordinal()]) {
                case 1:
                case 2:
                    return new com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec("当前暂无营销素材～", 0, 0, 0, 14, 0);
                case 3:
                    return new com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec("本部门暂无素材", 0, 0, 0, 14, 0);
                case 4:
                    return new com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec("个人素材暂无内容", 0, "新建素材", 0, 10, 0);
                case 5:
                    return new com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec("暂无可发朋友圈的素材", "可发朋友圈需为：纯文字、≤9 张图或单条视频（不含文件、语音消息）", "关闭朋友圈筛选", 0, 8, 0);
                case 6:
                    return new com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec("还没有使用记录", "发送、发圈、保存素材后，你最近用过的会出现在这里", 0, 0, 12, 0);
                default:
                    throw new kotlin.NoWhenBranchMatchedException();
            }
        } else {
            String v0_4 = v0_0.intValue();
            StringBuilder v11_5 = p11.s().iterator();
            do {
                com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel v1_4;
                String v2_4 = 0;
                if (!v11_5.hasNext()) {
                    v1_4 = 0;
                    break;
                } else {
                    v1_4 = v11_5.next();
                }
            } while(((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) v1_4).g() != v0_4);
            com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel v1_5 = ((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) v1_4);
            if (v1_5 != null) {
                v2_4 = v1_5.h();
            }
            if (v2_4 == null) {
                v2_4 = "该分组";
            }
            StringBuilder v11_9 = new StringBuilder();
            v11_9.append("「");
            v11_9.append(v2_4);
            v11_9.append("」暂无素材");
            return new com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec(v11_9.toString(), 0, 0, 0, 14, 0);
        }
    }

    private static final java.util.List previewLibraryRows()
    {
        com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel v8_1 = com.yunke.helper.ui.newMain.material.model.MaterialMsgType.c;
        String v12_2 = v8_1;
        java.util.List v0_3 = new com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel("row_1", "国庆活动推广话术", com.yunke.helper.ui.newMain.material.model.MaterialChgTag.a, kotlin.collections.CollectionsKt.listOf(new String[] {"国庆", "活动", "满减"})), "#国庆  #活动  #满减", com.yunke.helper.ui.newMain.material.model.MaterialSource.a, 0, kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(v8_1, "国庆大促开启！全场满减，点击链接下单还有额外优惠券～", 0, 0, 0, 0, 0, 124, 0)), 0, 320, 0);
        com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel v1_2 = new com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel;
        int v19_1 = com.yunke.helper.ui.newMain.material.model.MaterialSource.b;
        com.yunke.helper.ui.newMain.material.model.MaterialMsgType v9_3 = v12_2;
        v1_2("row_2", "新加好友欢迎语", 0, kotlin.collections.CollectionsKt.listOf(new String[] {"欢迎", "自我介绍"})), "#欢迎  #自我介绍", v19_1, 0, kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel[] {new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(v9_3, "你好呀，我是 XX，很高兴认识你～", 0, 0, 0, 0, 0, 124, 0), new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType.g, 0, 0, 0, 0, 0, 0, 126, 0)})), 0, 320, 0);
        com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel v2_5 = new com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel;
        v2_5("row_3", "空关键词个人素材行", com.yunke.helper.ui.newMain.material.model.MaterialChgTag.b, 0, 0, v19_1, 0, kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(v9_3, "收到，您把订单号发我，这边帮您查一下售后进度～", 0, 0, 0, 0, 0, 124, 0)), 0, 344, 0);
        return kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel[] {v0_3, v1_2, v2_5, new com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel("row_4", "售后服务话术", 0, 0, 0, 0, 0, kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(v9_3, "收到～", 0, 0, 0, 0, 0, 124, 0)), 0, 376, 0)}));
    }

    private static final java.util.List previewMomentsRows()
    {
        String v2_0 = com.yunke.helper.ui.newMain.material.model.MaterialChgTag.a;
        int v5_2 = new java.util.ArrayList(3);
        com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel v1_5 = 0;
        while (v1_5 < 3) {
            v5_2.add(new com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel(0, 1, 0));
            v1_5++;
        }
        com.yunke.helper.ui.newMain.material.model.MaterialChgTag v4_3 = com.yunke.helper.ui.newMain.material.model.MaterialChgTag.b;
        return kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel[] {new com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel("moments_1", "Q4 促销朋友圈图文", v2_0, 0, 0, com.yunke.helper.ui.newMain.material.model.MaterialSource.a, new com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel("Q4 促销朋友圈图文", v2_0, 0, "国庆活动开始啦：全场满 10,000 减 1,500，老客户额外 95 折～", v5_2, 0, 36, 0), 0, 0, 408, 0), new com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel("moments_2", "单图生活圈素材", 0, 0, 0, com.yunke.helper.ui.newMain.material.model.MaterialSource.b, new com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel("单图生活圈素材", 0, "09-30", 0, kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel(0, 1, 0)), 0, 42, 0), 0, 0, 408, 0), new com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel("moments_3", "纯文字朋友圈文案", v4_3, 0, 0, 0, new com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel("纯文字朋友圈文案", v4_3, 0, "发票开具说明：下单后可在订单详情里自助申请电子发票，抬头类型支持个人 / 企业。", 0, 0, 52, 0), 0, 0, 440, 0)}));
    }
}
