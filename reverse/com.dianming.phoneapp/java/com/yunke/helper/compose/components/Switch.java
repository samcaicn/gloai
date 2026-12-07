package com.yunke.helper.compose.components;
public final class Switch {
    public static final com.yunke.helper.compose.components.Switch a;
    public static final int b;

    static Switch()
    {
        com.yunke.helper.compose.components.Switch.a = new com.yunke.helper.compose.components.Switch();
        return;
    }

    private Switch()
    {
        return;
    }

    private static final float b(androidx.compose.runtime.State p0)
    {
        return ((Number) p0.getValue()).floatValue();
    }

    private static final float c(androidx.compose.runtime.State p0)
    {
        return ((androidx.compose.ui.unit.Dp) p0.getValue()).unbox-impl();
    }

    public final void a(boolean p31, kotlin.jvm.functions.Function1 p32, androidx.compose.ui.Modifier p33, boolean p34, com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle p35, androidx.compose.runtime.Composer p36, int p37, int p38)
    {
        com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle v1_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "onCheckedChange");
        androidx.compose.runtime.Composer v12_2 = p36.startRestartGroup(-2074613296);
        if ((p38 & 1) == 0) {
            if ((p37 & 14) != 0) {
                v1_3 = p37;
            } else {
                com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle v1_5;
                if (!v12_2.changed(p31)) {
                    v1_5 = 2;
                } else {
                    v1_5 = 4;
                }
                v1_3 = (v1_5 | p37);
            }
        } else {
            v1_3 = (p37 | 6);
        }
        if ((p38 & 2) == 0) {
            if ((p37 & 112) == 0) {
                int v5_4;
                if (!v12_2.changedInstance(p32)) {
                    v5_4 = 16;
                } else {
                    v5_4 = 32;
                }
                v1_3 |= v5_4;
            }
        } else {
            v1_3 |= 48;
        }
        com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle v6_13;
        int v5_5 = (p38 & 4);
        if (v5_5 == 0) {
            if ((p37 & 896) != 0) {
                v6_13 = p33;
            } else {
                int v8_12;
                v6_13 = p33;
                if (!v12_2.changed(p33)) {
                    v8_12 = 128;
                } else {
                    v8_12 = 256;
                }
                v1_3 |= v8_12;
            }
        } else {
            v1_3 |= 384;
        }
        kotlin.jvm.functions.Function3 v9_0;
        int v8_13 = (p38 & 8);
        if (v8_13 == 0) {
            if ((p37 & 7168) != 0) {
                v9_0 = p34;
            } else {
                androidx.compose.ui.unit.Density v10_24;
                v9_0 = p34;
                if (!v12_2.changed(p34)) {
                    v10_24 = 1024;
                } else {
                    v10_24 = 2048;
                }
                v1_3 |= v10_24;
            }
        } else {
            v1_3 |= 3072;
        }
        androidx.compose.ui.unit.Density v10_27;
        if ((57344 & p37) != 0) {
            v10_27 = p35;
        } else {
            float v11_9;
            if ((p38 & 16) != 0) {
                v10_27 = p35;
                v11_9 = 8192;
            } else {
                v10_27 = p35;
                if (!v12_2.changed(p35)) {
                } else {
                    v11_9 = 16384;
                }
            }
            v1_3 |= v11_9;
        }
        if (((46811 & v1_3) == 9362) && (v12_2.getSkipping())) {
            v12_2.skipToGroupEnd();
            com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle v4_8 = v6_13;
            int v5_6 = v9_0;
            com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle v6_12 = v10_27;
        } else {
            com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle v1_0;
            com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle v6_2;
            int v5_0;
            int v16_0;
            v12_2.startDefaults();
            if (((p37 & 1) != 0) && (!v12_2.getDefaultsInvalid())) {
                v12_2.skipToGroupEnd();
                if ((p38 & 16) != 0) {
                    v1_3 &= -57345;
                }
                v5_0 = v6_13;
                v16_0 = v9_0;
                v6_2 = v1_3;
                v1_0 = v10_27;
            } else {
                if (v5_5 == 0) {
                    v5_0 = v6_13;
                } else {
                    v5_0 = androidx.compose.ui.Modifier.Companion;
                }
                if (v8_13 != 0) {
                    v9_0 = 1;
                }
                if ((p38 & 16) == 0) {
                    v6_2 = v1_3;
                    v16_0 = v9_0;
                } else {
                    v6_2 = (v1_3 & -57345);
                    v16_0 = v9_0;
                    v1_0 = new com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
                }
            }
            v12_2.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2074613296, v6_2, -1, "com.yunke.helper.compose.components.Switch.MiniSwitch (Switch.kt:26)");
            }
            int v8_2;
            if (!p31) {
                v8_2 = 0;
            } else {
                v8_2 = 1065353216;
            }
            int v8_5;
            int v13_1 = v12_2;
            androidx.compose.ui.node.ComposeUiNode$Companion v15_2 = androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(v8_2, androidx.compose.animation.core.AnimationSpecKt.tween$default(v1_0.k(), 0, 0, 6, 0), 0, 0, 0, v13_1, 0, 28);
            if (!p31) {
                v8_5 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 4609434218613702656));
            } else {
                v8_5 = androidx.compose.ui.unit.Dp.constructor-impl((androidx.compose.ui.unit.Dp.constructor-impl((v1_0.q() - androidx.compose.ui.unit.Dp.constructor-impl((v1_0.n() * ((float) 2))))) - androidx.compose.ui.unit.Dp.constructor-impl(((float) 4609434218613702656))));
            }
            v12_2 = v13_1;
            int v8_8 = androidx.compose.animation.core.AnimateAsStateKt.animateDpAsState-AjpBEmI(v8_5, androidx.compose.animation.core.AnimationSpecKt.tween$default(v1_0.k(), 0, 0, 6, 0), 0, 0, v12_2, 0, 12);
            int v13_4 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v5_0, v1_0.q(), v1_0.o()), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl((v1_0.o() / ((float) 2))))), androidx.compose.ui.graphics.ColorKt.lerp-jxsXWHM(v1_0.r(), v1_0.p(), com.yunke.helper.compose.components.Switch.b(v15_2)), 0, 2, 0);
            kotlin.jvm.functions.Function3 v9_10 = androidx.compose.ui.semantics.Role.Companion.getSwitch-o7Vup1c();
            androidx.compose.ui.platform.ViewConfiguration v14_4 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
            androidx.compose.ui.Modifier v18_2 = androidx.compose.ui.semantics.Role.box-impl(v9_10);
            kotlin.jvm.functions.Function3 v9_11 = Boolean.valueOf(p31);
            v12_2.startReplaceableGroup(511388516);
            kotlin.jvm.functions.Function3 v9_13 = (v12_2.changed(v9_11) | v12_2.changed(p32));
            androidx.compose.ui.unit.Density v10_15 = v12_2.rememberedValue();
            if ((v9_13 != null) || (v10_15 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v10_15 = new com.yunke.helper.compose.components.Switch$a(p32, p31);
                v12_2.updateRememberedValue(v10_15);
            }
            v12_2.endReplaceableGroup();
            kotlin.jvm.functions.Function3 v9_16 = androidx.compose.foundation.ClickableKt.clickable-O2vRcR0$default(v13_4, v14_4, 0, v16_0, 0, v18_2, ((kotlin.jvm.functions.Function0) v10_15), 8, 0);
            androidx.compose.ui.unit.Density v10_18 = androidx.compose.ui.Alignment.Companion.getCenterStart();
            v12_2.startReplaceableGroup(733328855);
            boolean v0_3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v10_18, 0, v12_2, 6);
            v12_2.startReplaceableGroup(-1323940314);
            androidx.compose.ui.unit.Density v10_22 = ((androidx.compose.ui.unit.Density) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v13_8 = ((androidx.compose.ui.unit.LayoutDirection) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v14_7 = ((androidx.compose.ui.platform.ViewConfiguration) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v15_4 = androidx.compose.ui.node.ComposeUiNode.Companion;
            com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle v6_7 = v15_4.getConstructor();
            kotlin.jvm.functions.Function3 v9_17 = androidx.compose.ui.layout.LayoutKt.materializerOf(v9_16);
            if (v12_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_2.startReusableNode();
            if (!v12_2.getInserting()) {
                v12_2.useNode();
            } else {
                v12_2.createNode(v6_7);
            }
            v12_2.disableReusing();
            com.yunke.helper.compose.theme.ViewStyles$MiniSwitchStyle v6_8 = androidx.compose.runtime.Updater.constructor-impl(v12_2);
            androidx.compose.runtime.Updater.set-impl(v6_8, v0_3, v15_4.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_8, v10_22, v15_4.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_8, v13_8, v15_4.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_8, v14_7, v15_4.getSetViewConfiguration());
            v12_2.enableReusing();
            v9_17.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_2)), v12_2, Integer.valueOf(0));
            v12_2.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.OffsetKt.offset-VpY3zN4$default(androidx.compose.ui.Modifier.Companion, com.yunke.helper.compose.components.Switch.c(v8_8), 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl((v1_0.n() * ((float) 2)))), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()), v1_0.m(), 0, 2, 0), v12_2, 0);
            v12_2.endReplaceableGroup();
            v12_2.endNode();
            v12_2.endReplaceableGroup();
            v12_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v6_12 = v1_0;
            v4_8 = v5_0;
            v5_6 = v16_0;
        }
        kotlin.jvm.functions.Function3 v9_18 = v12_2.endRestartGroup();
        if (v9_18 != null) {
            v9_18.updateScope(new com.yunke.helper.compose.components.Switch$b(this, p31, p32, v4_8, v5_6, v6_12, p37, p38));
            return;
        } else {
            return;
        }
    }
}
