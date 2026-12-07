package com.yunke.helper.assistreply.screen;
public final class AssistSuggestionCardKt {
    private static final long DOUBLE_TAP_WINDOW_MS = 350;
    private static final String ICON_ID_BADGE = "badge";
    private static final java.util.Map badgeInlineContent;
    private static final kotlin.jvm.functions.Function1 noOpIntent;

    static AssistSuggestionCardKt()
    {
        com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.badgeInlineContent = kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("badge", new androidx.compose.foundation.text.InlineTextContent(new androidx.compose.ui.text.Placeholder(androidx.compose.ui.unit.TextUnitKt.getSp(20), androidx.compose.ui.unit.TextUnitKt.getSp(16), androidx.compose.ui.text.PlaceholderVerticalAlign.Companion.getTextCenter-J6kI3mc(), 0), com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt.INSTANCE.getLambda-1$ui_yxz_dRelease())));
        com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.noOpIntent = com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$t.a;
        return;
    }

    private static final void AssistQuestionBadge(int p30, androidx.compose.runtime.Composer p31, int p32)
    {
        int v4_6;
        String v3_4 = p31.startRestartGroup(-1426962082);
        if ((p32 & 14) != 0) {
            v4_6 = p32;
        } else {
            int v4_4;
            if (!v3_4.changed(p30)) {
                v4_4 = 2;
            } else {
                v4_4 = 4;
            }
            v4_6 = (v4_4 | p32);
        }
        if (((v4_6 & 11) == 2) && (v3_4.getSkipping())) {
            v3_4.skipToGroupEnd();
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$a v24 = v3_4;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1426962082, p32, -1, "com.yunke.helper.assistreply.screen.AssistQuestionBadge (AssistSuggestionCard.kt:114)");
            }
            boolean v2_6 = com.yunke.helper.assistreply.screen.AssistPanelTokens.a;
            int v4_18 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 22))), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 7)))), v2_6.w(), 0, 2, 0);
            long v5_9 = androidx.compose.ui.Alignment.Companion.getCenter();
            v3_4.startReplaceableGroup(733328855);
            long v5_10 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v5_9, 0, v3_4, 6);
            v3_4.startReplaceableGroup(-1323940314);
            long v7_9 = ((androidx.compose.ui.unit.Density) v3_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v9_3 = ((androidx.compose.ui.unit.LayoutDirection) v3_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.text.font.FontWeight v10_4 = ((androidx.compose.ui.platform.ViewConfiguration) v3_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v12_2 = v11_2.getConstructor();
            int v4_20 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_18);
            if (v3_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v3_4.startReusableNode();
            if (!v3_4.getInserting()) {
                v3_4.useNode();
            } else {
                v3_4.createNode(v12_2);
            }
            v3_4.disableReusing();
            long v12_3 = androidx.compose.runtime.Updater.constructor-impl(v3_4);
            androidx.compose.runtime.Updater.set-impl(v12_3, v5_10, v11_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_3, v7_9, v11_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_3, v9_3, v11_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_3, v10_4, v11_2.getSetViewConfiguration());
            v3_4.enableReusing();
            v4_20.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v3_4)), v3_4, Integer.valueOf(0));
            v3_4.startReplaceableGroup(2058660585);
            v24 = v3_4;
            androidx.compose.material3.TextKt.Text--4IGK_g(String.valueOf((p30 + 1)), 0, v2_6.x(), androidx.compose.ui.unit.TextUnitKt.getSp(11), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v24, 200064, 0, 131026);
            v24.endReplaceableGroup();
            v24.endNode();
            v24.endReplaceableGroup();
            v24.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v2_2 = v24.endRestartGroup();
        if (v2_2) {
            v2_2.updateScope(new com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$a(p30, p32));
            return;
        } else {
            return;
        }
    }

    private static final void AssistQuestionSection(com.yunke.helper.assistreply.timeline.Suggestion p80, int p81, kotlin.jvm.functions.Function1 p82, androidx.compose.runtime.Composer p83, int p84)
    {
        String v5_0;
        androidx.compose.ui.text.font.FontWeight v12_5 = p83.startRestartGroup(887240613);
        if ((p84 & 14) != 0) {
            v5_0 = p84;
        } else {
            String v5_2;
            if (!v12_5.changed(p80)) {
                v5_2 = 2;
            } else {
                v5_2 = 4;
            }
            v5_0 = (v5_2 | p84);
        }
        if ((p84 & 112) == 0) {
            int v8_2;
            if (!v12_5.changed(p81)) {
                v8_2 = 16;
            } else {
                v8_2 = 32;
            }
            v5_0 |= v8_2;
        }
        if ((p84 & 896) == 0) {
            int v8_5;
            if (!v12_5.changedInstance(p82)) {
                v8_5 = 128;
            } else {
                v8_5 = 256;
            }
            v5_0 |= v8_5;
        }
        if (((v5_0 & 731) == 146) && (v12_5.getSkipping())) {
            v12_5.skipToGroupEnd();
            androidx.compose.ui.text.font.FontWeight v26_1 = v12_5;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(887240613, v5_0, -1, "com.yunke.helper.assistreply.screen.AssistQuestionSection (AssistSuggestionCard.kt:138)");
            }
            int v4_6 = p80.o();
            int v8_15 = new java.util.ArrayList();
            int v4_7 = v4_6.iterator();
            while (v4_7.hasNext()) {
                long v9_23 = ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v4_7.next()).j();
                if (v9_23 != 0) {
                    v8_15.add(v9_23);
                }
            }
            int v4_9 = new java.util.ArrayList();
            int v8_16 = v8_15.iterator();
            while (v8_16.hasNext()) {
                long v9_20 = v8_16.next();
                if (!kotlin.text.StringsKt.isBlank(((String) v9_20))) {
                    v4_9.add(v9_20);
                }
            }
            int v8_18 = ((String) kotlin.collections.CollectionsKt.firstOrNull(v4_9));
            if (v8_18 == 0) {
                v8_18 = "";
            }
            String v30;
            int v10_15 = ((String) kotlin.collections.CollectionsKt.lastOrNull(v4_9));
            if (v10_15 != 0) {
                v30 = v10_15;
            } else {
                v30 = "";
            }
            v12_5.startReplaceableGroup(-483455358);
            int v13_10 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.foundation.layout.Arrangement v31 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v32 = androidx.compose.ui.Alignment.Companion;
            long v9_28 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v31.getTop(), v32.getStart(), v12_5, 0);
            v12_5.startReplaceableGroup(-1323940314);
            long v14_14 = ((androidx.compose.ui.unit.Density) v12_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v15_11 = ((androidx.compose.ui.unit.LayoutDirection) v12_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v6_2 = ((androidx.compose.ui.platform.ViewConfiguration) v12_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v33 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v7_0 = v33.getConstructor();
            int v11_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v13_10);
            if (v12_5.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_5.startReusableNode();
            if (!v12_5.getInserting()) {
                v12_5.useNode();
            } else {
                v12_5.createNode(v7_0);
            }
            v12_5.disableReusing();
            long v7_1 = androidx.compose.runtime.Updater.constructor-impl(v12_5);
            androidx.compose.runtime.Updater.set-impl(v7_1, v9_28, v33.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_1, v14_14, v33.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_1, v15_11, v33.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_1, v6_2, v33.getSetViewConfiguration());
            v12_5.enableReusing();
            v11_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_5)), v12_5, Integer.valueOf(0));
            v12_5.startReplaceableGroup(2058660585);
            long v7_3 = v32.getCenterVertically();
            v12_5.startReplaceableGroup(693286680);
            long v7_4 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v31.getStart(), v7_3, v12_5, 48);
            v12_5.startReplaceableGroup(-1323940314);
            long v14_2 = ((androidx.compose.ui.unit.Density) v12_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v15_2 = ((androidx.compose.ui.unit.LayoutDirection) v12_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v9_6 = ((androidx.compose.ui.platform.ViewConfiguration) v12_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v10_3 = v33.getConstructor();
            int v11_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v13_10);
            if (v12_5.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_5.startReusableNode();
            if (!v12_5.getInserting()) {
                v12_5.useNode();
            } else {
                v12_5.createNode(v10_3);
            }
            v12_5.disableReusing();
            int v10_4 = androidx.compose.runtime.Updater.constructor-impl(v12_5);
            androidx.compose.runtime.Updater.set-impl(v10_4, v7_4, v33.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_4, v14_2, v33.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_4, v15_2, v33.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_4, v9_6, v33.getSetViewConfiguration());
            v12_5.enableReusing();
            v11_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_5)), v12_5, Integer.valueOf(0));
            v12_5.startReplaceableGroup(2058660585);
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.AssistQuestionBadge(p81, v12_5, ((v5_0 >> 3) & 14));
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v13_10, androidx.compose.ui.unit.Dp.constructor-impl(((float) 8))), v12_5, 6);
            com.yunke.helper.assistreply.screen.AssistPanelTokens v35 = com.yunke.helper.assistreply.screen.AssistPanelTokens.a;
            long v14_3 = v13_10;
            androidx.compose.ui.text.font.FontWeight$Companion v36 = androidx.compose.ui.text.font.FontWeight.Companion;
            androidx.compose.ui.text.font.FontWeight v26_0 = v12_5;
            androidx.compose.ui.text.style.TextOverflow$Companion v37 = androidx.compose.ui.text.style.TextOverflow.Companion;
            java.util.ArrayList v47 = v4_9;
            int v4_0 = v14_3;
            androidx.compose.material3.TextKt.Text--4IGK_g(v8_18, androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v14_3, 1065353216, 0, 2, 0), v35.z(), androidx.compose.ui.unit.TextUnitKt.getSp(14), 0, v36.getMedium(), 0, 0, 0, 0, 0, v37.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, 0, v26_0, 200064, 3120, 120784);
            androidx.compose.ui.text.font.FontWeight v12_1 = v26_0;
            v12_1.startReplaceableGroup(1536575750);
            if (p80.x() == com.yunke.helper.assistreply.timeline.SuggestionStatus.c) {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v4_0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 8))), v12_1, 6);
                String v5_12 = v32.getCenterVertically();
                v12_1.startReplaceableGroup(511388516);
                int v6_17 = (v12_1.changed(p82) | v12_1.changed(p80));
                long v7_9 = v12_1.rememberedValue();
                if ((v6_17 != 0) || (v7_9 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v7_9 = new com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$b(p82, p80);
                    v12_1.updateRememberedValue(v7_9);
                }
                v12_1.endReplaceableGroup();
                int v13_3 = v4_0;
                int v4_1 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v13_3, 0, 0, 0, ((kotlin.jvm.functions.Function0) v7_9), 7, 0);
                int v15_6 = v13_3;
                v12_1.startReplaceableGroup(693286680);
                String v5_13 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v31.getStart(), v5_12, v12_1, 48);
                v12_1.startReplaceableGroup(-1323940314);
                int v6_24 = ((androidx.compose.ui.unit.Density) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                long v7_14 = ((androidx.compose.ui.unit.LayoutDirection) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v8_9 = ((androidx.compose.ui.platform.ViewConfiguration) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                long v9_12 = v33.getConstructor();
                int v4_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_1);
                if (v12_1.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v12_1.startReusableNode();
                if (!v12_1.getInserting()) {
                    v12_1.useNode();
                } else {
                    v12_1.createNode(v9_12);
                }
                v12_1.disableReusing();
                long v9_13 = androidx.compose.runtime.Updater.constructor-impl(v12_1);
                androidx.compose.runtime.Updater.set-impl(v9_13, v5_13, v33.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v9_13, v6_24, v33.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v9_13, v7_14, v33.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v9_13, v8_9, v33.getSetViewConfiguration());
                v12_1.enableReusing();
                v4_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_1)), v12_1, Integer.valueOf(0));
                v12_1.startReplaceableGroup(2058660585);
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231352, v12_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v15_6, androidx.compose.ui.unit.Dp.constructor-impl(((float) 12))), 0, 0, 0, 0, v12_1, 440, 120);
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v15_6, androidx.compose.ui.unit.Dp.constructor-impl(((float) 2))), v12_1, 6);
                androidx.compose.ui.text.font.FontWeight v26_2 = v12_1;
                v4_0 = v15_6;
                androidx.compose.material3.TextKt.Text--4IGK_g("换一组", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(v35.A(), 0, androidx.compose.ui.unit.TextUnitKt.getSp(12), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554426, 0), v26_2, 6, 1572864, 65534);
                v12_1 = v26_2;
                v12_1.endReplaceableGroup();
                v12_1.endNode();
                v12_1.endReplaceableGroup();
                v12_1.endReplaceableGroup();
            }
            v12_1.endReplaceableGroup();
            v12_1.endReplaceableGroup();
            v12_1.endNode();
            v12_1.endReplaceableGroup();
            v12_1.endReplaceableGroup();
            v12_1.startReplaceableGroup(1371062186);
            if (v47.size() < 2) {
                v26_1 = v12_1;
            } else {
                float v1_4;
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v4_0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4))), v12_1, 6);
                v12_1.startReplaceableGroup(1536576796);
                if (v47.size() <= 2) {
                    v1_4 = 30;
                    v26_1 = v12_1;
                } else {
                    v26_1 = v12_1;
                    v1_4 = 30;
                    androidx.compose.material3.TextKt.Text--4IGK_g("...", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v4_0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 30)), 0, 0, 0, 14, 0), v35.z(), androidx.compose.ui.unit.TextUnitKt.getSp(14), 0, v36.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26_1, 200118, 0, 131024);
                }
                v26_1.endReplaceableGroup();
                androidx.compose.material3.TextKt.Text--4IGK_g(v30, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v4_0, androidx.compose.ui.unit.Dp.constructor-impl(((float) v1_4)), 0, 0, 0, 14, 0), v35.z(), androidx.compose.ui.unit.TextUnitKt.getSp(14), 0, v36.getMedium(), 0, 0, 0, 0, 0, v37.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, 0, v26_1, 200112, 3120, 120784);
            }
            v26_1.endReplaceableGroup();
            v26_1.endReplaceableGroup();
            v26_1.endNode();
            v26_1.endReplaceableGroup();
            v26_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        float v1_8 = v26_1.endRestartGroup();
        if (v1_8 != 0) {
            v1_8.updateScope(new com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$c(p80, p81, p82, p84));
            return;
        } else {
            return;
        }
    }

    private static final void AssistScriptCard(com.yunke.helper.assistreply.timeline.Suggestion p35, boolean p36, kotlin.jvm.functions.Function1 p37, androidx.compose.runtime.Composer p38, int p39)
    {
        StringBuilder v4_0;
        String v8_19 = p38.startRestartGroup(-129079756);
        if ((p39 & 14) != 0) {
            v4_0 = p39;
        } else {
            StringBuilder v4_7;
            if (!v8_19.changed(p35)) {
                v4_7 = 2;
            } else {
                v4_7 = 4;
            }
            v4_0 = (v4_7 | p39);
        }
        if ((p39 & 112) == 0) {
            int v5_10;
            if (!v8_19.changed(p36)) {
                v5_10 = 16;
            } else {
                v5_10 = 32;
            }
            v4_0 |= v5_10;
        }
        if ((p39 & 896) == 0) {
            int v5_13;
            if (!v8_19.changedInstance(p37)) {
                v5_13 = 128;
            } else {
                v5_13 = 256;
            }
            v4_0 |= v5_13;
        }
        if (((v4_0 & 731) == 146) && (v8_19.getSkipping())) {
            v8_19.skipToGroupEnd();
            int v29_2 = v8_19;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-129079756, p39, -1, "com.yunke.helper.assistreply.screen.AssistScriptCard (AssistSuggestionCard.kt:214)");
            }
            v8_19.startReplaceableGroup(-492369756);
            StringBuilder v4_27 = v8_19.rememberedValue();
            int v5_16 = androidx.compose.runtime.Composer.Companion;
            if (v4_27 == v5_16.getEmpty()) {
                v4_27 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(0, 0, 2, 0);
                v8_19.updateRememberedValue(v4_27);
            }
            v8_19.endReplaceableGroup();
            StringBuilder v4_28 = ((androidx.compose.runtime.MutableState) v4_27);
            v8_19.startReplaceableGroup(773894976);
            v8_19.startReplaceableGroup(-492369756);
            boolean v0_19 = v8_19.rememberedValue();
            if (v0_19 == v5_16.getEmpty()) {
                int v5_19 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, v8_19));
                v8_19.updateRememberedValue(v5_19);
                v0_19 = v5_19;
            }
            v8_19.endReplaceableGroup();
            int v5_20 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) v0_19).getCoroutineScope();
            v8_19.endReplaceableGroup();
            com.yunke.helper.assistreply.timeline.SuggestionStatus v11_1 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.assistreply.screen.AssistPanelTokens v34 = com.yunke.helper.assistreply.screen.AssistPanelTokens.a;
            boolean v0_4 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v11_1, 0, 1, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 11)))), v34.J(), 0, 0, 6, 0), p35.t(), p35.x(), new com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$d(p35, p37, p36, v4_28, v5_20, 0)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 11)));
            v8_19.startReplaceableGroup(-483455358);
            StringBuilder v4_6 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v8_19, 0);
            v8_19.startReplaceableGroup(-1323940314);
            int v5_5 = ((androidx.compose.ui.unit.Density) v8_19.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v9_3 = ((androidx.compose.ui.unit.LayoutDirection) v8_19.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v13_3 = ((androidx.compose.ui.platform.ViewConfiguration) v8_19.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v14_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v15_1 = v14_0.getConstructor();
            boolean v0_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_4);
            if (v8_19.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8_19.startReusableNode();
            if (!v8_19.getInserting()) {
                v8_19.useNode();
            } else {
                v8_19.createNode(v15_1);
            }
            String v6_4;
            StringBuilder v4_14;
            boolean v0_8;
            int v5_8;
            v8_19.disableReusing();
            int v15_2 = androidx.compose.runtime.Updater.constructor-impl(v8_19);
            androidx.compose.runtime.Updater.set-impl(v15_2, v4_6, v14_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_2, v5_5, v14_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_2, v9_3, v14_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_2, v13_3, v14_0.getSetViewConfiguration());
            v8_19.enableReusing();
            v0_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_19)), v8_19, Integer.valueOf(0));
            v8_19.startReplaceableGroup(2058660585);
            if (p35.x() != com.yunke.helper.assistreply.timeline.SuggestionStatus.d) {
                v6_4 = v8_19;
                v4_14 = v11_1;
                v0_8 = 2;
                v5_8 = 11;
                int v9_4 = com.yunke.helper.assistreply.timeline.SuggestionStatus.a;
                if ((p35.x() != v9_4) && ((p35.x() != com.yunke.helper.assistreply.timeline.SuggestionStatus.b) || (p35.p().length() != 0))) {
                    v6_4.startReplaceableGroup(-323311387);
                    String v8_6 = new androidx.compose.ui.text.AnnotatedString$Builder(0, 1, 0);
                    androidx.compose.foundation.text.InlineTextContentKt.appendInlineContent$default(v8_6, "badge", 0, 2, 0);
                    v8_6.append(p35.p());
                    androidx.compose.material3.TextKt.Text-IbK3jfQ(v8_6.toAnnotatedString(), 0, v34.I(), androidx.compose.ui.unit.TextUnitKt.getSp(13), 0, 0, 0, 0, 0, 0, androidx.compose.ui.unit.TextUnitKt.getSp(20), 0, 0, 0, 0, com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.badgeInlineContent, 0, 0, v6_4, 3456, 262150, 228338);
                    v6_4.endReplaceableGroup();
                } else {
                    String v8_10;
                    v6_4.startReplaceableGroup(-323311749);
                    if (p35.x() != v9_4) {
                        v8_10 = "生成中";
                    } else {
                        v8_10 = "辅助中";
                    }
                    com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.WaitingDotsText(v8_10, v6_4, 0);
                    v6_4.endReplaceableGroup();
                }
            } else {
                v8_19.startReplaceableGroup(-323312072);
                int v29_1 = v8_19;
                v5_8 = 11;
                v4_14 = v11_1;
                v0_8 = 2;
                androidx.compose.material3.TextKt.Text--4IGK_g("生成失败，请点击重试", 0, v34.g(), androidx.compose.ui.unit.TextUnitKt.getSp(12), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v29_1, 3462, 0, 131058);
                v6_4 = v29_1;
                v6_4.endReplaceableGroup();
            }
            v6_4.startReplaceableGroup(-384905904);
            if (p35.o().size() <= v0_8) {
                v29_2 = v6_4;
            } else {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v4_14, androidx.compose.ui.unit.Dp.constructor-impl(((float) 6))), v6_4, 6);
                boolean v0_13 = p35.o().size();
                StringBuilder v4_19 = new StringBuilder();
                v4_19.append("已合并");
                v4_19.append(v0_13);
                v4_19.append("条对话消息分析");
                v29_2 = v6_4;
                androidx.compose.material3.TextKt.Text--4IGK_g(v4_19.toString(), 0, v34.a(), androidx.compose.ui.unit.TextUnitKt.getSp(v5_8), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v29_2, 3456, 0, 131058);
            }
            v29_2.endReplaceableGroup();
            v29_2.endReplaceableGroup();
            v29_2.endNode();
            v29_2.endReplaceableGroup();
            v29_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v0_16 = v29_2.endRestartGroup();
        if (v0_16) {
            v0_16.updateScope(new com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$e(p35, p36, p37, p39));
            return;
        } else {
            return;
        }
    }

    private static final void AssistScriptCard$fireSingleTap(com.yunke.helper.assistreply.timeline.Suggestion p2, kotlin.jvm.functions.Function1 p3)
    {
        com.yunke.helper.assistreply.model.AssistPanelIntent$FillClicked v0_5 = com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$WhenMappings.a[p2.x().ordinal()];
        if (v0_5 == 1) {
            p3.invoke(new com.yunke.helper.assistreply.model.AssistPanelIntent$RefreshClicked(p2.t()));
            return;
        } else {
            if ((v0_5 != 2) && (v0_5 != 3)) {
                p3.invoke(new com.yunke.helper.assistreply.model.AssistPanelIntent$FillClicked(p2.t()));
            }
            return;
        }
    }

    private static final kotlinx.coroutines.Job AssistScriptCard$lambda$10(androidx.compose.runtime.MutableState p0)
    {
        return ((kotlinx.coroutines.Job) p0.getValue());
    }

    private static final void AssistScriptCard$lambda$11(androidx.compose.runtime.MutableState p0, kotlinx.coroutines.Job p1)
    {
        p0.setValue(p1);
        return;
    }

    public static final void AssistSuggestionCard(com.yunke.helper.assistreply.timeline.Suggestion p24, int p25, boolean p26, kotlin.jvm.functions.Function1 p27, String p28, kotlin.jvm.functions.Function1 p29, kotlin.jvm.functions.Function1 p30, androidx.compose.runtime.Composer p31, int p32, int p33)
    {
        java.util.List v5_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "suggestion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "onIntent");
        androidx.compose.runtime.Composer v13 = p31.startRestartGroup(906283707);
        if ((p33 & 1) == 0) {
            if ((p32 & 14) != 0) {
                v5_1 = p32;
            } else {
                java.util.List v5_6;
                if (!v13.changed(p24)) {
                    v5_6 = 2;
                } else {
                    v5_6 = 4;
                }
                v5_1 = (v5_6 | p32);
            }
        } else {
            v5_1 = (p32 | 6);
        }
        if ((p33 & 2) == 0) {
            if ((p32 & 112) == 0) {
                kotlin.jvm.functions.Function1 v7_5;
                if (!v13.changed(p25)) {
                    v7_5 = 16;
                } else {
                    v7_5 = 32;
                }
                v5_1 |= v7_5;
            }
        } else {
            v5_1 |= 48;
        }
        if ((p33 & 4) == 0) {
            if ((p32 & 896) == 0) {
                kotlin.jvm.functions.Function1 v7_9;
                if (!v13.changed(p26)) {
                    v7_9 = 128;
                } else {
                    v7_9 = 256;
                }
                v5_1 |= v7_9;
            }
        } else {
            v5_1 |= 384;
        }
        if ((p33 & 8) == 0) {
            if ((p32 & 7168) == 0) {
                kotlin.jvm.functions.Function1 v7_13;
                if (!v13.changedInstance(p27)) {
                    v7_13 = 1024;
                } else {
                    v7_13 = 2048;
                }
                v5_1 |= v7_13;
            }
        } else {
            v5_1 |= 3072;
        }
        float v9_0;
        kotlin.jvm.functions.Function1 v7_14 = (p33 & 16);
        if (v7_14 == null) {
            if ((57344 & p32) != 0) {
                v9_0 = p28;
            } else {
                java.util.List v10_16;
                v9_0 = p28;
                if (!v13.changed(p28)) {
                    v10_16 = 8192;
                } else {
                    v10_16 = 16384;
                }
                v5_1 |= v10_16;
            }
        } else {
            v5_1 |= 24576;
        }
        com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$f v11_0;
        java.util.List v10_17 = (p33 & 32);
        if (v10_17 == null) {
            if ((458752 & p32) != 0) {
                v11_0 = p29;
            } else {
                kotlin.jvm.functions.Function0 v12_13;
                v11_0 = p29;
                if (!v13.changedInstance(p29)) {
                    v12_13 = 65536;
                } else {
                    v12_13 = 131072;
                }
                v5_1 |= v12_13;
            }
        } else {
            v5_1 |= 196608;
        }
        int v14_0;
        kotlin.jvm.functions.Function0 v12_14 = (p33 & 64);
        if (v12_14 == null) {
            if ((3670016 & p32) != 0) {
                v14_0 = p30;
            } else {
                int v15_14;
                v14_0 = p30;
                if (!v13.changedInstance(p30)) {
                    v15_14 = 524288;
                } else {
                    v15_14 = 1048576;
                }
                v5_1 |= v15_14;
            }
        } else {
            v5_1 |= 1572864;
        }
        if (((2995931 & v5_1) == 599186) && (v13.getSkipping())) {
            v13.skipToGroupEnd();
            java.util.List v5_2 = v9_0;
            kotlin.jvm.functions.Function1 v7_0 = v14_0;
        } else {
            if (v7_14 != null) {
                v9_0 = 0;
            }
            if (v10_17 != null) {
                v11_0 = com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$f.a;
            }
            if (v12_14 == null) {
                v7_0 = v14_0;
            } else {
                v7_0 = com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$g.a;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(906283707, v5_1, -1, "com.yunke.helper.assistreply.screen.AssistSuggestionCard (AssistSuggestionCard.kt:71)");
            }
            boolean v0_0 = androidx.compose.ui.Modifier.Companion;
            java.util.List v10_4 = com.yunke.helper.assistreply.screen.AssistPanelTokens.a;
            int v6_10 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_0, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4)), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 11))), 0, v10_4.c(), v10_4.c(), 4, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 11)))), v10_4.b(), 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4621537642612260864)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4621537642612260864)));
            v13.startReplaceableGroup(-483455358);
            java.util.List v10_11 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v13, 0);
            v13.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function0 v12_9 = ((androidx.compose.ui.unit.Density) v13.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v15_7 = ((androidx.compose.ui.unit.LayoutDirection) v13.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v14_9 = ((androidx.compose.ui.platform.ViewConfiguration) v13.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v16_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            String v31_1 = v5_1;
            java.util.List v5_7 = v16_1.getConstructor();
            int v6_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_10);
            if (v13.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13.startReusableNode();
            if (!v13.getInserting()) {
                v13.useNode();
            } else {
                v13.createNode(v5_7);
            }
            java.util.List v10_13;
            int v6_17;
            int v2_1;
            v13.disableReusing();
            java.util.List v5_8 = androidx.compose.runtime.Updater.constructor-impl(v13);
            androidx.compose.runtime.Updater.set-impl(v5_8, v10_11, v16_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v5_8, v12_9, v16_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v5_8, v15_7, v16_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v5_8, v14_9, v16_1.getSetViewConfiguration());
            v13.enableReusing();
            v6_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13)), v13, Integer.valueOf(0));
            v13.startReplaceableGroup(2058660585);
            java.util.List v5_12 = (v31_1 & 14);
            int v8_5 = (v31_1 >> 3);
            java.util.List v10_12 = (v8_5 & 896);
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.AssistQuestionSection(p24, p25, p27, v13, ((v31_1 & 126) | v10_12));
            v13.startReplaceableGroup(1561540836);
            if (p24.u().isEmpty()) {
                v6_17 = v10_12;
                v2_1 = 6;
                v10_13 = v9_0;
            } else {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 6))), v13, 6);
                v6_17 = v10_12;
                v10_13 = v9_0;
                float v9_1 = p24.u();
                v13.startReplaceableGroup(511388516);
                int v14_12 = (v13.changed(v7_0) | v13.changed(p24));
                int v15_9 = v13.rememberedValue();
                if ((v14_12 != 0) || (v15_9 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v15_9 = new com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$h(v7_0, p24);
                    v13.updateRememberedValue(v15_9);
                }
                v13.endReplaceableGroup();
                int v14_15 = (v31_1 >> 9);
                v2_1 = 6;
                com.yunke.helper.assistreply.screen.AssistMatchSectionKt.AssistMatchSection(v9_1, v10_13, v11_0, ((kotlin.jvm.functions.Function0) v15_9), v13, (((v14_15 & 112) | 8) | (v14_15 & 896)), 0);
            }
            v13.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_0, androidx.compose.ui.unit.Dp.constructor-impl(((float) v2_1))), v13, v2_1);
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.AssistScriptCard(p24, p26, p27, v13, (((v8_5 & 112) | v5_12) | v6_17));
            v13.endReplaceableGroup();
            v13.endNode();
            v13.endReplaceableGroup();
            v13.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v5_2 = v10_13;
        }
        int v6_21 = v11_0;
        java.util.List v10_14 = v13.endRestartGroup();
        if (v10_14 != null) {
            v10_14.updateScope(new com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$i(p24, p25, p26, p27, v5_2, v6_21, v7_0, p32, p33));
            return;
        } else {
            return;
        }
    }

    private static final void CardPreviewStage(kotlin.jvm.functions.Function2 p11, androidx.compose.runtime.Composer p12, int p13)
    {
        int v1_1;
        androidx.compose.runtime.ScopeUpdateScope v12_2 = p12.startRestartGroup(2141165557);
        if ((p13 & 14) != 0) {
            v1_1 = p13;
        } else {
            int v1_0;
            if (!v12_2.changedInstance(p11)) {
                v1_0 = 2;
            } else {
                v1_0 = 4;
            }
            v1_1 = (v1_0 | p13);
        }
        if (((v1_1 & 11) == 2) && (v12_2.getSkipping())) {
            v12_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(2141165557, v1_1, -1, "com.yunke.helper.assistreply.screen.CardPreviewStage (AssistSuggestionCard.kt:416)");
            }
            boolean v0_9 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), androidx.compose.ui.graphics.ColorKt.Color(4293783021), 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)));
            v12_2.startReplaceableGroup(733328855);
            androidx.compose.runtime.SkippableUpdater v2_14 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v12_2, 0);
            v12_2.startReplaceableGroup(-1323940314);
            androidx.compose.ui.unit.Density v4_4 = ((androidx.compose.ui.unit.Density) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v5_3 = ((androidx.compose.ui.unit.LayoutDirection) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v6_3 = ((androidx.compose.ui.platform.ViewConfiguration) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v7 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v8_1 = v7.getConstructor();
            boolean v0_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_9);
            if (v12_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_2.startReusableNode();
            if (!v12_2.getInserting()) {
                v12_2.useNode();
            } else {
                v12_2.createNode(v8_1);
            }
            v12_2.disableReusing();
            androidx.compose.runtime.Composer v8_2 = androidx.compose.runtime.Updater.constructor-impl(v12_2);
            androidx.compose.runtime.Updater.set-impl(v8_2, v2_14, v7.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_2, v4_4, v7.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_2, v5_3, v7.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_2, v6_3, v7.getSetViewConfiguration());
            v12_2.enableReusing();
            v0_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_2)), v12_2, Integer.valueOf(0));
            v12_2.startReplaceableGroup(2058660585);
            p11.invoke(v12_2, Integer.valueOf((v1_1 & 14)));
            v12_2.endReplaceableGroup();
            v12_2.endNode();
            v12_2.endReplaceableGroup();
            v12_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v12_1 = v12_2.endRestartGroup();
        if (v12_1 != null) {
            v12_1.updateScope(new com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$j(p11, p13));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewCardDoneMulti(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(1834696076);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1834696076, p4, -1, "com.yunke.helper.assistreply.screen.PreviewCardDoneMulti (AssistSuggestionCard.kt:446)");
            }
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.CardPreviewStage(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt.INSTANCE.getLambda-3$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$k(p4));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewCardDoneSingle(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(445293573);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(445293573, p4, -1, "com.yunke.helper.assistreply.screen.PreviewCardDoneSingle (AssistSuggestionCard.kt:429)");
            }
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.CardPreviewStage(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt.INSTANCE.getLambda-2$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$l(p4));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewCardFailed(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-390333614);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-390333614, p4, -1, "com.yunke.helper.assistreply.screen.PreviewCardFailed (AssistSuggestionCard.kt:502)");
            }
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.CardPreviewStage(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt.INSTANCE.getLambda-6$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$m(p4));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewCardFailedWithMatches(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(966053811);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(966053811, p4, -1, "com.yunke.helper.assistreply.screen.PreviewCardFailedWithMatches (AssistSuggestionCard.kt:537)");
            }
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.CardPreviewStage(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt.INSTANCE.getLambda-8$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$n(p4));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewCardMatchExpanded(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-913888411);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-913888411, p4, -1, "com.yunke.helper.assistreply.screen.PreviewCardMatchExpanded (AssistSuggestionCard.kt:555)");
            }
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.CardPreviewStage(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt.INSTANCE.getLambda-9$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$o(p4));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewCardPending(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-977780404);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-977780404, p4, -1, "com.yunke.helper.assistreply.screen.PreviewCardPending (AssistSuggestionCard.kt:468)");
            }
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.CardPreviewStage(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt.INSTANCE.getLambda-4$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$p(p4));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewCardStreaming(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-281654495);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-281654495, p4, -1, "com.yunke.helper.assistreply.screen.PreviewCardStreaming (AssistSuggestionCard.kt:485)");
            }
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.CardPreviewStage(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt.INSTANCE.getLambda-5$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$q(p4));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewCardWithMatches(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(577157782);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(577157782, p4, -1, "com.yunke.helper.assistreply.screen.PreviewCardWithMatches (AssistSuggestionCard.kt:519)");
            }
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.CardPreviewStage(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt.INSTANCE.getLambda-7$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$r(p4));
            return;
        } else {
            return;
        }
    }

    private static final void WaitingDotsText(String p29, androidx.compose.runtime.Composer p30, int p31)
    {
        com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$s v3_4;
        androidx.compose.runtime.Composer v8 = p30.startRestartGroup(772683828);
        if ((p31 & 14) != 0) {
            v3_4 = p31;
        } else {
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$s v3_3;
            if (!v8.changed(p29)) {
                v3_3 = 2;
            } else {
                v3_3 = 4;
            }
            v3_4 = (v3_3 | p31);
        }
        if (((v3_4 & 11) == 2) && (v8.getSkipping())) {
            v8.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(772683828, p31, -1, "com.yunke.helper.assistreply.screen.WaitingDotsText (AssistSuggestionCard.kt:347)");
            }
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$s v3_11 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(androidx.compose.animation.core.InfiniteTransitionKt.rememberInfiniteTransition(0, v8, 0, 1), 1065353216, 1082130432, androidx.compose.animation.core.AnimationSpecKt.infiniteRepeatable-9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(900, 0, androidx.compose.animation.core.EasingKt.getLinearEasing(), 2, 0), 0, 0, 6, 0), 0, v8, ((androidx.compose.animation.core.InfiniteTransition.$stable | 432) | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9)), 8);
            int v4_6 = new androidx.compose.ui.text.AnnotatedString$Builder(0, 1, 0);
            androidx.compose.foundation.text.InlineTextContentKt.appendInlineContent$default(v4_6, "badge", 0, 2, 0);
            v4_6.append(p29);
            v4_6.append(kotlin.text.StringsKt.repeat(".", kotlin.ranges.RangesKt.coerceIn(((int) com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.WaitingDotsText$lambda$14(v3_11)), 1, 3)));
            androidx.compose.runtime.Composer v25 = v8;
            androidx.compose.material3.TextKt.Text-IbK3jfQ(v4_6.toAnnotatedString(), 0, com.yunke.helper.assistreply.screen.AssistPanelTokens.a.K(), androidx.compose.ui.unit.TextUnitKt.getSp(13), 0, 0, 0, 0, 0, 0, androidx.compose.ui.unit.TextUnitKt.getSp(20), 0, 0, 0, 0, com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.badgeInlineContent, 0, 0, v25, 3456, 262150, 228338);
            v8 = v25;
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v2_1 = v8.endRestartGroup();
        if (v2_1 != null) {
            v2_1.updateScope(new com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$s(p29, p31));
            return;
        } else {
            return;
        }
    }

    private static final float WaitingDotsText$lambda$14(androidx.compose.runtime.State p0)
    {
        return ((Number) p0.getValue()).floatValue();
    }

    public static final synthetic void access$AssistQuestionBadge(int p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.AssistQuestionBadge(p0, p1, p2);
        return;
    }

    public static final synthetic void access$AssistQuestionSection(com.yunke.helper.assistreply.timeline.Suggestion p0, int p1, kotlin.jvm.functions.Function1 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.AssistQuestionSection(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$AssistScriptCard(com.yunke.helper.assistreply.timeline.Suggestion p0, boolean p1, kotlin.jvm.functions.Function1 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.AssistScriptCard(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$AssistScriptCard$fireSingleTap(com.yunke.helper.assistreply.timeline.Suggestion p0, kotlin.jvm.functions.Function1 p1)
    {
        com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.AssistScriptCard$fireSingleTap(p0, p1);
        return;
    }

    public static final synthetic kotlinx.coroutines.Job access$AssistScriptCard$lambda$10(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.AssistScriptCard$lambda$10(p0);
    }

    public static final synthetic void access$AssistScriptCard$lambda$11(androidx.compose.runtime.MutableState p0, kotlinx.coroutines.Job p1)
    {
        com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.AssistScriptCard$lambda$11(p0, p1);
        return;
    }

    public static final synthetic void access$CardPreviewStage(kotlin.jvm.functions.Function2 p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.CardPreviewStage(p0, p1, p2);
        return;
    }

    public static final synthetic void access$PreviewCardDoneMulti(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.PreviewCardDoneMulti(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewCardDoneSingle(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.PreviewCardDoneSingle(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewCardFailed(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.PreviewCardFailed(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewCardFailedWithMatches(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.PreviewCardFailedWithMatches(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewCardMatchExpanded(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.PreviewCardMatchExpanded(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewCardPending(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.PreviewCardPending(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewCardStreaming(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.PreviewCardStreaming(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewCardWithMatches(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.PreviewCardWithMatches(p0, p1);
        return;
    }

    public static final synthetic void access$WaitingDotsText(String p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.WaitingDotsText(p0, p1, p2);
        return;
    }

    public static final synthetic kotlin.jvm.functions.Function1 access$getNoOpIntent$p()
    {
        return com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.noOpIntent;
    }

    public static final synthetic java.util.List access$previewMatchRows(int p0)
    {
        return com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.previewMatchRows(p0);
    }

    public static final synthetic com.yunke.helper.assistreply.timeline.Suggestion access$previewSuggestion(java.util.List p0, String p1, com.yunke.helper.assistreply.timeline.SuggestionStatus p2, java.util.List p3)
    {
        return com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.previewSuggestion(p0, p1, p2, p3);
    }

    private static final java.util.List previewMatchRows(int p15)
    {
        java.util.Iterator v0_1 = new kotlin.ranges.IntRange(1, p15);
        java.util.ArrayList v15_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_1, 10));
        java.util.Iterator v0_2 = v0_1.iterator();
        while (v0_2.hasNext()) {
            com.yunke.helper.ui.newMain.material.model.MaterialSource v2_5;
            com.yunke.helper.ui.newMain.material.model.MaterialSource v2_3 = ((kotlin.collections.IntIterator) v0_2).nextInt();
            String v4_1 = new StringBuilder();
            v4_1.append("m");
            v4_1.append(v2_3);
            String v4_2 = v4_1.toString();
            if ((v2_3 % 2) != 1) {
                v2_5 = com.yunke.helper.ui.newMain.material.model.MaterialSource.b;
            } else {
                v2_5 = com.yunke.helper.ui.newMain.material.model.MaterialSource.a;
            }
            v15_2.add(new com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel(v4_2, "产品功能演示话术", 0, 0, 0, v2_5, 0, 0, "您好，产品按配置分三档：标准版、旗舰...", 216, 0));
        }
        return v15_2;
    }

    static synthetic java.util.List previewMatchRows$default(int p0, int p1, Object p2)
    {
        if ((p1 & 1) != 0) {
            p0 = 8;
        }
        return com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.previewMatchRows(p0);
    }

    private static final com.yunke.helper.assistreply.timeline.Suggestion previewSuggestion(java.util.List p13, String p14, com.yunke.helper.assistreply.timeline.SuggestionStatus p15, java.util.List p16)
    {
        java.util.ArrayList v5_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p13, 10));
        com.yunke.helper.assistreply.timeline.Suggestion v0_5 = p13.iterator();
        while (v0_5.hasNext()) {
            long v9_2 = ((String) v0_5.next());
            String v1_3 = new StringBuilder();
            v1_3.append("K|K|");
            v1_3.append(v9_2);
            v5_1.add(new com.yunke.helper.accessibility.chatdetect.VisibleMessage(v1_3.toString(), "K", v9_2, 0, Long.valueOf(1727000000000), Boolean.TRUE));
        }
        com.yunke.helper.assistreply.timeline.Suggestion v0_0 = 1;
        if (p13.size() <= 1) {
            v0_0 = 0;
        }
        return new com.yunke.helper.assistreply.timeline.Suggestion("preview", "preview", "preview", com.yunke.helper.assistreply.aggregate.TriggerSource.b, v5_1, v0_0, 0, p14, 1727000000000, p15, p16);
    }

    static synthetic com.yunke.helper.assistreply.timeline.Suggestion previewSuggestion$default(java.util.List p0, String p1, com.yunke.helper.assistreply.timeline.SuggestionStatus p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 8) != 0) {
            p3 = kotlin.collections.CollectionsKt.emptyList();
        }
        return com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.previewSuggestion(p0, p1, p2, p3);
    }
}
