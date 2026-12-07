package com.yunke.helper.assistreply.screen;
public final class AssistPanelHeaderKt {

    public static final void AssistPanelHeader(boolean p72, kotlin.jvm.functions.Function0 p73, androidx.compose.runtime.Composer p74, int p75, int p76)
    {
        androidx.compose.ui.graphics.painter.Painter v4_0;
        androidx.compose.runtime.Composer v11_3 = p74.startRestartGroup(-554201678);
        if ((p76 & 1) == 0) {
            if ((p75 & 14) != 0) {
                v4_0 = p75;
            } else {
                androidx.compose.ui.graphics.painter.Painter v4_2;
                if (!v11_3.changed(p72)) {
                    v4_2 = 2;
                } else {
                    v4_2 = 4;
                }
                v4_0 = (v4_2 | p75);
            }
        } else {
            v4_0 = (p75 | 6);
        }
        kotlin.jvm.functions.Function0 v6_1;
        int v5_1 = (p76 & 2);
        if (v5_1 == 0) {
            if ((p75 & 112) != 0) {
                v6_1 = p73;
            } else {
                int v7_4;
                v6_1 = p73;
                if (!v11_3.changedInstance(p73)) {
                    v7_4 = 16;
                } else {
                    v7_4 = 32;
                }
                v4_0 |= v7_4;
            }
        } else {
            v4_0 |= 48;
        }
        if (((v4_0 & 91) == 18) && (v11_3.getSkipping())) {
            v11_3.skipToGroupEnd();
            androidx.compose.runtime.Composer v25_2 = v11_3;
        } else {
            kotlin.jvm.functions.Function0 v29;
            if (v5_1 == 0) {
                v29 = v6_1;
            } else {
                v29 = com.yunke.helper.assistreply.screen.AssistPanelHeaderKt$a.a;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-554201678, p75, -1, "com.yunke.helper.assistreply.screen.AssistPanelHeader (AssistPanelHeader.kt:51)");
            }
            androidx.compose.ui.Modifier$Companion v3_2 = androidx.compose.ui.Modifier.Companion;
            int v8_7 = androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v3_2, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(1111228416));
            v11_3.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v30 = androidx.compose.ui.Alignment.Companion;
            int v10_14 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v30.getTopStart(), 0, v11_3, 0);
            v11_3.startReplaceableGroup(-1323940314);
            int v14_8 = ((androidx.compose.ui.unit.Density) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v15_10 = ((androidx.compose.ui.unit.LayoutDirection) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v7_12 = ((androidx.compose.ui.platform.ViewConfiguration) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v31 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v9_17 = v31.getConstructor();
            int v8_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v8_7);
            if (v11_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_3.startReusableNode();
            if (!v11_3.getInserting()) {
                v11_3.useNode();
            } else {
                v11_3.createNode(v9_17);
            }
            v11_3.disableReusing();
            int v9_0 = androidx.compose.runtime.Updater.constructor-impl(v11_3);
            androidx.compose.runtime.Updater.set-impl(v9_0, v10_14, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_0, v14_8, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_0, v15_10, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_0, v7_12, v31.getSetViewConfiguration());
            v11_3.enableReusing();
            v8_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_3)), v11_3, Integer.valueOf(0));
            v11_3.startReplaceableGroup(2058660585);
            int v8_0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            int v9_6 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v3_2, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 17)), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 38)), 0, 10, 0);
            int v10_3 = v30.getCenterVertically();
            v11_3.startReplaceableGroup(693286680);
            int v10_4 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v10_3, v11_3, 48);
            v11_3.startReplaceableGroup(-1323940314);
            int v12_6 = ((androidx.compose.ui.unit.Density) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v14_3 = ((androidx.compose.ui.unit.LayoutDirection) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v15_2 = ((androidx.compose.ui.platform.ViewConfiguration) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.graphics.painter.Painter v4_3 = v31.getConstructor();
            int v9_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v9_6);
            if (v11_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_3.startReusableNode();
            if (!v11_3.getInserting()) {
                v11_3.useNode();
            } else {
                v11_3.createNode(v4_3);
            }
            androidx.compose.runtime.Composer v11_1;
            int v1_1;
            boolean v0_1;
            v11_3.disableReusing();
            androidx.compose.ui.graphics.painter.Painter v4_4 = androidx.compose.runtime.Updater.constructor-impl(v11_3);
            androidx.compose.runtime.Updater.set-impl(v4_4, v10_4, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v4_4, v12_6, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v4_4, v14_3, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v4_4, v15_2, v31.getSetViewConfiguration());
            v11_3.enableReusing();
            v9_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_3)), v11_3, Integer.valueOf(0));
            v11_3.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v3_2, androidx.compose.ui.unit.Dp.constructor-impl(((float) 7))), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()), com.yunke.helper.assistreply.screen.AssistPanelHeaderKt.headerStatusDotColor(p72), 0, 2, 0), v11_3, 0);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v3_2, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4619004367821864960))), v11_3, 6);
            if (!p72) {
                v0_1 = v8_0;
                v1_1 = 6;
                v11_3.startReplaceableGroup(1017302169);
                androidx.compose.runtime.Composer v25_0 = v11_3;
                androidx.compose.material3.TextKt.Text--4IGK_g(com.yunke.helper.assistreply.screen.AssistPanelHeaderKt.headerStatusText(p72), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.assistreply.screen.AssistPanelTokens.a.j(), 0, androidx.compose.ui.unit.TextUnitKt.getSp(14), androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554418, 0), v25_0, 0, 1575984, 55294);
                v11_1 = v25_0;
                v11_1.endReplaceableGroup();
            } else {
                v11_3.startReplaceableGroup(1017301813);
                androidx.compose.runtime.Composer v25_1 = v11_3;
                int v33 = 1;
                int v37 = 2058660585;
                v0_1 = v8_0;
                v1_1 = 6;
                androidx.compose.material3.TextKt.Text--4IGK_g(com.yunke.helper.assistreply.screen.AssistPanelHeaderKt.headerStatusText(p72), 0, com.yunke.helper.assistreply.screen.AssistPanelTokens.a.k(), androidx.compose.ui.unit.TextUnitKt.getSp(14), 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, 0, v25_1, 3456, 3120, 120818);
                v11_1 = v25_1;
                v11_1.endReplaceableGroup();
            }
            v11_1.endReplaceableGroup();
            v11_1.endNode();
            v11_1.endReplaceableGroup();
            v11_1.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v16_4 = v29;
            boolean v0_3 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v0_1.align(v3_2, v30.getTopEnd()), androidx.compose.ui.unit.Dp.constructor-impl(((float) 29)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 18))), 0, 0, 0, v16_4, 7, 0);
            androidx.compose.ui.graphics.painter.Painter v4_25 = v30.getCenter();
            v11_1.startReplaceableGroup(733328855);
            int v1_2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v4_25, 0, v11_1, v1_1);
            v11_1.startReplaceableGroup(-1323940314);
            androidx.compose.ui.graphics.painter.Painter v4_28 = ((androidx.compose.ui.unit.Density) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function0 v6_6 = ((androidx.compose.ui.unit.LayoutDirection) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v7_8 = ((androidx.compose.ui.platform.ViewConfiguration) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_3 = v31.getConstructor();
            boolean v0_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_3);
            if (v11_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_1.startReusableNode();
            if (!v11_1.getInserting()) {
                v11_1.useNode();
            } else {
                v11_1.createNode(v8_3);
            }
            v11_1.disableReusing();
            int v8_4 = androidx.compose.runtime.Updater.constructor-impl(v11_1);
            androidx.compose.runtime.Updater.set-impl(v8_4, v1_2, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_4, v4_28, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_4, v6_6, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_4, v7_8, v31.getSetViewConfiguration());
            v11_1.enableReusing();
            v0_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_1)), v11_1, Integer.valueOf(0));
            v11_1.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231341, v11_1, 0), 0, androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v3_2, 0, 1, 0), 0, 0, 0, 0, v11_1, 440, 120);
            v25_2 = v11_1;
            v25_2.endReplaceableGroup();
            v25_2.endNode();
            v25_2.endReplaceableGroup();
            v25_2.endReplaceableGroup();
            v25_2.endReplaceableGroup();
            v25_2.endNode();
            v25_2.endReplaceableGroup();
            v25_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v6_1 = v16_4;
        }
        boolean v0_9 = v25_2.endRestartGroup();
        if (v0_9) {
            v0_9.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelHeaderKt$b(p72, v6_1, p75, p76));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewHeaderGroupPaused(androidx.compose.runtime.Composer p10, int p11)
    {
        androidx.compose.runtime.ScopeUpdateScope v10_2 = p10.startRestartGroup(-693441962);
        if ((p11 == 0) && (v10_2.getSkipping())) {
            v10_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-693441962, p11, -1, "com.yunke.helper.assistreply.screen.PreviewHeaderGroupPaused (AssistPanelHeader.kt:140)");
            }
            boolean v0_6 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), androidx.compose.ui.graphics.ColorKt.Color(4293783021), 0, 2, 0);
            v10_2.startReplaceableGroup(733328855);
            int v1_5 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v10_2, 0);
            v10_2.startReplaceableGroup(-1323940314);
            Integer v4_4 = ((androidx.compose.ui.unit.Density) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v5_3 = ((androidx.compose.ui.unit.LayoutDirection) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v6_2 = ((androidx.compose.ui.platform.ViewConfiguration) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v7_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v8_1 = v7_1.getConstructor();
            boolean v0_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_6);
            if (v10_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_2.startReusableNode();
            if (!v10_2.getInserting()) {
                v10_2.useNode();
            } else {
                v10_2.createNode(v8_1);
            }
            v10_2.disableReusing();
            androidx.compose.runtime.Composer v8_2 = androidx.compose.runtime.Updater.constructor-impl(v10_2);
            androidx.compose.runtime.Updater.set-impl(v8_2, v1_5, v7_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_2, v4_4, v7_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_2, v5_3, v7_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_2, v6_2, v7_1.getSetViewConfiguration());
            v10_2.enableReusing();
            v0_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_2)), v10_2, Integer.valueOf(0));
            v10_2.startReplaceableGroup(2058660585);
            com.yunke.helper.assistreply.screen.AssistPanelHeaderKt.AssistPanelHeader(1, com.yunke.helper.assistreply.screen.AssistPanelHeaderKt$c.a, v10_2, 54, 0);
            v10_2.endReplaceableGroup();
            v10_2.endNode();
            v10_2.endReplaceableGroup();
            v10_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v10_1 = v10_2.endRestartGroup();
        if (v10_1 != null) {
            v10_1.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelHeaderKt$d(p11));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewHeaderNormal(androidx.compose.runtime.Composer p10, int p11)
    {
        androidx.compose.runtime.ScopeUpdateScope v10_2 = p10.startRestartGroup(1764936990);
        if ((p11 == 0) && (v10_2.getSkipping())) {
            v10_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1764936990, p11, -1, "com.yunke.helper.assistreply.screen.PreviewHeaderNormal (AssistPanelHeader.kt:125)");
            }
            boolean v0_6 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), androidx.compose.ui.graphics.ColorKt.Color(4293783021), 0, 2, 0);
            v10_2.startReplaceableGroup(733328855);
            int v1_5 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v10_2, 0);
            v10_2.startReplaceableGroup(-1323940314);
            Integer v3_4 = ((androidx.compose.ui.unit.Density) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v4_3 = ((androidx.compose.ui.unit.LayoutDirection) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v5_3 = ((androidx.compose.ui.platform.ViewConfiguration) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v6 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v7_1 = v6.getConstructor();
            boolean v0_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_6);
            if (v10_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_2.startReusableNode();
            if (!v10_2.getInserting()) {
                v10_2.useNode();
            } else {
                v10_2.createNode(v7_1);
            }
            v10_2.disableReusing();
            androidx.compose.runtime.Composer v7_2 = androidx.compose.runtime.Updater.constructor-impl(v10_2);
            androidx.compose.runtime.Updater.set-impl(v7_2, v1_5, v6.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_2, v3_4, v6.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_2, v4_3, v6.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_2, v5_3, v6.getSetViewConfiguration());
            v10_2.enableReusing();
            v0_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_2)), v10_2, Integer.valueOf(0));
            v10_2.startReplaceableGroup(2058660585);
            com.yunke.helper.assistreply.screen.AssistPanelHeaderKt.AssistPanelHeader(0, com.yunke.helper.assistreply.screen.AssistPanelHeaderKt$e.a, v10_2, 54, 0);
            v10_2.endReplaceableGroup();
            v10_2.endNode();
            v10_2.endReplaceableGroup();
            v10_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v10_1 = v10_2.endRestartGroup();
        if (v10_1 != null) {
            v10_1.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelHeaderKt$f(p11));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$PreviewHeaderGroupPaused(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistPanelHeaderKt.PreviewHeaderGroupPaused(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewHeaderNormal(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistPanelHeaderKt.PreviewHeaderNormal(p0, p1);
        return;
    }

    public static final long headerStatusDotColor(boolean p2)
    {
        if (p2 == null) {
            return com.yunke.helper.assistreply.screen.AssistPanelTokens.a.N();
        } else {
            return com.yunke.helper.assistreply.screen.AssistPanelTokens.a.M();
        }
    }

    public static final String headerStatusText(boolean p0)
    {
        if (p0 == null) {
            return "已就位，正在辅助中...";
        } else {
            return "群聊期间辅助已暂停，返回私聊继续使用";
        }
    }
}
