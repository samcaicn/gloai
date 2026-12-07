package com.yunke.helper.compose.components.pullrefresh;
public final class PullToRefreshKt {

    private static final void CircularArrowIndicator-3IgeMak(float p8, long p9, androidx.compose.ui.Modifier p11, androidx.compose.runtime.Composer p12, int p13, int p14)
    {
        com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt$b v1_1;
        androidx.compose.runtime.Composer v12_1 = p12.startRestartGroup(-1135647551);
        if ((p14 & 1) == 0) {
            if ((p13 & 14) != 0) {
                v1_1 = p13;
            } else {
                com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt$b v1_0;
                if (!v12_1.changed(p8)) {
                    v1_0 = 2;
                } else {
                    v1_0 = 4;
                }
                v1_1 = (v1_0 | p13);
            }
        } else {
            v1_1 = (p13 | 6);
        }
        if ((p14 & 2) == 0) {
            if ((p13 & 112) == 0) {
                kotlin.jvm.functions.Function1 v2_3;
                if (!v12_1.changed(p9)) {
                    v2_3 = 16;
                } else {
                    v2_3 = 32;
                }
                v1_1 |= v2_3;
            }
        } else {
            v1_1 |= 48;
        }
        kotlin.jvm.functions.Function1 v2_4 = (p14 & 4);
        if (v2_4 == null) {
            if ((p13 & 896) == 0) {
                long v3_2;
                if (!v12_1.changed(p11)) {
                    v3_2 = 128;
                } else {
                    v3_2 = 256;
                }
                v1_1 |= v3_2;
            }
        } else {
            v1_1 |= 384;
        }
        if (((v1_1 & 731) == 146) && (v12_1.getSkipping())) {
            v12_1.skipToGroupEnd();
        } else {
            if (v2_4 != null) {
                p11 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1135647551, v1_1, -1, "com.yunke.helper.compose.components.pullrefresh.CircularArrowIndicator (PullToRefresh.kt:303)");
            }
            boolean v0_1 = androidx.compose.ui.graphics.Color.box-impl(p9);
            kotlin.jvm.functions.Function1 v2_7 = Float.valueOf(p8);
            v12_1.startReplaceableGroup(511388516);
            boolean v0_3 = (v12_1.changed(v0_1) | v12_1.changed(v2_7));
            kotlin.jvm.functions.Function1 v2_9 = v12_1.rememberedValue();
            if ((v0_3) || (v2_9 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v2_9 = new com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt$a(p9, p8);
                v12_1.updateRememberedValue(v2_9);
            }
            v12_1.endReplaceableGroup();
            androidx.compose.foundation.CanvasKt.Canvas(p11, ((kotlin.jvm.functions.Function1) v2_9), v12_1, ((v1_1 >> 6) & 14));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v11_1 = v12_1.endRestartGroup();
        if (v11_1 != null) {
            v11_1.updateScope(new com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt$b(p8, p9, p11, p13, p14));
            return;
        } else {
            return;
        }
    }

    public static final void PullRefreshIndicator-jB83MbM(boolean p19, com.yunke.helper.compose.components.pullrefresh.PullRefreshState p20, androidx.compose.ui.Modifier p21, long p22, long p24, boolean p26, androidx.compose.runtime.Composer p27, int p28, int p29)
    {
        long v3_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "state");
        androidx.compose.runtime.ScopeUpdateScope v11_2 = p27.startRestartGroup(50615545);
        if ((p29 & 1) == 0) {
            if ((p28 & 14) != 0) {
                v3_0 = p28;
            } else {
                long v3_5;
                if (!v11_2.changed(p19)) {
                    v3_5 = 2;
                } else {
                    v3_5 = 4;
                }
                v3_0 = (v3_5 | p28);
            }
        } else {
            v3_0 = (p28 | 6);
        }
        if ((p29 & 2) == 0) {
            if ((p28 & 112) == 0) {
                long v5_6;
                if (!v11_2.changed(p20)) {
                    v5_6 = 16;
                } else {
                    v5_6 = 32;
                }
                v3_0 |= v5_6;
            }
        } else {
            v3_0 |= 48;
        }
        boolean v6_0;
        long v5_7 = (p29 & 4);
        if (v5_7 == 0) {
            if ((p28 & 896) != 0) {
                v6_0 = p21;
            } else {
                int v7_4;
                v6_0 = p21;
                if (!v11_2.changed(p21)) {
                    v7_4 = 128;
                } else {
                    v7_4 = 256;
                }
                v3_0 |= v7_4;
            }
        } else {
            v3_0 |= 384;
        }
        int v7_0;
        if ((p28 & 7168) != 0) {
            v7_0 = p22;
        } else {
            androidx.compose.runtime.internal.ComposableLambda v10_5;
            if ((p29 & 8) != 0) {
                v7_0 = p22;
                v10_5 = 1024;
            } else {
                v7_0 = p22;
                if (!v11_2.changed(p22)) {
                } else {
                    v10_5 = 2048;
                }
            }
            v3_0 |= v10_5;
        }
        int v12_0;
        if ((57344 & p28) != 0) {
            v12_0 = p24;
        } else {
            androidx.compose.runtime.internal.ComposableLambda v10_10;
            v12_0 = p24;
            if (((p29 & 16) != 0) || (!v11_2.changed(p24))) {
                v10_10 = 8192;
            } else {
                v10_10 = 16384;
            }
            v3_0 |= v10_10;
        }
        long v14_3;
        androidx.compose.runtime.internal.ComposableLambda v10_11 = (p29 & 32);
        if (v10_11 == null) {
            if ((458752 & p28) != 0) {
                v14_3 = p26;
            } else {
                boolean v15_4;
                v14_3 = p26;
                if (!v11_2.changed(p26)) {
                    v15_4 = 65536;
                } else {
                    v15_4 = 131072;
                }
                v3_0 |= v15_4;
            }
        } else {
            v3_0 |= 196608;
        }
        if (((374491 & v3_0) == 74898) && (v11_2.getSkipping())) {
            v11_2.skipToGroupEnd();
            long v3_7 = v6_0;
            long v4_13 = v7_0;
            boolean v6_4 = v12_0;
            int v8_9 = v14_3;
            androidx.compose.runtime.ScopeUpdateScope v11_0 = v11_2.endRestartGroup();
            if (v11_0 != null) {
                v11_0.updateScope(new com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt$f(p19, p20, v3_7, v4_13, v6_4, v8_9, p28, p29));
                return;
            }
        } else {
            long v4_12;
            long v3_2;
            boolean v6_1;
            int v8_0;
            androidx.compose.runtime.internal.ComposableLambda v10_0;
            v11_2.startDefaults();
            if (((p28 & 1) != 0) && (!v11_2.getDefaultsInvalid())) {
                v11_2.skipToGroupEnd();
                if ((p29 & 8) != 0) {
                    v3_0 &= -7169;
                }
                if ((p29 & 16) == 0) {
                    v10_0 = v3_0;
                    v3_2 = v6_0;
                    v4_12 = v7_0;
                    v6_1 = v12_0;
                    v8_0 = v14_3;
                } else {
                    v3_0 &= -57345;
                }
            } else {
                if (v5_7 != 0) {
                    v6_0 = androidx.compose.ui.Modifier.Companion;
                }
                if ((p29 & 8) != 0) {
                    v3_0 &= -7169;
                    v7_0 = androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(v11_2, androidx.compose.material3.MaterialTheme.$stable).getSurface-0d7_KjU();
                }
                if ((p29 & 16) != 0) {
                    v3_0 &= -57345;
                    v12_0 = androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(v11_2, androidx.compose.material3.MaterialTheme.$stable).getPrimary-0d7_KjU();
                }
                if (v10_11 == null) {
                } else {
                    v10_0 = v3_0;
                    v3_2 = v6_0;
                    v4_12 = v7_0;
                    v6_1 = v12_0;
                    v8_0 = 0;
                }
            }
            v11_2.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(50615545, v10_0, -1, "com.yunke.helper.compose.components.pullrefresh.PullRefreshIndicator (PullToRefresh.kt:249)");
            }
            if ((p19) || (p20.q() > 0)) {
                long v14_0 = v3_2;
                long v3_4 = v8_0;
                int v8_3 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 40));
                int v9_2 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 18));
                int v12_5 = androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v14_0, v8_3);
                int v0_2 = new Object[] {Boolean.valueOf(p19), p20, androidx.compose.ui.unit.Dp.box-impl(v8_3), Boolean.valueOf(v3_4)});
                v11_2.startReplaceableGroup(-568225417);
                boolean v15_1 = 0;
                int v17 = 0;
                while (v15_1 < 4) {
                    v17 |= v11_2.changed(v0_2[v15_1]);
                    v15_1++;
                }
                int v0_3 = v11_2.rememberedValue();
                if ((v17 != 0) || (v0_3 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v0_3 = new com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt$d(p19, p20, v8_3, v3_4);
                    v11_2.updateRememberedValue(v0_3);
                }
                int v8_6;
                v11_2.endReplaceableGroup();
                int v0_6 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(v12_5, ((kotlin.jvm.functions.Function1) v0_3));
                androidx.compose.foundation.shape.RoundedCornerShape v2_1 = androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape();
                if ((!p19) && (p20.q() <= 0)) {
                    v8_6 = 0;
                } else {
                    v8_6 = 6;
                }
                boolean v24_1 = v6_1;
                int v26_1 = v10_0;
                boolean v15_2 = v24_1;
                long v3_6 = v4_12;
                int v0_7 = v3_4;
                androidx.compose.material3.SurfaceKt.Surface-T9BRK9s(v0_6, v2_1, v3_6, 0, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) v8_6)), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v11_2, -1612595052, 1, new com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt$e(p19, v9_2, v24_1, v26_1, p20)), v11_2, (((v26_1 >> 3) & 896) | 12582912), 88);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                v8_9 = v0_7;
                v4_13 = v3_6;
                v3_7 = v14_0;
                v6_4 = v15_2;
            } else {
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                androidx.compose.runtime.ScopeUpdateScope v11_1 = v11_2.endRestartGroup();
                if (v11_1 != null) {
                    v11_1.updateScope(new com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt$c(p19, p20, v3_2, v4_12, v6_1, v8_0, p28, p29));
                    return;
                }
            }
        }
        return;
    }

    public static final synthetic void access$CircularArrowIndicator-3IgeMak(float p0, long p1, androidx.compose.ui.Modifier p3, androidx.compose.runtime.Composer p4, int p5, int p6)
    {
        com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt.CircularArrowIndicator-3IgeMak(p0, p1, p3, p4, p5, p6);
        return;
    }

    public static final androidx.compose.ui.Modifier pullRefresh(androidx.compose.ui.Modifier p2, com.yunke.helper.compose.components.pullrefresh.PullRefreshState p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "state");
        return androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt.nestedScroll$default(p2, p3.n(), 0, 2, 0);
    }

    public static final com.yunke.helper.compose.components.pullrefresh.PullRefreshState rememberPullRefreshState-UuyPYSY(boolean p2, kotlin.jvm.functions.Function0 p3, float p4, float p5, androidx.compose.runtime.Composer p6, int p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onRefresh");
        p6.startReplaceableGroup(-129225285);
        if ((p8 & 4) != 0) {
            p4 = com.yunke.helper.compose.components.pullrefresh.PullRefreshDefaults.a.a();
        }
        if ((p8 & 8) != 0) {
            p5 = com.yunke.helper.compose.components.pullrefresh.PullRefreshDefaults.a.b();
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-129225285, p7, -1, "com.yunke.helper.compose.components.pullrefresh.rememberPullRefreshState (PullToRefresh.kt:56)");
        }
        kotlin.jvm.functions.Function2 v8_7 = ((androidx.compose.ui.unit.Density) p6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        Object v4_1 = v8_7.toPx-0680j_4(p4);
        int v5_3 = v8_7.toPx-0680j_4(p5);
        kotlin.jvm.functions.Function2 v8_8 = Float.valueOf(v4_1);
        com.yunke.helper.compose.components.pullrefresh.PullRefreshState v0_2 = Float.valueOf(v5_3);
        p6.startReplaceableGroup(511388516);
        kotlin.jvm.functions.Function2 v8_10 = (p6.changed(v8_8) | p6.changed(v0_2));
        com.yunke.helper.compose.components.pullrefresh.PullRefreshState v0_4 = p6.rememberedValue();
        if ((v8_10 != null) || (v0_4 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
            v0_4 = new com.yunke.helper.compose.components.pullrefresh.PullRefreshState(v4_1, v5_3);
            p6.updateRememberedValue(v0_4);
        }
        p6.endReplaceableGroup();
        com.yunke.helper.compose.components.pullrefresh.PullRefreshState v0_6 = ((com.yunke.helper.compose.components.pullrefresh.PullRefreshState) v0_4);
        androidx.compose.runtime.State v3_1 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(p3, p6, ((p7 >> 3) & 14));
        boolean v2_5 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(Boolean.valueOf(p2), p6, (p7 & 14));
        p6.startReplaceableGroup(773894976);
        p6.startReplaceableGroup(-492369756);
        Object v4_8 = p6.rememberedValue();
        int v5_4 = androidx.compose.runtime.Composer.Companion;
        if (v4_8 == v5_4.getEmpty()) {
            int v7_3 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, p6));
            p6.updateRememberedValue(v7_3);
            v4_8 = v7_3;
        }
        p6.endReplaceableGroup();
        Object v4_12 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) v4_8).getCoroutineScope();
        p6.endReplaceableGroup();
        v0_6.C(v2_5);
        v0_6.w(v4_12);
        Object v4_13 = v2_5.getValue();
        p6.startReplaceableGroup(511388516);
        int v7_5 = (p6.changed(v0_6) | p6.changed(v2_5));
        kotlin.jvm.functions.Function2 v8_1 = p6.rememberedValue();
        if ((v7_5 != 0) || (v8_1 == v5_4.getEmpty())) {
            v8_1 = new com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt$g(v0_6, v2_5, 0);
            p6.updateRememberedValue(v8_1);
        }
        p6.endReplaceableGroup();
        androidx.compose.runtime.EffectsKt.LaunchedEffect(v4_13, ((kotlin.jvm.functions.Function2) v8_1), p6, 64);
        v0_6.x(com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt.rememberPullRefreshState_UuyPYSY$lambda$3(v3_1));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        p6.endReplaceableGroup();
        return v0_6;
    }

    private static final kotlin.jvm.functions.Function0 rememberPullRefreshState_UuyPYSY$lambda$3(androidx.compose.runtime.State p0)
    {
        return ((kotlin.jvm.functions.Function0) p0.getValue());
    }
}
