package com.yunke.helper.ui.materialHome.newTask;
public final class NewAddWeworkGroupTaskActivityKt {

    public static final void GroupMemberSelectionView(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupViewModel p45, androidx.compose.ui.Modifier p46, androidx.compose.runtime.Composer p47, int p48, int p49)
    {
        int v4_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p45, "viewModel");
        androidx.compose.runtime.Composer v8_10 = p47.startRestartGroup(-1715459477);
        if ((p49 & 2) == 0) {
            v4_0 = p46;
        } else {
            v4_0 = androidx.compose.ui.Modifier.Companion;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1715459477, p48, -1, "com.yunke.helper.ui.materialHome.newTask.GroupMemberSelectionView (NewAddWeworkGroupTaskActivity.kt:559)");
        }
        int v3_0 = p45.getGroupMemberMode();
        String v5_5 = ((androidx.compose.ui.focus.FocusManager) v8_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalFocusManager()));
        com.yunke.helper.compose.theme.AppColors v29 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.compose.theme.AppDimensions v30 = com.yunke.helper.compose.theme.AppDimensions.a;
        int v10_15 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v4_0, 0, 1, 0), v29.G0(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v30.Ne())), v30.Xe());
        v8_10.startReplaceableGroup(733328855);
        androidx.compose.ui.Alignment$Companion v31 = androidx.compose.ui.Alignment.Companion;
        int v12_19 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v31.getTopStart(), 0, v8_10, 0);
        v8_10.startReplaceableGroup(-1323940314);
        int v15_15 = ((androidx.compose.ui.unit.Density) v8_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivityKt$GroupMemberSelectionView$1$1$7 v6_37 = ((androidx.compose.ui.unit.LayoutDirection) v8_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v7_18 = ((androidx.compose.ui.platform.ViewConfiguration) v8_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.ui.node.ComposeUiNode$Companion v32 = androidx.compose.ui.node.ComposeUiNode.Companion;
        int v9_30 = v32.getConstructor();
        int v10_26 = androidx.compose.ui.layout.LayoutKt.materializerOf(v10_15);
        if (v8_10.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v8_10.startReusableNode();
        if (!v8_10.getInserting()) {
            v8_10.useNode();
        } else {
            v8_10.createNode(v9_30);
        }
        v8_10.disableReusing();
        int v9_33 = androidx.compose.runtime.Updater.constructor-impl(v8_10);
        androidx.compose.runtime.Updater.set-impl(v9_33, v12_19, v32.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v9_33, v15_15, v32.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v9_33, v6_37, v32.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v9_33, v7_18, v32.getSetViewConfiguration());
        v8_10.enableReusing();
        v10_26.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_10)), v8_10, Integer.valueOf(0));
        v8_10.startReplaceableGroup(2058660585);
        v8_10.startReplaceableGroup(-483455358);
        int v7_2 = androidx.compose.ui.Modifier.Companion;
        androidx.compose.foundation.layout.Arrangement v33 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
        int v9_1 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v33.getTop(), v31.getStart(), v8_10, 0);
        v8_10.startReplaceableGroup(-1323940314);
        int v10_3 = ((androidx.compose.ui.unit.Density) v8_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        androidx.compose.runtime.Composer v11_2 = ((androidx.compose.ui.unit.LayoutDirection) v8_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v12_2 = ((androidx.compose.ui.platform.ViewConfiguration) v8_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        int v15_0 = v32.getConstructor();
        int v13_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_2);
        if (v8_10.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v8_10.startReusableNode();
        if (!v8_10.getInserting()) {
            v8_10.useNode();
        } else {
            v8_10.createNode(v15_0);
        }
        v8_10.disableReusing();
        int v15_1 = androidx.compose.runtime.Updater.constructor-impl(v8_10);
        androidx.compose.runtime.Updater.set-impl(v15_1, v9_1, v32.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v15_1, v10_3, v32.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v15_1, v11_2, v32.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v15_1, v12_2, v32.getSetViewConfiguration());
        v8_10.enableReusing();
        v13_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_10)), v8_10, Integer.valueOf(0));
        v8_10.startReplaceableGroup(2058660585);
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v7_2, v30.cf()), v8_10, 6);
        androidx.compose.runtime.Composer v25_0 = v8_10;
        int v34 = 733328855;
        int v46_1 = v3_0;
        com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupViewModel v0_1 = v7_2;
        androidx.compose.ui.Modifier v43 = v4_0;
        androidx.compose.runtime.ScopeUpdateScope v1_1 = v5_5;
        androidx.compose.material3.TextKt.Text--4IGK_g("群成员", 0, v29.O3(), v30.Ag(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v25_0, 200070, 0, 131026);
        androidx.compose.runtime.Composer v8_1 = v25_0;
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_1, v30.Se()), v8_1, 6);
        String v5_8 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_1, 0, 1, 0), v29.Q3(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 5)))), 0, 0, 0, new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivityKt$GroupMemberSelectionView$1$1$1(v1_1, p45), 7, 0), v30.Ve(), v30.Se());
        v8_1.startReplaceableGroup(733328855);
        int v9_14 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v31.getTopStart(), 0, v8_1, 0);
        v8_1.startReplaceableGroup(-1323940314);
        int v12_7 = ((androidx.compose.ui.unit.Density) v8_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        int v13_7 = ((androidx.compose.ui.unit.LayoutDirection) v8_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        androidx.compose.ui.Modifier v14_6 = ((androidx.compose.ui.platform.ViewConfiguration) v8_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        int v15_5 = v32.getConstructor();
        String v5_9 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_8);
        if (v8_1.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v8_1.startReusableNode();
        if (!v8_1.getInserting()) {
            v8_1.useNode();
        } else {
            v8_1.createNode(v15_5);
        }
        v8_1.disableReusing();
        int v15_6 = androidx.compose.runtime.Updater.constructor-impl(v8_1);
        androidx.compose.runtime.Updater.set-impl(v15_6, v9_14, v32.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v15_6, v12_7, v32.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v15_6, v13_7, v32.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v15_6, v14_6, v32.getSetViewConfiguration());
        v8_1.enableReusing();
        v5_9.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_1)), v8_1, Integer.valueOf(0));
        v8_1.startReplaceableGroup(2058660585);
        com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivityKt$GroupMemberSelectionView$1$1$7 v6_15 = v31.getCenterVertically();
        int v13_8 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_1, 0, 1, 0);
        v8_1.startReplaceableGroup(693286680);
        com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivityKt$GroupMemberSelectionView$1$1$7 v6_16 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v33.getStart(), v6_15, v8_1, 48);
        v8_1.startReplaceableGroup(-1323940314);
        int v12_12 = ((androidx.compose.ui.unit.Density) v8_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        int v15_9 = ((androidx.compose.ui.unit.LayoutDirection) v8_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v9_20 = ((androidx.compose.ui.platform.ViewConfiguration) v8_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        int v10_10 = v32.getConstructor();
        int v13_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v13_8);
        if (v8_1.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v8_1.startReusableNode();
        if (!v8_1.getInserting()) {
            v8_1.useNode();
        } else {
            v8_1.createNode(v10_10);
        }
        int v4_8;
        v8_1.disableReusing();
        int v10_11 = androidx.compose.runtime.Updater.constructor-impl(v8_1);
        androidx.compose.runtime.Updater.set-impl(v10_11, v6_16, v32.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v10_11, v12_12, v32.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v10_11, v15_9, v32.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v10_11, v9_20, v32.getSetViewConfiguration());
        v8_1.enableReusing();
        v13_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_1)), v8_1, Integer.valueOf(0));
        v8_1.startReplaceableGroup(2058660585);
        androidx.compose.foundation.layout.RowScopeInstance v18_1 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
        androidx.compose.runtime.Composer v25_1 = v8_1;
        int v19_3 = v0_1;
        androidx.compose.foundation.layout.RowScopeInstance v37_1 = v18_1;
        com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivityKt$GroupMemberSelectionView$2 v2_1 = v19_3;
        androidx.compose.material3.TextKt.Text--4IGK_g("昵称搜索", androidx.compose.foundation.layout.RowScope.weight$default(v18_1, v19_3, 1065353216, 0, 2, 0), v29.O3(), v30.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v25_1, 3462, 0, 131056);
        androidx.compose.runtime.Composer v8_3 = v25_1;
        if (v46_1 != 0) {
            v4_8 = 2131232155;
        } else {
            v4_8 = 2131232154;
        }
        androidx.compose.runtime.Composer v11_13 = v8_3;
        androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(v4_8, v8_3, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v2_1, v30.af()), 0, 0, 0, 0, v11_13, 440, 120);
        androidx.compose.runtime.Composer v8_5 = v11_13;
        v8_5.endReplaceableGroup();
        v8_5.endNode();
        v8_5.endReplaceableGroup();
        v8_5.endReplaceableGroup();
        v8_5.endReplaceableGroup();
        v8_5.endNode();
        v8_5.endReplaceableGroup();
        v8_5.endReplaceableGroup();
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_1, v30.Se()), v8_5, 6);
        androidx.compose.runtime.ScopeUpdateScope v1_3 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_1, 0, 1, 0), v29.Q3(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 5)))), 0, 0, 0, new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivityKt$GroupMemberSelectionView$1$1$3(v1_1, p45), 7, 0), v30.Ve(), v30.Se());
        v8_5.startReplaceableGroup(733328855);
        int v4_17 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v31.getTopStart(), 0, v8_5, 0);
        v8_5.startReplaceableGroup(-1323940314);
        String v5_19 = ((androidx.compose.ui.unit.Density) v8_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivityKt$GroupMemberSelectionView$1$1$7 v6_28 = ((androidx.compose.ui.unit.LayoutDirection) v8_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v7_11 = ((androidx.compose.ui.platform.ViewConfiguration) v8_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        int v9_24 = v32.getConstructor();
        androidx.compose.runtime.ScopeUpdateScope v1_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_3);
        if (v8_5.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v8_5.startReusableNode();
        if (!v8_5.getInserting()) {
            v8_5.useNode();
        } else {
            v8_5.createNode(v9_24);
        }
        v8_5.disableReusing();
        int v9_25 = androidx.compose.runtime.Updater.constructor-impl(v8_5);
        androidx.compose.runtime.Updater.set-impl(v9_25, v4_17, v32.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v9_25, v5_19, v32.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v9_25, v6_28, v32.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v9_25, v7_11, v32.getSetViewConfiguration());
        v8_5.enableReusing();
        v1_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_5)), v8_5, Integer.valueOf(0));
        v8_5.startReplaceableGroup(2058660585);
        androidx.compose.runtime.ScopeUpdateScope v1_5 = v31.getCenterVertically();
        int v4_24 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_1, 0, 1, 0);
        v8_5.startReplaceableGroup(693286680);
        androidx.compose.runtime.ScopeUpdateScope v1_6 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v33.getStart(), v1_5, v8_5, 48);
        v8_5.startReplaceableGroup(-1323940314);
        com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivityKt$GroupMemberSelectionView$1$1$7 v6_34 = ((androidx.compose.ui.unit.Density) v8_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        int v7_15 = ((androidx.compose.ui.unit.LayoutDirection) v8_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v9_28 = ((androidx.compose.ui.platform.ViewConfiguration) v8_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        int v10_21 = v32.getConstructor();
        int v4_25 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_24);
        if (v8_5.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v8_5.startReusableNode();
        if (!v8_5.getInserting()) {
            v8_5.useNode();
        } else {
            v8_5.createNode(v10_21);
        }
        int v4_27;
        v8_5.disableReusing();
        int v10_22 = androidx.compose.runtime.Updater.constructor-impl(v8_5);
        androidx.compose.runtime.Updater.set-impl(v10_22, v1_6, v32.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v10_22, v6_34, v32.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v10_22, v7_15, v32.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v10_22, v9_28, v32.getSetViewConfiguration());
        v8_5.enableReusing();
        v4_25.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_5)), v8_5, Integer.valueOf(0));
        v8_5.startReplaceableGroup(2058660585);
        androidx.compose.runtime.Composer v25_3 = v8_5;
        androidx.compose.material3.TextKt.Text--4IGK_g("企微标签", androidx.compose.foundation.layout.RowScope.weight$default(v37_1, v2_1, 1065353216, 0, 2, 0), v29.O3(), v30.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v25_3, 3462, 0, 131056);
        androidx.compose.runtime.ScopeUpdateScope v1_12 = v46_1;
        androidx.compose.runtime.Composer v8_7 = v25_3;
        if (v1_12 != 1) {
            v4_27 = 2131232155;
        } else {
            v4_27 = 2131232154;
        }
        androidx.compose.runtime.Composer v11_20 = v8_7;
        androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(v4_27, v8_7, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v2_1, v30.af()), 0, 0, 0, 0, v11_20, 440, 120);
        androidx.compose.runtime.Composer v8_9 = v11_20;
        v8_9.endReplaceableGroup();
        v8_9.endNode();
        v8_9.endReplaceableGroup();
        v8_9.endReplaceableGroup();
        v8_9.endReplaceableGroup();
        v8_9.endNode();
        v8_9.endReplaceableGroup();
        v8_9.endReplaceableGroup();
        if (v1_12 == null) {
            v8_9.startReplaceableGroup(-1786248542);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_1, v30.Se()), v8_9, 6);
            com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivityKt.SimpleInputField(p45.getGroupWechatFriendText(), "请输入微信好友名，多个以顿号分隔", new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivityKt$GroupMemberSelectionView$1$1$5(p45), 0, v8_9, 48, 8);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_1, v30.rf()), v8_9, 6);
            com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivityKt.SimpleInputField(p45.getGroupWeworkFriendText(), "外部客户请按格式添加：名称@企业名称 多个以顿号分隔", new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivityKt$GroupMemberSelectionView$1$1$6(p45), 0, v8_9, 48, 8);
            v8_9.endReplaceableGroup();
        } else {
            if (v1_12 == 1) {
                v8_9.startReplaceableGroup(-1786247766);
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_1, v30.Se()), v8_9, 6);
                com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivityKt.SimpleInputField(p45.getGroupTagText(), "请输入企业微信标签名称，多个以顿号分隔", new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivityKt$GroupMemberSelectionView$1$1$7(p45), 0, v8_9, 48, 8);
                v8_9.endReplaceableGroup();
            } else {
                v8_9.startReplaceableGroup(-1786247374);
                v8_9.endReplaceableGroup();
            }
        }
        v8_9.endReplaceableGroup();
        v8_9.endNode();
        v8_9.endReplaceableGroup();
        v8_9.endReplaceableGroup();
        v8_9.endReplaceableGroup();
        v8_9.endNode();
        v8_9.endReplaceableGroup();
        v8_9.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v1_23 = v8_9.endRestartGroup();
        if (v1_23 != null) {
            v1_23.updateScope(new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivityKt$GroupMemberSelectionView$2(p45, v43, p48, p49));
            return;
        } else {
            return;
        }
    }

    public static final void JoinNoticeSwitchView(boolean p71, String p72, kotlin.jvm.functions.Function1 p73, kotlin.jvm.functions.Function1 p74, androidx.compose.ui.Modifier p75, androidx.compose.runtime.Composer p76, int p77, int p78)
    {
        androidx.compose.ui.Modifier v2_10;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p72, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p73, "onCheckedChange");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p74, "onTextChange");
        int v6_0 = p76.startRestartGroup(831176452);
        if ((p78 & 1) == 0) {
            if ((p77 & 14) != 0) {
                v2_10 = p77;
            } else {
                androidx.compose.ui.Modifier v2_13;
                if (!v6_0.changed(p71)) {
                    v2_13 = 2;
                } else {
                    v2_13 = 4;
                }
                v2_10 = (v2_13 | p77);
            }
        } else {
            v2_10 = (p77 | 6);
        }
        if ((p78 & 2) == 0) {
            if ((p77 & 112) == 0) {
                int v3_19;
                if (!v6_0.changed(p72)) {
                    v3_19 = 16;
                } else {
                    v3_19 = 32;
                }
                v2_10 |= v3_19;
            }
        } else {
            v2_10 |= 48;
        }
        if ((p78 & 4) == 0) {
            if ((p77 & 896) == 0) {
                int v3_29;
                if (!v6_0.changedInstance(p73)) {
                    v3_29 = 128;
                } else {
                    v3_29 = 256;
                }
                v2_10 |= v3_29;
            }
        } else {
            v2_10 |= 384;
        }
        if ((p78 & 8) == 0) {
            if ((p77 & 7168) == 0) {
                int v3_38;
                if (!v6_0.changedInstance(p74)) {
                    v3_38 = 1024;
                } else {
                    v3_38 = 2048;
                }
                v2_10 |= v3_38;
            }
        } else {
            v2_10 |= 3072;
        }
        int v4_20;
        int v3_39 = (p78 & 16);
        if (v3_39 == 0) {
            if ((57344 & p77) != 0) {
                v4_20 = p75;
            } else {
                androidx.compose.runtime.internal.ComposableLambda v5_16;
                v4_20 = p75;
                if (!v6_0.changed(p75)) {
                    v5_16 = 8192;
                } else {
                    v5_16 = 16384;
                }
                v2_10 |= v5_16;
            }
        } else {
            v2_10 |= 24576;
        }
        int v14_2 = v2_10;
        if (((46811 & v14_2) == 9362) && (v6_0.getSkipping())) {
            v6_0.skipToGroupEnd();
            androidx.compose.runtime.internal.ComposableLambda v5_14 = v4_20;
        } else {
            androidx.compose.runtime.internal.ComposableLambda v15_2;
            if (v3_39 == 0) {
                v15_2 = v4_20;
            } else {
                v15_2 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(831176452, v14_2, -1, "com.yunke.helper.ui.materialHome.newTask.JoinNoticeSwitchView (NewAddWeworkGroupTaskActivity.kt:683)");
            }
            boolean v0_18 = ((androidx.compose.ui.focus.FocusManager) v6_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalFocusManager()));
            com.yunke.helper.compose.theme.AppColors v38 = com.yunke.helper.compose.theme.AppColors.a;
            com.yunke.helper.compose.theme.AppDimensions v39 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.runtime.internal.ComposableLambda v5_2 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v15_2, 0, 1, 0), v38.G0(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v39.Ne())), v39.Xe());
            v6_0.startReplaceableGroup(733328855);
            int v7_3 = androidx.compose.ui.Alignment.Companion;
            int v8_1 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v7_3.getTopStart(), 0, v6_0, 0);
            v6_0.startReplaceableGroup(-1323940314);
            int v3_3 = ((androidx.compose.ui.unit.Density) v6_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v4_3 = ((androidx.compose.ui.unit.LayoutDirection) v6_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier v2_4 = ((androidx.compose.ui.platform.ViewConfiguration) v6_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v19_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v13_2 = v19_0.getConstructor();
            androidx.compose.runtime.internal.ComposableLambda v5_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_2);
            if (v6_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v6_0.startReusableNode();
            if (!v6_0.getInserting()) {
                v6_0.useNode();
            } else {
                v6_0.createNode(v13_2);
            }
            v6_0.disableReusing();
            int v13_3 = androidx.compose.runtime.Updater.constructor-impl(v6_0);
            androidx.compose.runtime.Updater.set-impl(v13_3, v8_1, v19_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_3, v3_3, v19_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_3, v4_3, v19_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_3, v2_4, v19_0.getSetViewConfiguration());
            v6_0.enableReusing();
            v5_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6_0)), v6_0, Integer.valueOf(0));
            v6_0.startReplaceableGroup(2058660585);
            v6_0.startReplaceableGroup(-483455358);
            int v13_4 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.ui.Modifier v2_9 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            int v3_5 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v2_9.getTop(), v7_3.getStart(), v6_0, 0);
            v6_0.startReplaceableGroup(-1323940314);
            int v4_8 = ((androidx.compose.ui.unit.Density) v6_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.runtime.internal.ComposableLambda v5_7 = ((androidx.compose.ui.unit.LayoutDirection) v6_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_4 = ((androidx.compose.ui.platform.ViewConfiguration) v6_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            kotlin.jvm.functions.Function1 v1_8 = v19_0.getConstructor();
            long v22_0 = v2_9;
            androidx.compose.ui.Modifier v2_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v13_4);
            if (v6_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v6_0.startReusableNode();
            if (!v6_0.getInserting()) {
                v6_0.useNode();
            } else {
                v6_0.createNode(v1_8);
            }
            v6_0.disableReusing();
            kotlin.jvm.functions.Function1 v1_9 = androidx.compose.runtime.Updater.constructor-impl(v6_0);
            int v23_2 = v7_3;
            androidx.compose.runtime.Updater.set-impl(v1_9, v3_5, v19_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v1_9, v4_8, v19_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v1_9, v5_7, v19_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v1_9, v8_4, v19_0.getSetViewConfiguration());
            v6_0.enableReusing();
            v2_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6_0)), v6_0, Integer.valueOf(0));
            v6_0.startReplaceableGroup(2058660585);
            int v4_9 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v13_4, 0, 1, 0);
            androidx.compose.runtime.internal.ComposableLambda v5_8 = v23_2.getCenterVertically();
            v6_0.startReplaceableGroup(693286680);
            androidx.compose.runtime.internal.ComposableLambda v5_9 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v22_0.getStart(), v5_8, v6_0, 48);
            v6_0.startReplaceableGroup(-1323940314);
            int v7_10 = ((androidx.compose.ui.unit.Density) v6_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v8_8 = ((androidx.compose.ui.unit.LayoutDirection) v6_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function1 v1_16 = ((androidx.compose.ui.platform.ViewConfiguration) v6_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.Modifier v2_15 = v19_0.getConstructor();
            int v4_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_9);
            if (v6_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v6_0.startReusableNode();
            if (!v6_0.getInserting()) {
                v6_0.useNode();
            } else {
                v6_0.createNode(v2_15);
            }
            androidx.compose.runtime.internal.ComposableLambda v40;
            v6_0.disableReusing();
            androidx.compose.ui.Modifier v2_16 = androidx.compose.runtime.Updater.constructor-impl(v6_0);
            androidx.compose.runtime.Updater.set-impl(v2_16, v5_9, v19_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v2_16, v7_10, v19_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v2_16, v8_8, v19_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v2_16, v1_16, v19_0.getSetViewConfiguration());
            v6_0.enableReusing();
            v4_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6_0)), v6_0, Integer.valueOf(0));
            v6_0.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.components.Texts.a.a("入群通知话术", 0, 0, v6_0, 3078, 6);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v13_4, 1065353216, 0, 2, 0), v6_0, 0);
            com.yunke.helper.compose.components.Switch.a.a(p71, new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivityKt$JoinNoticeSwitchView$1$1$1$1(v0_18, p73), 0, 1, new com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle(0, 0, 0, 0, 0, 0, 0, 0, 255, 0), v6_0, ((v14_2 & 14) | 199680), 4);
            v6_0.endReplaceableGroup();
            v6_0.endNode();
            v6_0.endReplaceableGroup();
            v6_0.endReplaceableGroup();
            v6_0.startReplaceableGroup(-470741107);
            if (!p71) {
                v40 = v15_2;
            } else {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v13_4, v39.Se()), v6_0, 6);
                kotlin.jvm.functions.Function1 v1_22 = v13_4;
                v40 = v15_2;
                androidx.compose.ui.Modifier v2_24 = v14_2;
                androidx.compose.material3.TextKt.Text--4IGK_g("建议包含建群目的、服务内容或沟通规则", 0, v38.N3(), v39.wg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v6_0, 3462, 0, 131058);
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_22, v39.wf()), v6_0, 6);
                int v16_3 = v6_0;
                androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(p72, p74, androidx.compose.foundation.layout.SizeKt.heightIn-VpY3zN4$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v1_22, 0, 1, 0), v38.Q3(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 5)))), v39.xf(), 0, 2, 0), 0, 0, androidx.compose.ui.text.TextStyle.copy-CXVQc50$default(((androidx.compose.ui.text.TextStyle) v6_0.consume(androidx.compose.material3.TextKt.getLocalTextStyle())), v38.O3(), v39.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194300, 0), 0, 0, 0, 0, 0, 0, 0, 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v6_0, -999548349, 1, new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivityKt$JoinNoticeSwitchView$1$1$2(p72)), v16_3, ((((v2_24 >> 3) & 14) | 100663296) | ((v2_24 >> 6) & 112)), 196608, 32472);
                v6_0 = v16_3;
            }
            v6_0.endReplaceableGroup();
            v6_0.endReplaceableGroup();
            v6_0.endNode();
            v6_0.endReplaceableGroup();
            v6_0.endReplaceableGroup();
            v6_0.endReplaceableGroup();
            v6_0.endNode();
            v6_0.endReplaceableGroup();
            v6_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v5_14 = v40;
        }
        int v8_17 = v6_0.endRestartGroup();
        if (v8_17 != 0) {
            v8_17.updateScope(new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivityKt$JoinNoticeSwitchView$2(p71, p72, p73, p74, v5_14, p77, p78));
            return;
        } else {
            return;
        }
    }

    public static final void SimpleInputField(String p40, String p41, kotlin.jvm.functions.Function1 p42, androidx.compose.ui.Modifier p43, androidx.compose.runtime.Composer p44, int p45, int p46)
    {
        int v6_6;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p40, "value");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p41, "hint");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p42, "onValueChange");
        androidx.compose.ui.text.TextStyle v5_1 = p44.startRestartGroup(-1594142735);
        if ((p46 & 1) == 0) {
            if ((p45 & 14) != 0) {
                v6_6 = p45;
            } else {
                int v6_8;
                if (!v5_1.changed(p40)) {
                    v6_8 = 2;
                } else {
                    v6_8 = 4;
                }
                v6_6 = (v6_8 | p45);
            }
        } else {
            v6_6 = (p45 | 6);
        }
        if ((p46 & 2) == 0) {
            if ((p45 & 112) == 0) {
                int v8_4;
                if (!v5_1.changed(p41)) {
                    v8_4 = 16;
                } else {
                    v8_4 = 32;
                }
                v6_6 |= v8_4;
            }
        } else {
            v6_6 |= 48;
        }
        if ((p46 & 4) == 0) {
            if ((p45 & 896) == 0) {
                int v8_8;
                if (!v5_1.changedInstance(p42)) {
                    v8_8 = 128;
                } else {
                    v8_8 = 256;
                }
                v6_6 |= v8_8;
            }
        } else {
            v6_6 |= 384;
        }
        int v9_3;
        int v8_9 = (p46 & 8);
        if (v8_9 == 0) {
            if ((p45 & 7168) != 0) {
                v9_3 = p43;
            } else {
                int v10_6;
                v9_3 = p43;
                if (!v5_1.changed(p43)) {
                    v10_6 = 1024;
                } else {
                    v10_6 = 2048;
                }
                v6_6 |= v10_6;
            }
        } else {
            v6_6 |= 3072;
        }
        if (((v6_6 & 5851) == 1170) && (v5_1.getSkipping())) {
            v5_1.skipToGroupEnd();
            int v16_0 = v5_1;
            androidx.compose.ui.Modifier v4_4 = v9_3;
        } else {
            int v8_10;
            if (v8_9 == 0) {
                v8_10 = v9_3;
            } else {
                v8_10 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1594142735, v6_6, -1, "com.yunke.helper.ui.materialHome.newTask.SimpleInputField (NewAddWeworkGroupTaskActivity.kt:512)");
            }
            androidx.compose.ui.Modifier v4_10 = com.yunke.helper.compose.theme.AppDimensions.a;
            com.yunke.helper.compose.theme.AppColors v39 = com.yunke.helper.compose.theme.AppColors.a;
            v16_0 = v5_1;
            androidx.compose.ui.Modifier v20 = v8_10;
            androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(p40, p42, androidx.compose.foundation.layout.SizeKt.heightIn-VpY3zN4$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v8_10, 0, 1, 0), v39.Q3(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 5)))), v4_10.xf(), 0, 2, 0), 0, 0, androidx.compose.ui.text.TextStyle.copy-CXVQc50$default(((androidx.compose.ui.text.TextStyle) v5_1.consume(androidx.compose.material3.TextKt.getLocalTextStyle())), v39.O3(), v4_10.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194300, 0), 0, 0, 0, 0, 0, 0, 0, 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v5_1, 558220027, 1, new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivityKt$SimpleInputField$1(p40, p41, v6_6)), v16_0, ((100663296 | (v6_6 & 14)) | ((v6_6 >> 3) & 112)), 196608, 32472);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v4_4 = v20;
        }
        int v7_6 = v16_0.endRestartGroup();
        if (v7_6 != 0) {
            v7_6.updateScope(new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivityKt$SimpleInputField$2(p40, p41, p42, v4_4, p45, p46));
            return;
        } else {
            return;
        }
    }

    public static final void TaskPersonnelSelection(String p44, kotlin.jvm.functions.Function0 p45, androidx.compose.ui.Modifier p46, androidx.compose.runtime.Composer p47, int p48, int p49)
    {
        androidx.compose.runtime.ScopeUpdateScope v2_0;
        androidx.compose.ui.Modifier v3_0;
        androidx.compose.runtime.Composer v12_2 = p47.startRestartGroup(-751387476);
        kotlin.jvm.functions.Function0 v1_14 = (p49 & 1);
        if (v1_14 == null) {
            if ((p48 & 14) != 0) {
                v2_0 = p44;
                v3_0 = p48;
            } else {
                androidx.compose.ui.Modifier v3_2;
                v2_0 = p44;
                if (!v12_2.changed(p44)) {
                    v3_2 = 2;
                } else {
                    v3_2 = 4;
                }
                v3_0 = (v3_2 | p48);
            }
        } else {
            v3_0 = (p48 | 6);
            v2_0 = p44;
        }
        int v6_8;
        androidx.compose.ui.graphics.painter.Painter v5_5 = (p49 & 2);
        if (v5_5 == null) {
            if ((p48 & 112) != 0) {
                v6_8 = p45;
            } else {
                androidx.compose.ui.Modifier v7_18;
                v6_8 = p45;
                if (!v12_2.changedInstance(p45)) {
                    v7_18 = 16;
                } else {
                    v7_18 = 32;
                }
                v3_0 |= v7_18;
            }
        } else {
            v3_0 |= 48;
        }
        int v8_6;
        androidx.compose.ui.Modifier v7_20 = (p49 & 4);
        if (v7_20 == null) {
            if ((p48 & 896) != 0) {
                v8_6 = p46;
            } else {
                int v9_12;
                v8_6 = p46;
                if (!v12_2.changed(p46)) {
                    v9_12 = 128;
                } else {
                    v9_12 = 256;
                }
                v3_0 |= v9_12;
            }
        } else {
            v3_0 |= 384;
        }
        if (((v3_0 & 731) == 146) && (v12_2.getSkipping())) {
            v12_2.skipToGroupEnd();
            kotlin.jvm.functions.Function0 v1_19 = v2_0;
            androidx.compose.runtime.ScopeUpdateScope v2_7 = v6_8;
            androidx.compose.ui.Modifier v3_5 = v8_6;
            androidx.compose.runtime.Composer v26_1 = v12_2;
        } else {
            kotlin.jvm.functions.Function0 v1_20;
            if (v1_14 == null) {
                v1_20 = v2_0;
            } else {
                v1_20 = "";
            }
            androidx.compose.runtime.ScopeUpdateScope v2_8;
            if (v5_5 == null) {
                v2_8 = v6_8;
            } else {
                v2_8 = com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivityKt$TaskPersonnelSelection$1.a;
            }
            if (v7_20 == null) {
                v3_5 = v8_6;
            } else {
                v3_5 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-751387476, p48, -1, "com.yunke.helper.ui.materialHome.newTask.TaskPersonnelSelection (NewAddWeworkGroupTaskActivity.kt:457)");
            }
            com.yunke.helper.compose.theme.AppColors v30 = com.yunke.helper.compose.theme.AppColors.a;
            com.yunke.helper.compose.theme.AppDimensions v31 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.Modifier v7_29 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v3_5, 0, 1, 0), v30.G0(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v31.Ne())), v31.Xe());
            v12_2.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v32 = androidx.compose.ui.Alignment.Companion;
            int v9_19 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v32.getTopStart(), 0, v12_2, 0);
            v12_2.startReplaceableGroup(-1323940314);
            int v13_2 = ((androidx.compose.ui.unit.Density) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v14_2 = ((androidx.compose.ui.unit.LayoutDirection) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v15_2 = ((androidx.compose.ui.platform.ViewConfiguration) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v33 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.graphics.painter.Painter v5_0 = v33.getConstructor();
            androidx.compose.ui.Modifier v7_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_29);
            if (v12_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_2.startReusableNode();
            if (!v12_2.getInserting()) {
                v12_2.useNode();
            } else {
                v12_2.createNode(v5_0);
            }
            v12_2.disableReusing();
            androidx.compose.ui.graphics.painter.Painter v5_1 = androidx.compose.runtime.Updater.constructor-impl(v12_2);
            androidx.compose.runtime.Updater.set-impl(v5_1, v9_19, v33.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v5_1, v13_2, v33.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v5_1, v14_2, v33.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v5_1, v15_2, v33.getSetViewConfiguration());
            v12_2.enableReusing();
            v7_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_2)), v12_2, Integer.valueOf(0));
            v12_2.startReplaceableGroup(2058660585);
            v12_2.startReplaceableGroup(-483455358);
            int v6_6 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.foundation.layout.Arrangement v34 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Modifier v7_2 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v34.getTop(), v32.getStart(), v12_2, 0);
            v12_2.startReplaceableGroup(-1323940314);
            int v9_3 = ((androidx.compose.ui.unit.Density) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v13_5 = ((androidx.compose.ui.unit.LayoutDirection) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v14_5 = ((androidx.compose.ui.platform.ViewConfiguration) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v15_3 = v33.getConstructor();
            int v8_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_6);
            if (v12_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_2.startReusableNode();
            if (!v12_2.getInserting()) {
                v12_2.useNode();
            } else {
                v12_2.createNode(v15_3);
            }
            v12_2.disableReusing();
            int v15_4 = androidx.compose.runtime.Updater.constructor-impl(v12_2);
            androidx.compose.runtime.Updater.set-impl(v15_4, v7_2, v33.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_4, v9_3, v33.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_4, v13_5, v33.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_4, v14_5, v33.getSetViewConfiguration());
            v12_2.enableReusing();
            v8_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_2)), v12_2, Integer.valueOf(0));
            v12_2.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v6_6, v31.cf()), v12_2, 6);
            androidx.compose.ui.Modifier v7_10 = v32.getCenterVertically();
            v12_2.startReplaceableGroup(693286680);
            androidx.compose.ui.Modifier v7_11 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v34.getStart(), v7_10, v12_2, 48);
            v12_2.startReplaceableGroup(-1323940314);
            int v10_4 = ((androidx.compose.ui.unit.Density) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v14_8 = ((androidx.compose.ui.unit.LayoutDirection) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v15_7 = ((androidx.compose.ui.platform.ViewConfiguration) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_2 = v33.getConstructor();
            int v9_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_6);
            if (v12_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_2.startReusableNode();
            if (!v12_2.getInserting()) {
                v12_2.useNode();
            } else {
                v12_2.createNode(v8_2);
            }
            v12_2.disableReusing();
            int v8_3 = androidx.compose.runtime.Updater.constructor-impl(v12_2);
            androidx.compose.runtime.Updater.set-impl(v8_3, v7_11, v33.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_3, v10_4, v33.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_3, v14_8, v33.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_3, v15_7, v33.getSetViewConfiguration());
            v12_2.enableReusing();
            v9_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_2)), v12_2, Integer.valueOf(0));
            v12_2.startReplaceableGroup(2058660585);
            androidx.compose.runtime.Composer v26_0 = v12_2;
            int v39 = -1323940314;
            int v41 = 2058660585;
            kotlin.jvm.functions.Function0 v42 = v1_20;
            androidx.compose.runtime.ScopeUpdateScope v44_1 = v2_8;
            boolean v0_1 = v6_6;
            androidx.compose.material3.TextKt.Text--4IGK_g("执行人员", 0, v30.O3(), v31.Ag(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26_0, 200070, 0, 131026);
            androidx.compose.runtime.Composer v12_1 = v26_0;
            v12_1.endReplaceableGroup();
            v12_1.endNode();
            v12_1.endReplaceableGroup();
            v12_1.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_1, v31.Se()), v12_1, 6);
            int v17_1 = v44_1;
            v2_7 = v17_1;
            kotlin.jvm.functions.Function0 v1_5 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_1, 0, 1, 0), v30.Q3(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 5)))), 0, 0, 0, v17_1, 7, 0), v31.Ve());
            v12_1.startReplaceableGroup(733328855);
            androidx.compose.ui.graphics.painter.Painter v5_14 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v32.getTopStart(), 0, v12_1, 0);
            v12_1.startReplaceableGroup(-1323940314);
            int v8_9 = ((androidx.compose.ui.unit.Density) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v9_10 = ((androidx.compose.ui.unit.LayoutDirection) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_7 = ((androidx.compose.ui.platform.ViewConfiguration) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_5 = v33.getConstructor();
            kotlin.jvm.functions.Function0 v1_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_5);
            if (v12_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_1.startReusableNode();
            if (!v12_1.getInserting()) {
                v12_1.useNode();
            } else {
                v12_1.createNode(v11_5);
            }
            v12_1.disableReusing();
            int v11_6 = androidx.compose.runtime.Updater.constructor-impl(v12_1);
            androidx.compose.runtime.Updater.set-impl(v11_6, v5_14, v33.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_6, v8_9, v33.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_6, v9_10, v33.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_6, v10_7, v33.getSetViewConfiguration());
            v12_1.enableReusing();
            v1_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_1)), v12_1, Integer.valueOf(0));
            v12_1.startReplaceableGroup(2058660585);
            kotlin.jvm.functions.Function0 v1_7 = v32.getCenterVertically();
            v12_1.startReplaceableGroup(693286680);
            kotlin.jvm.functions.Function0 v1_8 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v34.getStart(), v1_7, v12_1, 48);
            v12_1.startReplaceableGroup(-1323940314);
            androidx.compose.ui.graphics.painter.Painter v5_24 = ((androidx.compose.ui.unit.Density) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v7_24 = ((androidx.compose.ui.unit.LayoutDirection) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_14 = ((androidx.compose.ui.platform.ViewConfiguration) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v9_13 = v33.getConstructor();
            int v10_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_1);
            if (v12_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_1.startReusableNode();
            if (!v12_1.getInserting()) {
                v12_1.useNode();
            } else {
                v12_1.createNode(v9_13);
            }
            androidx.compose.ui.graphics.painter.Painter v5_26;
            v12_1.disableReusing();
            int v9_15 = androidx.compose.runtime.Updater.constructor-impl(v12_1);
            androidx.compose.runtime.Updater.set-impl(v9_15, v1_8, v33.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_15, v5_24, v33.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_15, v7_24, v33.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_15, v8_14, v33.getSetViewConfiguration());
            v12_1.enableReusing();
            v10_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_1)), v12_1, Integer.valueOf(0));
            v12_1.startReplaceableGroup(2058660585);
            if (v42.length() != 0) {
                v5_26 = v42;
            } else {
                v5_26 = "请选择";
            }
            androidx.compose.ui.Modifier v7_25;
            int v9_16 = v31.xg();
            if (v42.length() != 0) {
                v7_25 = v30.O3();
            } else {
                v7_25 = v30.J3();
            }
            int v14_13 = v0_1;
            kotlin.jvm.functions.Function0 v1_18 = v14_13;
            v26_1 = v12_1;
            androidx.compose.material3.TextKt.Text--4IGK_g(v5_26, androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v14_13, 1065353216, 0, 2, 0), v7_25, v9_16, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26_1, 3072, 0, 131056);
            androidx.compose.runtime.Composer v12_4 = v26_1;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231928, v12_4, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v1_18, v31.Ve()), 0, 0, 0, 0, v12_4, 440, 120);
            v26_1.endReplaceableGroup();
            v26_1.endNode();
            v26_1.endReplaceableGroup();
            v26_1.endReplaceableGroup();
            v26_1.endReplaceableGroup();
            v26_1.endNode();
            v26_1.endReplaceableGroup();
            v26_1.endReplaceableGroup();
            v26_1.endReplaceableGroup();
            v26_1.endNode();
            v26_1.endReplaceableGroup();
            v26_1.endReplaceableGroup();
            v26_1.endReplaceableGroup();
            v26_1.endNode();
            v26_1.endReplaceableGroup();
            v26_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v1_19 = v42;
        }
        int v6_13 = v26_1.endRestartGroup();
        if (v6_13 != 0) {
            v6_13.updateScope(new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivityKt$TaskPersonnelSelection$3(v1_19, v2_7, v3_5, p48, p49));
            return;
        } else {
            return;
        }
    }
}
