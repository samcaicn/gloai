package com.yunke.helper.ui.materialHome.screen;
public final class MsgScreenKt {
    private static final androidx.compose.foundation.shape.RoundedCornerShape MsgCardShape;
    private static final androidx.compose.foundation.shape.RoundedCornerShape MsgPillShape;

    static MsgScreenKt()
    {
        com.yunke.helper.ui.materialHome.screen.MsgScreenKt.MsgCardShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.Ne());
        com.yunke.helper.ui.materialHome.screen.MsgScreenKt.MsgPillShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape(50);
        return;
    }

    private static final void BrowseCard(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$BrowseUiModel p35, kotlin.jvm.functions.Function0 p36, androidx.compose.runtime.Composer p37, int p38)
    {
        androidx.compose.ui.graphics.painter.Painter v4_5;
        androidx.compose.runtime.Composer v11_4 = p37.startRestartGroup(-1766903427);
        if ((p38 & 14) != 0) {
            v4_5 = p38;
        } else {
            androidx.compose.ui.graphics.painter.Painter v4_2;
            if (!v11_4.changed(p35)) {
                v4_2 = 2;
            } else {
                v4_2 = 4;
            }
            v4_5 = (v4_2 | p38);
        }
        if ((p38 & 112) == 0) {
            int v5_6;
            if (!v11_4.changedInstance(p36)) {
                v5_6 = 16;
            } else {
                v5_6 = 32;
            }
            v4_5 |= v5_6;
        }
        if (((v4_5 & 91) == 18) && (v11_4.getSkipping())) {
            v11_4.skipToGroupEnd();
            androidx.compose.runtime.Composer v25_1 = v11_4;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1766903427, v4_5, -1, "com.yunke.helper.ui.materialHome.screen.BrowseCard (MsgScreen.kt:533)");
            }
            int v3_4 = p35.f();
            String v29 = p35.e();
            androidx.compose.ui.graphics.painter.Painter v4_24 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            int v14_3 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppColors v30 = com.yunke.helper.compose.theme.AppColors.a;
            int v21_3 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v14_3, 0, 1, 0), com.yunke.helper.ui.materialHome.screen.MsgScreenKt.MsgCardShape), v30.G0(), 0, 2, 0);
            v11_4.startReplaceableGroup(1157296644);
            int v5_17 = v11_4.changed(p36);
            androidx.compose.ui.Modifier v6_15 = v11_4.rememberedValue();
            if ((v5_17 != 0) || (v6_15 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v6_15 = new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$BrowseCard$1$1(p36);
                v11_4.updateRememberedValue(v6_15);
            }
            v11_4.endReplaceableGroup();
            com.yunke.helper.compose.theme.AppDimensions v31 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v5_21 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v21_3, 0, 0, 0, ((kotlin.jvm.functions.Function0) v6_15), 7, 0), v31.Xe(), v31.Te(), v31.Xe(), v31.Te());
            v11_4.startReplaceableGroup(693286680);
            androidx.compose.ui.graphics.painter.Painter v4_0 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v4_24, v11_4, 48);
            v11_4.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v6_4 = ((androidx.compose.ui.unit.Density) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_3 = ((androidx.compose.ui.unit.LayoutDirection) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_2 = ((androidx.compose.ui.platform.ViewConfiguration) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v9_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v10_0 = v9_0.getConstructor();
            int v5_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_21);
            if (v11_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_4.startReusableNode();
            if (!v11_4.getInserting()) {
                v11_4.useNode();
            } else {
                v11_4.createNode(v10_0);
            }
            androidx.compose.ui.Modifier$Companion v33_1;
            v11_4.disableReusing();
            int v10_1 = androidx.compose.runtime.Updater.constructor-impl(v11_4);
            androidx.compose.runtime.Updater.set-impl(v10_1, v4_0, v9_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_1, v6_4, v9_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_1, v7_3, v9_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_1, v8_2, v9_0.getSetViewConfiguration());
            v11_4.enableReusing();
            v5_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_4)), v11_4, Integer.valueOf(0));
            v11_4.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231706, v11_4, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v14_3, v31.mf()), 0, 0, 0, 0, v11_4, 440, 120);
            androidx.compose.runtime.Composer v25_0 = v11_4;
            int v12_4 = v14_3;
            androidx.compose.ui.Modifier$Companion v33_0 = v12_4;
            androidx.compose.material3.TextKt.Text--4IGK_g("谁看过我", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v12_4, v31.Se(), 0, 0, 0, 14, 0), v30.O3(), v31.Ag(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v25_0, 200118, 0, 131024);
            androidx.compose.runtime.Composer v11_1 = v25_0;
            androidx.compose.ui.Modifier v6_8 = v33_0;
            int v12_7 = v6_8;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v6_8, 1065353216, 0, 2, 0), v11_1, 0);
            v11_1.startReplaceableGroup(-120084878);
            if (v3_4.isEmpty()) {
                v33_1 = v12_7;
            } else {
                v33_1 = v12_7;
                com.yunke.helper.ui.materialHome.screen.MsgScreenKt.DiscussionAvatarStack(v3_4, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v12_7, 0, 0, v31.tf(), 0, 11, 0), v11_1, 56, 0);
            }
            v11_1.endReplaceableGroup();
            v25_1 = v11_1;
            androidx.compose.material3.TextKt.Text--4IGK_g(v29, 0, v30.H3(), v31.wg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v25_1, 3456, 0, 131058);
            androidx.compose.runtime.Composer v11_3 = v25_1;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231642, v11_3, 0), 0, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v33_1, v31.Se(), 0, 0, 0, 14, 0), 0, 0, 0, 0, v11_3, 440, 120);
            v25_1.endReplaceableGroup();
            v25_1.endNode();
            v25_1.endReplaceableGroup();
            v25_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v0_3 = v25_1.endRestartGroup();
        if (v0_3) {
            v0_3.updateScope(new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$BrowseCard$3(p35, p36, p38));
            return;
        } else {
            return;
        }
    }

    private static final void ClearUnreadCapsule(kotlin.jvm.functions.Function1 p28, androidx.compose.runtime.Composer p29, int p30)
    {
        String v3_3;
        int v10_2 = p29.startRestartGroup(-1987249500);
        if ((p30 & 14) != 0) {
            v3_3 = p30;
        } else {
            String v3_2;
            if (!v10_2.changedInstance(p28)) {
                v3_2 = 2;
            } else {
                v3_2 = 4;
            }
            v3_3 = (v3_2 | p30);
        }
        if (((v3_3 & 11) == 2) && (v10_2.getSkipping())) {
            v10_2.skipToGroupEnd();
            androidx.compose.runtime.Composer v24 = v10_2;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1987249500, v3_3, -1, "com.yunke.helper.ui.materialHome.screen.ClearUnreadCapsule (MsgScreen.kt:303)");
            }
            boolean v2_12 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            String v3_10 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v13 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v14_1 = v3_10;
            int v21_1 = com.yunke.helper.compose.theme.AppColors.a;
            String v3_12 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v3_10, 0, 0, v13.We(), 0, 11, 0), com.yunke.helper.ui.materialHome.screen.MsgScreenKt.MsgPillShape), v21_1.S2(), 0, 2, 0);
            v10_2.startReplaceableGroup(1157296644);
            androidx.compose.ui.Modifier v4_13 = v10_2.changed(p28);
            long v5_10 = v10_2.rememberedValue();
            if ((v4_13 != null) || (v5_10 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v5_10 = new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$ClearUnreadCapsule$1$1(p28);
                v10_2.updateRememberedValue(v5_10);
            }
            v10_2.endReplaceableGroup();
            String v3_15 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v3_12, 0, 0, 0, ((kotlin.jvm.functions.Function0) v5_10), 7, 0), v13.Af(), v13.uf(), v13.zf(), v13.uf());
            v10_2.startReplaceableGroup(693286680);
            boolean v2_13 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v2_12, v10_2, 48);
            v10_2.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v4_2 = ((androidx.compose.ui.unit.Density) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v5_2 = ((androidx.compose.ui.unit.LayoutDirection) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v6_2 = ((androidx.compose.ui.platform.ViewConfiguration) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v7_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v8_0 = v7_0.getConstructor();
            String v3_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_15);
            if (v10_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_2.startReusableNode();
            if (!v10_2.getInserting()) {
                v10_2.useNode();
            } else {
                v10_2.createNode(v8_0);
            }
            v10_2.disableReusing();
            int v8_1 = androidx.compose.runtime.Updater.constructor-impl(v10_2);
            androidx.compose.runtime.Updater.set-impl(v8_1, v2_13, v7_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_1, v4_2, v7_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_1, v5_2, v7_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_1, v6_2, v7_0.getSetViewConfiguration());
            v10_2.enableReusing();
            v3_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_2)), v10_2, Integer.valueOf(0));
            v10_2.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231698, v10_2, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v14_1, v13.We()), 0, 0, 0, 0, v10_2, 440, 120);
            v24 = v10_2;
            androidx.compose.material3.TextKt.Text--4IGK_g("清空未读", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v14_1, v13.nf(), 0, 0, 0, 14, 0), v21_1.C3(), v13.wg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v24, 3510, 0, 131056);
            v24.endReplaceableGroup();
            v24.endNode();
            v24.endReplaceableGroup();
            v24.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v2_10 = v24.endRestartGroup();
        if (v2_10) {
            v2_10.updateScope(new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$ClearUnreadCapsule$3(p28, p30));
            return;
        } else {
            return;
        }
    }

    public static final void DiscussionAvatarStack(java.util.List p18, androidx.compose.ui.Modifier p19, androidx.compose.runtime.Composer p20, int p21, int p22)
    {
        androidx.compose.ui.Modifier v14;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "urls");
        androidx.compose.runtime.Composer v11 = p20.startRestartGroup(1370130654);
        if ((p22 & 2) == 0) {
            v14 = p19;
        } else {
            v14 = androidx.compose.ui.Modifier.Companion;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1370130654, p21, -1, "com.yunke.helper.ui.materialHome.screen.DiscussionAvatarStack (MsgScreen.kt:187)");
        }
        if (!p18.isEmpty()) {
            androidx.compose.runtime.ScopeUpdateScope v3_5 = com.yunke.helper.compose.theme.AppDimensions.a;
            float v5_1 = v3_5.hf();
            androidx.compose.runtime.ScopeUpdateScope v3_6 = v3_5.Ze();
            com.yunke.helper.ui.materialHome.screen.MsgScreenKt$DiscussionAvatarStack$3 v4_20 = androidx.compose.ui.draw.ClipKt.clipToBounds(androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v14, androidx.compose.ui.unit.Dp.constructor-impl((androidx.compose.ui.unit.Dp.constructor-impl((((float) (p18.size() - 1)) * v3_6)) + v5_1)), v5_1));
            v11.startReplaceableGroup(733328855);
            int v7_4 = 0;
            androidx.compose.ui.Modifier v6_7 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v11, 0);
            v11.startReplaceableGroup(-1323940314);
            int v8_7 = ((androidx.compose.ui.unit.Density) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v9_4 = ((androidx.compose.ui.unit.LayoutDirection) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_3 = ((androidx.compose.ui.platform.ViewConfiguration) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v13_1 = v12_1.getConstructor();
            com.yunke.helper.ui.materialHome.screen.MsgScreenKt$DiscussionAvatarStack$3 v4_22 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_20);
            if (v11.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11.startReusableNode();
            if (!v11.getInserting()) {
                v11.useNode();
            } else {
                v11.createNode(v13_1);
            }
            v11.disableReusing();
            int v13_2 = androidx.compose.runtime.Updater.constructor-impl(v11);
            androidx.compose.runtime.Updater.set-impl(v13_2, v6_7, v12_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_2, v8_7, v12_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_2, v9_4, v12_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_2, v10_3, v12_1.getSetViewConfiguration());
            v11.enableReusing();
            v4_22.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11)), v11, Integer.valueOf(0));
            v11.startReplaceableGroup(2058660585);
            v11.startReplaceableGroup(568008514);
            java.util.Iterator v16 = p18.iterator();
            while (v16.hasNext()) {
                com.yunke.helper.ui.materialHome.screen.MsgScreenKt$DiscussionAvatarStack$3 v4_6 = v16.next();
                int v17 = (v7_4 + 1);
                if (v7_4 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                com.yunke.helper.compose.components.GlideCircleAvatarKt.GlideCircleAvatar-GQHYyFg(((String) v4_6), v5_1, androidx.compose.foundation.layout.OffsetKt.absoluteOffset-VpY3zN4$default(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.Alignment.Companion.getCenterStart()), androidx.compose.ui.unit.Dp.constructor-impl((((float) v7_4) * v3_6)), 0, 2, 0), 0, 0, 0, v11, 48, 56);
                v7_4 = v17;
            }
            v11.endReplaceableGroup();
            v11.endReplaceableGroup();
            v11.endNode();
            v11.endReplaceableGroup();
            v11.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            androidx.compose.runtime.ScopeUpdateScope v3_1 = v11.endRestartGroup();
            if (v3_1 != null) {
                v3_1.updateScope(new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$DiscussionAvatarStack$3(p18, v14, p21, p22));
                return;
            }
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            androidx.compose.runtime.ScopeUpdateScope v3_3 = v11.endRestartGroup();
            if (v3_3 != null) {
                v3_3.updateScope(new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$DiscussionAvatarStack$1(p18, v14, p21, p22));
                return;
            }
        }
        return;
    }

    private static final void DiscussionAvatarStackPreview(androidx.compose.runtime.Composer p12, int p13)
    {
        androidx.compose.runtime.ScopeUpdateScope v12_2 = p12.startRestartGroup(-1530721605);
        if ((p13 == 0) && (v12_2.getSkipping())) {
            v12_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1530721605, p13, -1, "com.yunke.helper.ui.materialHome.screen.DiscussionAvatarStackPreview (MsgScreen.kt:634)");
            }
            boolean v0_8 = androidx.compose.ui.Modifier.Companion;
            String v2_4 = com.yunke.helper.compose.theme.AppDimensions.a;
            String v1_5 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v0_8, 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.F0(), 0, 2, 0), v2_4.Xe());
            v12_2.startReplaceableGroup(-483455358);
            String v4_6 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v12_2, 0);
            v12_2.startReplaceableGroup(-1323940314);
            java.util.List v5_8 = ((androidx.compose.ui.unit.Density) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_4 = ((androidx.compose.ui.unit.LayoutDirection) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v8_3 = ((androidx.compose.ui.platform.ViewConfiguration) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v9_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v10_0 = v9_1.getConstructor();
            String v1_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_5);
            if (v12_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_2.startReusableNode();
            if (!v12_2.getInserting()) {
                v12_2.useNode();
            } else {
                v12_2.createNode(v10_0);
            }
            v12_2.disableReusing();
            androidx.compose.runtime.Composer v10_1 = androidx.compose.runtime.Updater.constructor-impl(v12_2);
            androidx.compose.runtime.Updater.set-impl(v10_1, v4_6, v9_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_1, v5_8, v9_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_1, v7_4, v9_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_1, v8_3, v9_1.getSetViewConfiguration());
            v12_2.enableReusing();
            v1_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_2)), v12_2, Integer.valueOf(0));
            v12_2.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.materialHome.screen.MsgScreenKt.DiscussionAvatarStack(kotlin.collections.CollectionsKt.listOf(new String[] {"https://thirdwx.qlogo.cn/mmopen/vi_32/demo1/132", "https://thirdwx.qlogo.cn/mmopen/vi_32/demo2/132"})), 0, v12_2, 6, 2);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_8, v2_4.zf()), v12_2, 6);
            com.yunke.helper.ui.materialHome.screen.MsgScreenKt.DiscussionAvatarStack(kotlin.collections.CollectionsKt.listOf(new String[] {"https://thirdwx.qlogo.cn/mmopen/vi_32/demo1/132", "https://thirdwx.qlogo.cn/mmopen/vi_32/demo2/132", "https://thirdwx.qlogo.cn/mmopen/vi_32/demo3/132", "https://thirdwx.qlogo.cn/mmopen/vi_32/demo4/132"})), 0, v12_2, 6, 2);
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
            v12_1.updateScope(new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$DiscussionAvatarStackPreview$2(p13));
            return;
        } else {
            return;
        }
    }

    private static final void MsgHeader(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState p11, kotlin.jvm.functions.Function1 p12, kotlin.jvm.functions.Function0 p13, androidx.compose.runtime.Composer p14, int p15)
    {
        int v14_2;
        androidx.compose.runtime.Composer v7 = p14.startRestartGroup(1893050534);
        if ((p15 & 14) != 0) {
            v14_2 = p15;
        } else {
            int v14_1;
            if (!v7.changed(p11)) {
                v14_1 = 2;
            } else {
                v14_1 = 4;
            }
            v14_2 = (v14_1 | p15);
        }
        if ((p15 & 112) == 0) {
            String v1_9;
            if (!v7.changedInstance(p12)) {
                v1_9 = 16;
            } else {
                v1_9 = 32;
            }
            v14_2 |= v1_9;
        }
        if ((p15 & 896) == 0) {
            String v1_12;
            if (!v7.changedInstance(p13)) {
                v1_12 = 128;
            } else {
                v1_12 = 256;
            }
            v14_2 |= v1_12;
        }
        if (((v14_2 & 731) == 146) && (v7.getSkipping())) {
            v7.skipToGroupEnd();
            androidx.compose.runtime.ScopeUpdateScope v2_1 = p13;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1893050534, v14_2, -1, "com.yunke.helper.ui.materialHome.screen.MsgHeader (MsgScreen.kt:276)");
            }
            int v0_7 = com.yunke.helper.compose.components.AppStatusBarPaddingKt.appStatusBarPadding(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), v7, 6);
            v7.startReplaceableGroup(-483455358);
            String v1_22 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v7, 0);
            v7.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ScopeUpdateScope v2_10 = ((androidx.compose.ui.unit.Density) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v5_3 = ((androidx.compose.ui.unit.LayoutDirection) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.runtime.internal.ComposableLambda v6_3 = ((androidx.compose.ui.platform.ViewConfiguration) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v9_1 = v8_1.getConstructor();
            int v0_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_7);
            if (v7.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v7.startReusableNode();
            if (!v7.getInserting()) {
                v7.useNode();
            } else {
                v7.createNode(v9_1);
            }
            v7.disableReusing();
            int v9_2 = androidx.compose.runtime.Updater.constructor-impl(v7);
            androidx.compose.runtime.Updater.set-impl(v9_2, v1_22, v8_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_2, v2_10, v8_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_2, v5_3, v8_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_2, v6_3, v8_1.getSetViewConfiguration());
            v7.enableReusing();
            v0_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7)), v7, Integer.valueOf(0));
            v7.startReplaceableGroup(2058660585);
            v2_1 = p13;
            com.yunke.helper.compose.components.CommonTopBarKt.CommonTopBar-WH-ejsw("消息", p13, 2131231884, 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v7, 940689461, 1, new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgHeader$1$1(p11, p12, v14_2)), v7, (((v14_2 >> 3) & 112) | 196614), 24);
            v7.endReplaceableGroup();
            v7.endNode();
            v7.endReplaceableGroup();
            v7.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v13_2 = v7.endRestartGroup();
        if (v13_2) {
            v13_2.updateScope(new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgHeader$2(p11, p12, v2_1, p15));
            return;
        } else {
            return;
        }
    }

    public static final void MsgItemRow(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel p34, boolean p35, kotlin.jvm.functions.Function1 p36, androidx.compose.ui.Modifier p37, androidx.compose.runtime.Composer p38, int p39, int p40)
    {
        androidx.compose.runtime.ScopeUpdateScope v4_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "onClick");
        androidx.compose.runtime.Composer v13_0 = p38.startRestartGroup(503119023);
        if ((p40 & 1) == 0) {
            if ((p39 & 14) != 0) {
                v4_2 = p39;
            } else {
                androidx.compose.runtime.ScopeUpdateScope v4_4;
                if (!v13_0.changed(p34)) {
                    v4_4 = 2;
                } else {
                    v4_4 = 4;
                }
                v4_2 = (v4_4 | p39);
            }
        } else {
            v4_2 = (p39 | 6);
        }
        if ((p40 & 2) == 0) {
            if ((p39 & 112) == 0) {
                androidx.compose.ui.Modifier v7_7;
                if (!v13_0.changed(p35)) {
                    v7_7 = 16;
                } else {
                    v7_7 = 32;
                }
                v4_2 |= v7_7;
            }
        } else {
            v4_2 |= 48;
        }
        if ((p40 & 4) == 0) {
            if ((p39 & 896) == 0) {
                androidx.compose.ui.Modifier v7_17;
                if (!v13_0.changedInstance(p36)) {
                    v7_17 = 128;
                } else {
                    v7_17 = 256;
                }
                v4_2 |= v7_17;
            }
        } else {
            v4_2 |= 384;
        }
        long v8_19;
        androidx.compose.ui.Modifier v7_18 = (p40 & 8);
        if (v7_18 == null) {
            if ((p39 & 7168) != 0) {
                v8_19 = p37;
            } else {
                androidx.compose.runtime.Composer v9_20;
                v8_19 = p37;
                if (!v13_0.changed(p37)) {
                    v9_20 = 1024;
                } else {
                    v9_20 = 2048;
                }
                v4_2 |= v9_20;
            }
        } else {
            v4_2 |= 3072;
        }
        if (((v4_2 & 5851) == 1170) && (v13_0.getSkipping())) {
            v13_0.skipToGroupEnd();
            androidx.compose.runtime.ScopeUpdateScope v4_5 = v8_19;
        } else {
            androidx.compose.ui.Modifier v7_23;
            if (v7_18 == null) {
                v7_23 = v8_19;
            } else {
                v7_23 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(503119023, v4_2, -1, "com.yunke.helper.ui.materialHome.screen.MsgItemRow (MsgScreen.kt:105)");
            }
            androidx.compose.runtime.ScopeUpdateScope v4_8 = com.yunke.helper.compose.theme.AppColors.a;
            int v20_5 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v7_23, 0, 1, 0), com.yunke.helper.ui.materialHome.screen.MsgScreenKt.MsgCardShape), v4_8.G0(), 0, 2, 0);
            v13_0.startReplaceableGroup(511388516);
            androidx.compose.runtime.Composer v9_27 = (v13_0.changed(p36) | v13_0.changed(p34));
            long v10_0 = v13_0.rememberedValue();
            if ((v9_27 != null) || (v10_0 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v10_0 = new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgItemRow$1$1(p36, p34);
                v13_0.updateRememberedValue(v10_0);
            }
            v13_0.endReplaceableGroup();
            com.yunke.helper.compose.theme.AppDimensions v31 = com.yunke.helper.compose.theme.AppDimensions.a;
            boolean v0_0 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v20_5, 0, 0, 0, ((kotlin.jvm.functions.Function0) v10_0), 7, 0), v31.Xe(), 0, 2, 0);
            v13_0.startReplaceableGroup(693286680);
            androidx.compose.foundation.layout.Arrangement v16 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            int v17_0 = androidx.compose.ui.Alignment.Companion;
            long v8_1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v16.getStart(), v17_0.getTop(), v13_0, 0);
            v13_0.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function2 v11_2 = ((androidx.compose.ui.unit.Density) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_2 = ((androidx.compose.ui.unit.LayoutDirection) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v14_2 = ((androidx.compose.ui.platform.ViewConfiguration) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v18_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v15_0 = v18_0.getConstructor();
            boolean v0_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_0);
            if (v13_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_0.startReusableNode();
            if (!v13_0.getInserting()) {
                v13_0.useNode();
            } else {
                v13_0.createNode(v15_0);
            }
            v13_0.disableReusing();
            long v15_1 = androidx.compose.runtime.Updater.constructor-impl(v13_0);
            androidx.compose.runtime.Updater.set-impl(v15_1, v8_1, v18_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_1, v11_2, v18_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_1, v12_2, v18_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_1, v14_2, v18_0.getSetViewConfiguration());
            v13_0.enableReusing();
            v0_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_0)), v13_0, Integer.valueOf(0));
            v13_0.startReplaceableGroup(2058660585);
            String v6_8 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            long v8_3 = androidx.compose.ui.Modifier.Companion;
            kotlin.jvm.functions.Function2 v11_4 = v6_8.align(v8_3, v17_0.getCenterVertically());
            v13_0.startReplaceableGroup(733328855);
            int v12_5 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v17_0.getTopStart(), 0, v13_0, 0);
            v13_0.startReplaceableGroup(-1323940314);
            int v14_5 = ((androidx.compose.ui.unit.Density) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v15_4 = ((androidx.compose.ui.unit.LayoutDirection) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.runtime.Composer v9_7 = ((androidx.compose.ui.platform.ViewConfiguration) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v10_4 = v18_0.getConstructor();
            kotlin.jvm.functions.Function2 v11_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v11_4);
            if (v13_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_0.startReusableNode();
            if (!v13_0.getInserting()) {
                v13_0.useNode();
            } else {
                v13_0.createNode(v10_4);
            }
            int v20_3;
            v13_0.disableReusing();
            long v10_5 = androidx.compose.runtime.Updater.constructor-impl(v13_0);
            androidx.compose.runtime.Updater.set-impl(v10_5, v12_5, v18_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_5, v14_5, v18_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_5, v15_4, v18_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_5, v9_7, v18_0.getSetViewConfiguration());
            v13_0.enableReusing();
            v11_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_0)), v13_0, Integer.valueOf(0));
            v13_0.startReplaceableGroup(2058660585);
            long v19_3 = v6_8;
            androidx.compose.ui.Modifier$Companion v33_0 = v8_3;
            androidx.compose.runtime.ScopeUpdateScope v32 = v7_23;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(com.yunke.helper.ui.materialHome.screen.MsgScreenKt.msgIconRes(p34), v13_0, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v8_3, v31.mf()), 0, 0, 0, 0, v13_0, 440, 120);
            v13_0.startReplaceableGroup(864226940);
            if (p35) {
                v20_3 = v33_0;
            } else {
                long v8_5 = v33_0;
                v20_3 = v8_5;
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231718, v13_0, 0), "未读", androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v8_5, v17_0.getTopEnd()), v31.Af()), 0, 0, 0, 0, v13_0, 56, 120);
            }
            v13_0.endReplaceableGroup();
            v13_0.endReplaceableGroup();
            v13_0.endNode();
            v13_0.endReplaceableGroup();
            v13_0.endReplaceableGroup();
            boolean v0_13 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.RowScope.weight$default(v19_3, v20_3, 1065353216, 0, 2, 0), v31.Se(), v31.Xe(), 0, v31.Xe(), 4, 0);
            v13_0.startReplaceableGroup(-483455358);
            String v6_16 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v16.getTop(), v17_0.getStart(), v13_0, 0);
            v13_0.startReplaceableGroup(-1323940314);
            long v8_10 = ((androidx.compose.ui.unit.Density) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.runtime.Composer v9_16 = ((androidx.compose.ui.unit.LayoutDirection) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v10_12 = ((androidx.compose.ui.platform.ViewConfiguration) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            kotlin.jvm.functions.Function2 v11_11 = v18_0.getConstructor();
            boolean v0_14 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_13);
            if (v13_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_0.startReusableNode();
            if (!v13_0.getInserting()) {
                v13_0.useNode();
            } else {
                v13_0.createNode(v11_11);
            }
            v13_0.disableReusing();
            kotlin.jvm.functions.Function2 v11_12 = androidx.compose.runtime.Updater.constructor-impl(v13_0);
            androidx.compose.runtime.Updater.set-impl(v11_12, v6_16, v18_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_12, v8_10, v18_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_12, v9_16, v18_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_12, v10_12, v18_0.getSetViewConfiguration());
            v13_0.enableReusing();
            v0_14.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_0)), v13_0, Integer.valueOf(0));
            v13_0.startReplaceableGroup(2058660585);
            boolean v0_17 = v17_0.getCenterVertically();
            v13_0.startReplaceableGroup(693286680);
            boolean v0_18 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v16.getStart(), v0_17, v13_0, 48);
            v13_0.startReplaceableGroup(-1323940314);
            String v6_26 = ((androidx.compose.ui.unit.Density) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v7_16 = ((androidx.compose.ui.unit.LayoutDirection) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v8_15 = ((androidx.compose.ui.platform.ViewConfiguration) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v9_17 = v18_0.getConstructor();
            long v10_13 = androidx.compose.ui.layout.LayoutKt.materializerOf(v20_3);
            if (v13_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_0.startReusableNode();
            if (!v13_0.getInserting()) {
                v13_0.useNode();
            } else {
                v13_0.createNode(v9_17);
            }
            v13_0.disableReusing();
            androidx.compose.runtime.Composer v9_18 = androidx.compose.runtime.Updater.constructor-impl(v13_0);
            androidx.compose.runtime.Updater.set-impl(v9_18, v0_18, v18_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_18, v6_26, v18_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_18, v7_16, v18_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_18, v8_15, v18_0.getSetViewConfiguration());
            v13_0.enableReusing();
            v10_13.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_0)), v13_0, Integer.valueOf(0));
            v13_0.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier$Companion v33_1 = v20_3;
            androidx.compose.runtime.Composer v27 = v13_0;
            androidx.compose.material3.TextKt.Text--4IGK_g(p34.p(), androidx.compose.foundation.layout.RowScope.weight$default(v19_3, v20_3, 1065353216, 0, 2, 0), v4_8.O3(), v31.Ag(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, 0, v27, 200064, 3120, 120784);
            androidx.compose.material3.TextKt.Text--4IGK_g(p34.o(), 0, v4_8.K3(), v31.wg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v27, 3456, 0, 131058);
            androidx.compose.runtime.Composer v13_3 = v27;
            v13_3.endReplaceableGroup();
            v13_3.endNode();
            v13_3.endReplaceableGroup();
            v13_3.endReplaceableGroup();
            androidx.compose.material3.TextKt.Text--4IGK_g(p34.k(), androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v33_1, 0, v31.zf(), 0, 0, 13, 0), v4_8.H3(), v31.wg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v27, 3504, 0, 131056);
            v13_0 = v27;
            v13_0.endReplaceableGroup();
            v13_0.endNode();
            v13_0.endReplaceableGroup();
            v13_0.endReplaceableGroup();
            v13_0.endReplaceableGroup();
            v13_0.endNode();
            v13_0.endReplaceableGroup();
            v13_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v4_5 = v32;
        }
        androidx.compose.ui.Modifier v7_22 = v13_0.endRestartGroup();
        if (v7_22 != null) {
            v7_22.updateScope(new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgItemRow$3(p34, p35, p36, v4_5, p39, p40));
            return;
        } else {
            return;
        }
    }

    private static final void MsgItemRowPreview(androidx.compose.runtime.Composer p18, int p19)
    {
        androidx.compose.runtime.Composer v6 = p18.startRestartGroup(-1166521056);
        if ((p19 == 0) && (v6.getSkipping())) {
            v6.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1166521056, p19, -1, "com.yunke.helper.ui.materialHome.screen.MsgItemRowPreview (MsgScreen.kt:597)");
            }
            boolean v1_4 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel v2_13 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v1_4, 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.F0(), 0, 2, 0);
            v6.startReplaceableGroup(-483455358);
            int v3_7 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v6, 0);
            v6.startReplaceableGroup(-1323940314);
            com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgItemRowPreview$1$3 v4_9 = ((androidx.compose.ui.unit.Density) v6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_5 = ((androidx.compose.ui.unit.LayoutDirection) v6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_5 = ((androidx.compose.ui.platform.ViewConfiguration) v6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            com.yunke.helper.compose.theme.AppDimensions v9_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v10_3 = v9_2.getConstructor();
            com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel v2_14 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_13);
            if (v6.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v6.startReusableNode();
            if (!v6.getInserting()) {
                v6.useNode();
            } else {
                v6.createNode(v10_3);
            }
            v6.disableReusing();
            int v10_4 = androidx.compose.runtime.Updater.constructor-impl(v6);
            androidx.compose.runtime.Updater.set-impl(v10_4, v3_7, v9_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_4, v4_9, v9_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_4, v7_5, v9_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_4, v8_5, v9_2.getSetViewConfiguration());
            v6.enableReusing();
            v2_14.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6)), v6, Integer.valueOf(0));
            v6.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.materialHome.screen.MsgScreenKt.MsgItemRow(com.yunke.helper.ui.materialHome.screen.MsgScreenKt.sampleMsg("1", 1, "1", "朋友圈发布任务", "收到来自部门的朋友圈发布任务，请及时处理", 0, "昨天"), 0, com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgItemRowPreview$1$1.a, 0, v6, 432, 8);
            com.yunke.helper.compose.theme.AppDimensions v9_1 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_4, v9_1.zf()), v6, 6);
            com.yunke.helper.ui.materialHome.screen.MsgScreenKt.MsgItemRow(com.yunke.helper.ui.materialHome.screen.MsgScreenKt.sampleMsg("2", 1, "15", "视频发布任务", "收到来自部门的小红书视频发布任务，请及时处理", 1, "昨天"), 1, com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgItemRowPreview$1$2.a, 0, v6, 432, 8);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_4, v9_1.zf()), v6, 6);
            com.yunke.helper.ui.materialHome.screen.MsgScreenKt.MsgItemRow(com.yunke.helper.ui.materialHome.screen.MsgScreenKt.sampleMsg("3", 2, "", "系统通知", "您的工作台已升级至新版本，快去体验吧", 1, "09-30"), 1, com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgItemRowPreview$1$3.a, 0, v6, 432, 8);
            v6.endReplaceableGroup();
            v6.endNode();
            v6.endReplaceableGroup();
            v6.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_3 = v6.endRestartGroup();
        if (v1_3) {
            v1_3.updateScope(new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgItemRowPreview$2(p19));
            return;
        } else {
            return;
        }
    }

    private static final void MsgList(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState p23, androidx.paging.compose.LazyPagingItems p24, boolean p25, kotlin.jvm.functions.Function1 p26, kotlin.jvm.functions.Function0 p27, androidx.compose.runtime.Composer p28, int p29)
    {
        androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical v2_0;
        androidx.compose.foundation.layout.PaddingValues v1_4 = p28.startRestartGroup(-351212635);
        if ((p29 & 14) != 0) {
            v2_0 = p29;
        } else {
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical v2_6;
            if (!v1_4.changed(p23)) {
                v2_6 = 2;
            } else {
                v2_6 = 4;
            }
            v2_0 = (v2_6 | p29);
        }
        if ((p29 & 112) == 0) {
            int v5_4;
            if (!v1_4.changed(p24)) {
                v5_4 = 16;
            } else {
                v5_4 = 32;
            }
            v2_0 |= v5_4;
        }
        if ((p29 & 896) == 0) {
            int v5_7;
            if (!v1_4.changed(p25)) {
                v5_7 = 128;
            } else {
                v5_7 = 256;
            }
            v2_0 |= v5_7;
        }
        if ((p29 & 7168) == 0) {
            int v5_10;
            if (!v1_4.changedInstance(p26)) {
                v5_10 = 1024;
            } else {
                v5_10 = 2048;
            }
            v2_0 |= v5_10;
        }
        if ((57344 & p29) == 0) {
            int v5_14;
            if (!v1_4.changedInstance(p27)) {
                v5_14 = 8192;
            } else {
                v5_14 = 16384;
            }
            v2_0 |= v5_14;
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState v16;
        int v12_1 = v2_0;
        if (((46811 & v12_1) == 9362) && (v1_4.getSkipping())) {
            v1_4.skipToGroupEnd();
            v16 = v1_4;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-351212635, v12_1, -1, "com.yunke.helper.ui.materialHome.screen.MsgList (MsgScreen.kt:408)");
            }
            v1_4.startReplaceableGroup(1157296644);
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical v2_14 = v1_4.changed(p26);
            int v5_17 = v1_4.rememberedValue();
            if ((v2_14 != null) || (v5_17 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v5_17 = new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgList$stableClick$1$1(p26);
                v1_4.updateRememberedValue(v5_17);
            }
            v1_4.endReplaceableGroup();
            com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgList$1 v15_2 = ((kotlin.jvm.functions.Function1) v5_17);
            v1_4.startReplaceableGroup(1157296644);
            boolean v0_8 = v1_4.changed(p26);
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical v2_17 = v1_4.rememberedValue();
            if ((v0_8) || (v2_17 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v2_17 = new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgList$onOpenBrowse$1$1(p26);
                v1_4.updateRememberedValue(v2_17);
            }
            v1_4.endReplaceableGroup();
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical v2_2 = com.yunke.helper.compose.theme.AppDimensions.a;
            v16 = v1_4;
            androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), v2_2.Xe(), 0, 2, 0), 0, androidx.compose.foundation.layout.PaddingKt.PaddingValues-a9UjIt4$default(0, v2_2.Se(), 0, v2_2.Bf(), 5, 0), 0, androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(v2_2.Se()), 0, 0, 0, new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgList$1(p25, p23, p24, p27, v12_1, ((kotlin.jvm.functions.Function0) v2_17), p23.l(), v15_2), v16, 24966, 234);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.ui.Modifier v7_4 = v16.endRestartGroup();
        if (v7_4 != null) {
            v7_4.updateScope(new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgList$2(p23, p24, p25, p26, p27, p29));
            return;
        } else {
            return;
        }
    }

    private static final void MsgListArea(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState p36, androidx.paging.compose.LazyPagingItems p37, kotlin.jvm.functions.Function1 p38, kotlin.jvm.functions.Function0 p39, boolean p40, androidx.compose.runtime.Composer p41, int p42)
    {
        com.yunke.helper.compose.theme.AppColors v2_0;
        int v15_7 = p41.startRestartGroup(-1952861224);
        if ((p42 & 14) != 0) {
            v2_0 = p42;
        } else {
            com.yunke.helper.compose.theme.AppColors v2_4;
            if (!v15_7.changed(p36)) {
                v2_4 = 2;
            } else {
                v2_4 = 4;
            }
            v2_0 = (v2_4 | p42);
        }
        if ((p42 & 112) == 0) {
            androidx.compose.runtime.Composer v3_3;
            if (!v15_7.changed(p37)) {
                v3_3 = 16;
            } else {
                v3_3 = 32;
            }
            v2_0 |= v3_3;
        }
        if ((p42 & 896) == 0) {
            androidx.compose.runtime.Composer v3_7;
            if (!v15_7.changedInstance(p38)) {
                v3_7 = 128;
            } else {
                v3_7 = 256;
            }
            v2_0 |= v3_7;
        }
        if ((p42 & 7168) == 0) {
            androidx.compose.runtime.Composer v3_10;
            if (!v15_7.changedInstance(p39)) {
                v3_10 = 1024;
            } else {
                v3_10 = 2048;
            }
            v2_0 |= v3_10;
        }
        if ((p42 & 57344) == 0) {
            androidx.compose.runtime.Composer v3_13;
            if (!v15_7.changed(p40)) {
                v3_13 = 8192;
            } else {
                v3_13 = 16384;
            }
            v2_0 |= v3_13;
        }
        androidx.compose.runtime.Composer v3_0;
        long v12_8 = v2_0;
        if (((46811 & v12_8) == 9362) && (v15_7.getSkipping())) {
            v15_7.skipToGroupEnd();
            v3_0 = v15_7;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1952861224, v12_8, -1, "com.yunke.helper.ui.materialHome.screen.MsgListArea (MsgScreen.kt:335)");
            }
            androidx.compose.runtime.Composer v13_4 = p37.getLoadState().getRefresh();
            com.yunke.helper.compose.theme.AppColors v2_28 = 0;
            if ((p37.getItemCount() == 0) && (p36.k().isEmpty())) {
                v2_28 = 1;
            }
            androidx.compose.runtime.Composer v3_17 = (v12_8 >> 6);
            v15_7.startReplaceableGroup(1157296644);
            com.yunke.helper.compose.theme.AppDimensions v4_35 = v15_7.changed(p38);
            Integer v5_22 = v15_7.rememberedValue();
            if ((v4_35 != null) || (v5_22 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v5_22 = new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgListArea$1$1(p38);
                v15_7.updateRememberedValue(v5_22);
            }
            v15_7.endReplaceableGroup();
            int v16_0 = androidx.paging.compose.LazyPagingItems.$stable;
            long v10_0 = v3_17;
            v3_0 = v15_7;
            com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgListArea$3 v1_1 = com.yunke.helper.compose.components.PagingComponentsKt.rememberPagingPullRefreshState(p37, ((kotlin.jvm.functions.Function0) v5_22), v2_28, v3_0, (v16_0 | ((v12_8 >> 3) & 14)), 0);
            com.yunke.helper.compose.theme.AppDimensions v4_3 = v1_1.a();
            boolean v33 = v1_1.b();
            com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgListArea$3 v1_2 = androidx.compose.ui.Modifier.Companion;
            int v18_0 = v2_28;
            com.yunke.helper.compose.theme.AppColors v2_3 = com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt.pullRefresh(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v1_2, 0, 1, 0), v4_3);
            v3_0.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v34 = androidx.compose.ui.Alignment.Companion;
            Integer v5_5 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v34.getTopStart(), 0, v3_0, 0);
            v3_0.startReplaceableGroup(-1323940314);
            int v14_4 = ((androidx.compose.ui.unit.Density) v3_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v15_3 = ((androidx.compose.ui.unit.LayoutDirection) v3_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v24_0 = v2_3;
            com.yunke.helper.compose.theme.AppColors v2_7 = ((androidx.compose.ui.platform.ViewConfiguration) v3_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v25_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            com.yunke.helper.compose.components.pullrefresh.PullRefreshState v35 = v4_3;
            com.yunke.helper.compose.theme.AppDimensions v4_4 = v25_0.getConstructor();
            Integer v6_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v24_0);
            if (v3_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v3_0.startReusableNode();
            if (!v3_0.getInserting()) {
                v3_0.useNode();
            } else {
                v3_0.createNode(v4_4);
            }
            String v8_0;
            androidx.compose.ui.Modifier v9_0;
            v3_0.disableReusing();
            com.yunke.helper.compose.theme.AppDimensions v4_5 = androidx.compose.runtime.Updater.constructor-impl(v3_0);
            androidx.compose.runtime.Updater.set-impl(v4_5, v5_5, v25_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v4_5, v14_4, v25_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v4_5, v15_3, v25_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v4_5, v2_7, v25_0.getSetViewConfiguration());
            v3_0.enableReusing();
            v6_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v3_0)), v3_0, Integer.valueOf(0));
            v3_0.startReplaceableGroup(2058660585);
            if ((v18_0 == 0) || (!(v13_4 instanceof androidx.paging.LoadState$Loading))) {
                if ((v18_0 == 0) || (!(v13_4 instanceof androidx.paging.LoadState$Error))) {
                    v3_0.startReplaceableGroup(-300339229);
                    com.yunke.helper.compose.theme.AppDimensions v4_12 = (v12_8 << 3);
                    v8_0 = v1_2;
                    Integer v5_10 = v3_0;
                    v9_0 = v35;
                    com.yunke.helper.ui.materialHome.screen.MsgScreenKt.MsgList(p36, p37, p40, p38, p39, v5_10, ((((((v12_8 & 14) | (v16_0 << 3)) | (v12_8 & 112)) | (v10_0 & 896)) | (v4_12 & 7168)) | (v4_12 & 57344)));
                    v3_0 = v5_10;
                    v3_0.endReplaceableGroup();
                } else {
                    v3_0.startReplaceableGroup(-300340056);
                    com.yunke.helper.compose.theme.AppDimensions v4_16 = v34.getCenterHorizontally();
                    Integer v5_12 = androidx.compose.foundation.layout.Arrangement.INSTANCE.getCenter();
                    Integer v6_4 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v1_2, 0, 1, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v3_0, 0, 1), 0, 0, 0, 14, 0), 0, 0, 0, new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgListArea$2$2(p37), 7, 0);
                    v3_0.startReplaceableGroup(-483455358);
                    com.yunke.helper.compose.theme.AppDimensions v4_17 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v5_12, v4_16, v3_0, 54);
                    v3_0.startReplaceableGroup(-1323940314);
                    Integer v5_16 = ((androidx.compose.ui.unit.Density) v3_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                    String v8_7 = ((androidx.compose.ui.unit.LayoutDirection) v3_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                    androidx.compose.ui.Modifier v9_4 = ((androidx.compose.ui.platform.ViewConfiguration) v3_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                    long v10_3 = v25_0.getConstructor();
                    Integer v6_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_4);
                    if (v3_0.getApplier() == null) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    v3_0.startReusableNode();
                    if (!v3_0.getInserting()) {
                        v3_0.useNode();
                    } else {
                        v3_0.createNode(v10_3);
                    }
                    v3_0.disableReusing();
                    long v10_4 = androidx.compose.runtime.Updater.constructor-impl(v3_0);
                    androidx.compose.runtime.Updater.set-impl(v10_4, v4_17, v25_0.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.set-impl(v10_4, v5_16, v25_0.getSetDensity());
                    androidx.compose.runtime.Updater.set-impl(v10_4, v8_7, v25_0.getSetLayoutDirection());
                    androidx.compose.runtime.Updater.set-impl(v10_4, v9_4, v25_0.getSetViewConfiguration());
                    v3_0.enableReusing();
                    v6_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v3_0)), v3_0, Integer.valueOf(0));
                    v3_0.startReplaceableGroup(2058660585);
                    com.yunke.helper.compose.theme.AppColors v2_18 = com.yunke.helper.compose.theme.AppColors.a;
                    com.yunke.helper.compose.theme.AppDimensions v4_23 = com.yunke.helper.compose.theme.AppDimensions.a;
                    androidx.compose.runtime.Composer v29_1 = v3_0;
                    androidx.compose.material3.TextKt.Text--4IGK_g("网络异常,稍后重试", 0, v2_18.J3(), v4_23.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v29_1, 3462, 0, 131058);
                    androidx.compose.material3.TextKt.Text--4IGK_g("点击重试", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v1_2, 0, v4_23.Se(), 0, 0, 13, 0), v2_18.I0(), v4_23.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v29_1, 3510, 0, 131056);
                    v3_0.endReplaceableGroup();
                    v3_0.endNode();
                    v3_0.endReplaceableGroup();
                    v3_0.endReplaceableGroup();
                    v3_0.endReplaceableGroup();
                    v8_0 = v1_2;
                    v9_0 = v35;
                }
            } else {
                v3_0.startReplaceableGroup(-300340432);
                com.yunke.helper.compose.theme.AppDimensions v4_25 = v34.getCenter();
                Integer v5_19 = androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v1_2, 0, 1, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v3_0, 0, 1), 0, 0, 0, 14, 0);
                v3_0.startReplaceableGroup(733328855);
                com.yunke.helper.compose.theme.AppDimensions v4_26 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v4_25, 0, v3_0, 6);
                v3_0.startReplaceableGroup(-1323940314);
                Integer v6_12 = ((androidx.compose.ui.unit.Density) v3_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                long v10_10 = ((androidx.compose.ui.unit.LayoutDirection) v3_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                long v12_6 = ((androidx.compose.ui.platform.ViewConfiguration) v3_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                androidx.compose.runtime.Composer v13_1 = v25_0.getConstructor();
                Integer v5_20 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_19);
                if (v3_0.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v3_0.startReusableNode();
                if (!v3_0.getInserting()) {
                    v3_0.useNode();
                } else {
                    v3_0.createNode(v13_1);
                }
                v3_0.disableReusing();
                androidx.compose.runtime.Composer v13_2 = androidx.compose.runtime.Updater.constructor-impl(v3_0);
                androidx.compose.runtime.Updater.set-impl(v13_2, v4_26, v25_0.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v13_2, v6_12, v25_0.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v13_2, v10_10, v25_0.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v13_2, v12_6, v25_0.getSetViewConfiguration());
                v3_0.enableReusing();
                v5_20.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v3_0)), v3_0, Integer.valueOf(0));
                v3_0.startReplaceableGroup(2058660585);
                androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(0, com.yunke.helper.compose.theme.AppColors.a.I0(), 0, 0, 0, v3_0, 48, 29);
                v3_0.endReplaceableGroup();
                v3_0.endNode();
                v3_0.endReplaceableGroup();
                v3_0.endReplaceableGroup();
                v3_0.endReplaceableGroup();
            }
            com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt.PullRefreshIndicator-jB83MbM(v33, v9_0, androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v8_0, v34.getTopCenter()), 0, 0, 0, v3_0, 0, 56);
            v3_0.endReplaceableGroup();
            v3_0.endNode();
            v3_0.endReplaceableGroup();
            v3_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.foundation.layout.BoxScopeInstance v7_3 = v3_0.endRestartGroup();
        if (v7_3 != null) {
            v7_3.updateScope(new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgListArea$3(p36, p37, p38, p39, p40, p42));
            return;
        } else {
            return;
        }
    }

    public static final void MsgScreen(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel p20, boolean p21, kotlin.jvm.functions.Function0 p22, kotlin.jvm.functions.Function0 p23, androidx.compose.ui.Modifier p24, androidx.compose.runtime.Composer p25, int p26, int p27)
    {
        androidx.compose.ui.Modifier v5_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "viewModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "onRequestPermission");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "onBack");
        androidx.compose.runtime.Composer v17_0 = p25.startRestartGroup(-1059887088);
        if ((p27 & 16) == 0) {
            v5_1 = p24;
        } else {
            v5_1 = androidx.compose.ui.Modifier.Companion;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1059887088, p26, -1, "com.yunke.helper.ui.materialHome.screen.MsgScreen (MsgScreen.kt:215)");
        }
        com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgScreen$1 v0_3 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(p20.n(), 0, 0, 0, v17_0, 8, 7);
        boolean v2_5 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(p20.l(), 0, 0, 0, v17_0, 8, 7);
        androidx.compose.runtime.Composer v14_1 = v17_0;
        androidx.compose.runtime.ScopeUpdateScope v8_1 = androidx.paging.compose.LazyPagingItemsKt.collectAsLazyPagingItems(p20.j(), 0, v14_1, 8, 1);
        v14_1.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v3_3 = v14_1.rememberedValue();
        if (v3_3 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
            v3_3 = new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgScreen$onIntent$1$1(p20);
            v14_1.updateRememberedValue(v3_3);
        }
        v14_1.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v3_5 = ((kotlin.reflect.KFunction) v3_3);
        kotlin.jvm.functions.Function0 v4_3 = androidx.paging.compose.LazyPagingItems.$stable;
        com.yunke.helper.compose.components.PagingComponentsKt.rememberPagingRefresher(com.yunke.helper.ui.materialHome.screen.MsgScreenKt.MsgScreen$lambda$8(v2_5), v8_1, v14_1, (v4_3 << 3));
        boolean v2_9 = (p26 << 6);
        androidx.compose.ui.Modifier v13_2 = v5_1;
        com.yunke.helper.ui.materialHome.screen.MsgScreenKt.MsgScreenContent(com.yunke.helper.ui.materialHome.screen.MsgScreenKt.MsgScreen$lambda$7(v0_3), v8_1, p21, ((kotlin.jvm.functions.Function1) v3_5), p22, p23, v13_2, v14_1, ((((((v4_3 << 3) | 3072) | ((p26 << 3) & 896)) | (57344 & v2_9)) | (458752 & v2_9)) | (v2_9 & 3670016)), 0);
        androidx.compose.runtime.Composer v17_1 = v14_1;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v8_2 = v17_1.endRestartGroup();
        if (v8_2 != null) {
            v8_2.updateScope(new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgScreen$1(p20, p21, p22, p23, v13_2, p26, p27));
            return;
        } else {
            return;
        }
    }

    private static final com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState MsgScreen$lambda$7(androidx.compose.runtime.State p0)
    {
        return ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState) p0.getValue());
    }

    private static final int MsgScreen$lambda$8(androidx.compose.runtime.State p0)
    {
        return ((Number) p0.getValue()).intValue();
    }

    public static final void MsgScreenContent(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState p26, androidx.paging.compose.LazyPagingItems p27, boolean p28, kotlin.jvm.functions.Function1 p29, kotlin.jvm.functions.Function0 p30, kotlin.jvm.functions.Function0 p31, androidx.compose.ui.Modifier p32, androidx.compose.runtime.Composer p33, int p34, int p35)
    {
        int v6_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "state");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "pagingItems");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "onIntent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "onRequestPermission");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "onBack");
        kotlin.jvm.functions.Function0 v5_1 = p33.startRestartGroup(-262414731);
        if ((p35 & 1) == 0) {
            if ((p34 & 14) != 0) {
                v6_0 = p34;
            } else {
                int v6_4;
                if (!v5_1.changed(p26)) {
                    v6_4 = 2;
                } else {
                    v6_4 = 4;
                }
                v6_0 = (v6_4 | p34);
            }
        } else {
            v6_0 = (p34 | 6);
        }
        if ((p35 & 2) == 0) {
            if ((p34 & 112) == 0) {
                kotlin.jvm.functions.Function0 v9_6;
                if (!v5_1.changed(p27)) {
                    v9_6 = 16;
                } else {
                    v9_6 = 32;
                }
                v6_0 |= v9_6;
            }
        } else {
            v6_0 |= 48;
        }
        if ((p35 & 4) == 0) {
            if ((p34 & 896) == 0) {
                androidx.compose.ui.platform.ViewConfiguration v10_16;
                if (!v5_1.changed(p28)) {
                    v10_16 = 128;
                } else {
                    v10_16 = 256;
                }
                v6_0 |= v10_16;
            }
        } else {
            v6_0 |= 384;
        }
        if ((p35 & 8) == 0) {
            if ((p34 & 7168) == 0) {
                androidx.compose.ui.platform.ViewConfiguration v10_20;
                if (!v5_1.changedInstance(p29)) {
                    v10_20 = 1024;
                } else {
                    v10_20 = 2048;
                }
                v6_0 |= v10_20;
            }
        } else {
            v6_0 |= 3072;
        }
        if ((p35 & 16) == 0) {
            if ((p34 & 57344) == 0) {
                androidx.compose.ui.platform.ViewConfiguration v10_24;
                if (!v5_1.changedInstance(p30)) {
                    v10_24 = 8192;
                } else {
                    v10_24 = 16384;
                }
                v6_0 |= v10_24;
            }
        } else {
            v6_0 |= 24576;
        }
        androidx.compose.ui.platform.ViewConfiguration v10_29;
        if ((p35 & 32) == 0) {
            if ((458752 & p34) == 0) {
                if (!v5_1.changedInstance(p31)) {
                    v10_29 = 65536;
                    v6_0 |= v10_29;
                } else {
                    v10_29 = 131072;
                }
            }
        } else {
            v10_29 = 196608;
        }
        androidx.compose.runtime.Composer v11_1;
        androidx.compose.ui.platform.ViewConfiguration v10_30 = (p35 & 64);
        if (v10_30 == null) {
            if ((3670016 & p34) != 0) {
                v11_1 = p32;
            } else {
                kotlin.jvm.functions.Function2 v12_0;
                v11_1 = p32;
                if (!v5_1.changed(p32)) {
                    v12_0 = 524288;
                } else {
                    v12_0 = 1048576;
                }
                v6_0 |= v12_0;
            }
        } else {
            v6_0 |= 1572864;
        }
        if (((2995931 & v6_0) == 599186) && (v5_1.getSkipping())) {
            v5_1.skipToGroupEnd();
            kotlin.jvm.functions.Function0 v9_0 = v5_1;
            androidx.compose.runtime.ScopeUpdateScope v22_0 = v11_1;
        } else {
            androidx.compose.ui.platform.ViewConfiguration v10_0;
            if (v10_30 == null) {
                v10_0 = v11_1;
            } else {
                v10_0 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-262414731, v6_0, -1, "com.yunke.helper.ui.materialHome.screen.MsgScreenContent (MsgScreen.kt:242)");
            }
            androidx.compose.ui.layout.ContentScale v13_2 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v10_0, 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.b3(), 0, 2, 0);
            v5_1.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v20 = androidx.compose.ui.Alignment.Companion;
            int v14_4 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v20.getTopStart(), 0, v5_1, 0);
            kotlin.jvm.functions.Function0 v16_1 = v10_0;
            v5_1.startReplaceableGroup(-1323940314);
            androidx.compose.ui.platform.ViewConfiguration v10_4 = ((androidx.compose.ui.unit.Density) v5_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            boolean v4_6 = ((androidx.compose.ui.unit.LayoutDirection) v5_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.runtime.Composer v11_7 = ((androidx.compose.ui.platform.ViewConfiguration) v5_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v21 = androidx.compose.ui.node.ComposeUiNode.Companion;
            kotlin.jvm.functions.Function2 v12_6 = v21.getConstructor();
            androidx.compose.ui.layout.ContentScale v13_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v13_2);
            if (v5_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v5_1.startReusableNode();
            if (!v5_1.getInserting()) {
                v5_1.useNode();
            } else {
                v5_1.createNode(v12_6);
            }
            v5_1.disableReusing();
            kotlin.jvm.functions.Function2 v12_7 = androidx.compose.runtime.Updater.constructor-impl(v5_1);
            androidx.compose.runtime.Updater.set-impl(v12_7, v14_4, v21.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_7, v10_4, v21.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_7, v4_6, v21.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_7, v11_7, v21.getSetViewConfiguration());
            v5_1.enableReusing();
            v13_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v5_1)), v5_1, Integer.valueOf(0));
            v5_1.startReplaceableGroup(2058660585);
            int v14_6 = androidx.compose.ui.Modifier.Companion;
            v22_0 = v16_1;
            kotlin.jvm.functions.Function0 v3_0 = v14_6;
            kotlin.jvm.functions.Function0 v16_2 = v5_1;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230971, v5_1, 0), 0, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v14_6, v20.getTopStart()), 0, 1, 0), 0, androidx.compose.ui.layout.ContentScale.Companion.getFillWidth(), 0, 0, v16_2, 24632, 104);
            v9_0 = v16_2;
            androidx.paging.compose.LazyPagingItems v1_2 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v3_0, 0, 1, 0);
            v9_0.startReplaceableGroup(-483455358);
            kotlin.jvm.functions.Function0 v3_4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v20.getStart(), v9_0, 0);
            v9_0.startReplaceableGroup(-1323940314);
            boolean v4_18 = ((androidx.compose.ui.unit.Density) v9_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function0 v5_5 = ((androidx.compose.ui.unit.LayoutDirection) v9_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v10_13 = ((androidx.compose.ui.platform.ViewConfiguration) v9_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v11_11 = v21.getConstructor();
            androidx.paging.compose.LazyPagingItems v1_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_2);
            if (v9_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_0.startReusableNode();
            if (!v9_0.getInserting()) {
                v9_0.useNode();
            } else {
                v9_0.createNode(v11_11);
            }
            v9_0.disableReusing();
            androidx.compose.runtime.Composer v11_12 = androidx.compose.runtime.Updater.constructor-impl(v9_0);
            androidx.compose.runtime.Updater.set-impl(v11_12, v3_4, v21.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_12, v4_18, v21.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_12, v5_5, v21.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_12, v10_13, v21.getSetViewConfiguration());
            v9_0.enableReusing();
            v1_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_0)), v9_0, Integer.valueOf(0));
            v9_0.startReplaceableGroup(2058660585);
            androidx.paging.compose.LazyPagingItems v1_5 = (v6_0 & 14);
            com.yunke.helper.ui.materialHome.screen.MsgScreenKt.MsgHeader(p26, p29, p31, v9_0, ((((v6_0 >> 6) & 112) | v1_5) | ((v6_0 >> 9) & 896)));
            kotlin.jvm.functions.Function0 v3_18 = (v6_0 >> 3);
            com.yunke.helper.ui.materialHome.screen.MsgScreenKt.MsgListArea(p26, p27, p29, p30, p28, v9_0, (((((v1_5 | (androidx.paging.compose.LazyPagingItems.$stable << 3)) | (v6_0 & 112)) | (v3_18 & 896)) | (v3_18 & 7168)) | ((v6_0 << 6) & 57344)));
            v9_0.endReplaceableGroup();
            v9_0.endNode();
            v9_0.endReplaceableGroup();
            v9_0.endReplaceableGroup();
            v9_0.endReplaceableGroup();
            v9_0.endNode();
            v9_0.endReplaceableGroup();
            v9_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.ui.platform.ViewConfiguration v10_14 = v9_0.endRestartGroup();
        if (v10_14 != null) {
            v10_14.updateScope(new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgScreenContent$2(p26, p27, p28, p29, p30, p31, v22_0, p34, p35));
            return;
        } else {
            return;
        }
    }

    private static final void PermissionCard(kotlin.jvm.functions.Function0 p62, androidx.compose.runtime.Composer p63, int p64)
    {
        String v3_3;
        int v10_2 = p63.startRestartGroup(685490871);
        if ((p64 & 14) != 0) {
            v3_3 = p64;
        } else {
            String v3_2;
            if (!v10_2.changedInstance(p62)) {
                v3_2 = 2;
            } else {
                v3_2 = 4;
            }
            v3_3 = (v3_2 | p64);
        }
        if (((v3_3 & 11) == 2) && (v10_2.getSkipping())) {
            v10_2.skipToGroupEnd();
            androidx.compose.runtime.Composer v24 = v10_2;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(685490871, v3_3, -1, "com.yunke.helper.ui.materialHome.screen.PermissionCard (MsgScreen.kt:486)");
            }
            boolean v2_12 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            androidx.compose.ui.Modifier$Companion v13 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppColors v28 = com.yunke.helper.compose.theme.AppColors.a;
            String v3_18 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v13, 0, 1, 0), com.yunke.helper.ui.materialHome.screen.MsgScreenKt.MsgPillShape), v28.G0(), 0, 2, 0);
            v10_2.startReplaceableGroup(1157296644);
            androidx.compose.ui.Modifier v4_19 = v10_2.changed(p62);
            long v5_13 = v10_2.rememberedValue();
            if ((v4_19 != null) || (v5_13 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v5_13 = new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$PermissionCard$1$1(p62);
                v10_2.updateRememberedValue(v5_13);
            }
            v10_2.endReplaceableGroup();
            com.yunke.helper.compose.theme.AppDimensions v29 = com.yunke.helper.compose.theme.AppDimensions.a;
            String v3_21 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v3_18, 0, 0, 0, ((kotlin.jvm.functions.Function0) v5_13), 7, 0), v29.Te(), v29.Te(), v29.Ze(), v29.Te());
            v10_2.startReplaceableGroup(693286680);
            boolean v2_13 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v2_12, v10_2, 48);
            v10_2.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v4_31 = ((androidx.compose.ui.unit.Density) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v5_2 = ((androidx.compose.ui.unit.LayoutDirection) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v6_2 = ((androidx.compose.ui.platform.ViewConfiguration) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v7_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v8_0 = v7_0.getConstructor();
            String v3_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_21);
            if (v10_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_2.startReusableNode();
            if (!v10_2.getInserting()) {
                v10_2.useNode();
            } else {
                v10_2.createNode(v8_0);
            }
            v10_2.disableReusing();
            int v8_1 = androidx.compose.runtime.Updater.constructor-impl(v10_2);
            androidx.compose.runtime.Updater.set-impl(v8_1, v2_13, v7_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_1, v4_31, v7_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_1, v5_2, v7_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_1, v6_2, v7_0.getSetViewConfiguration());
            v10_2.enableReusing();
            v3_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_2)), v10_2, Integer.valueOf(0));
            v10_2.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231697, v10_2, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v13, v29.ef()), 0, 0, 0, 0, v10_2, 440, 120);
            v24 = v10_2;
            androidx.compose.ui.Modifier v4_5 = v13;
            boolean v2_7 = v4_5;
            androidx.compose.material3.TextKt.Text--4IGK_g("开启微信消息通知服务，重要消息不错过", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v4_5, 1065353216, 0, 2, 0), v29.tf(), 0, 0, 0, 14, 0), v28.O3(), v29.wg(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, 0, v24, 200070, 3120, 120784);
            androidx.compose.material3.TextKt.Text--4IGK_g("去开启", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v2_7, v29.Ue(), 0, 0, 0, 14, 0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v28.K0()), androidx.compose.ui.graphics.Color.box-impl(v28.J0())})), 0, 0, 0, 14, 0), 0, v29.ug(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554426, 0), v24, 54, 0, 65532);
            v24.endReplaceableGroup();
            v24.endNode();
            v24.endReplaceableGroup();
            v24.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v2_10 = v24.endRestartGroup();
        if (v2_10) {
            v2_10.updateScope(new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$PermissionCard$3(p62, p64));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$BrowseCard(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$BrowseUiModel p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.materialHome.screen.MsgScreenKt.BrowseCard(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$ClearUnreadCapsule(kotlin.jvm.functions.Function1 p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.materialHome.screen.MsgScreenKt.ClearUnreadCapsule(p0, p1, p2);
        return;
    }

    public static final synthetic void access$DiscussionAvatarStackPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.materialHome.screen.MsgScreenKt.DiscussionAvatarStackPreview(p0, p1);
        return;
    }

    public static final synthetic void access$MsgHeader(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState p0, kotlin.jvm.functions.Function1 p1, kotlin.jvm.functions.Function0 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.materialHome.screen.MsgScreenKt.MsgHeader(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$MsgItemRowPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.materialHome.screen.MsgScreenKt.MsgItemRowPreview(p0, p1);
        return;
    }

    public static final synthetic void access$MsgList(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState p0, androidx.paging.compose.LazyPagingItems p1, boolean p2, kotlin.jvm.functions.Function1 p3, kotlin.jvm.functions.Function0 p4, androidx.compose.runtime.Composer p5, int p6)
    {
        com.yunke.helper.ui.materialHome.screen.MsgScreenKt.MsgList(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final synthetic void access$MsgListArea(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState p0, androidx.paging.compose.LazyPagingItems p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function0 p3, boolean p4, androidx.compose.runtime.Composer p5, int p6)
    {
        com.yunke.helper.ui.materialHome.screen.MsgScreenKt.MsgListArea(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final synthetic void access$PermissionCard(kotlin.jvm.functions.Function0 p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.materialHome.screen.MsgScreenKt.PermissionCard(p0, p1, p2);
        return;
    }

    public static final int msgIconRes(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        String v0_6 = p5.n();
        String v1_4 = v0_6.hashCode();
        if (v1_4 == 1572) {
            if (v0_6.equals("15")) {
                if (!kotlin.text.StringsKt.contains$default(p5.k(), "小红书", 0, 2, 0)) {
                    if (!kotlin.text.StringsKt.contains$default(p5.k(), "抖音", 0, 2, 0)) {
                        return 2131231860;
                    } else {
                        return 2131231859;
                    }
                } else {
                    return 2131231896;
                }
            }
        } else {
            switch (v1_4) {
                case 49:
                    if (v0_6.equals("1")) {
                        return 2131231703;
                    }
                case 50:
                    if (v0_6.equals("2")) {
                        return 2131231699;
                    }
                case 51:
                    if (v0_6.equals("3")) {
                        return 2131231689;
                    }
                case 52:
                    if (v0_6.equals("4")) {
                    }
                    break;
                case 53:
                    if (v0_6.equals("5")) {
                    }
                    break;
                case 54:
                    if (v0_6.equals("6")) {
                        return 2131231695;
                    }
                case 55:
                    if (v0_6.equals("7")) {
                        return 2131231700;
                    }
                case 56:
                    if (v0_6.equals("8")) {
                        return 2131231691;
                    }
                case 57:
                    if (v0_6.equals("9")) {
                        return 2131231690;
                    }
                default:
                    switch (v1_4) {
                        case 1567:
                            if (v0_6.equals("10")) {
                                return 2131231692;
                            }
                        case 1568:
                            if (v0_6.equals("11")) {
                                return 2131231693;
                            }
                        case 1569:
                            if (v0_6.equals("12")) {
                                return 2131231701;
                            }
                        default:
                    }
            }
            return 2131231702;
        }
        if (p5.q() != 2) {
            return 2131231705;
        } else {
            return 2131231704;
        }
    }

    private static final com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel sampleMsg(String p9, int p10, String p11, String p12, String p13, boolean p14, String p15)
    {
        return new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel(p9, p10, "", p11, p12, p13, p15, p14);
    }
}
