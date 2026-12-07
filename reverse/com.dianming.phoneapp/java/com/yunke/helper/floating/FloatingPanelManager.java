package com.yunke.helper.floating;
public final class FloatingPanelManager {
    public static final com.yunke.helper.floating.FloatingPanelManager a = None;
    private static final String b = "FloatingPanel";
    private static final String c = "floating_panel_anchor";
    private static android.content.Context d;
    private static final java.util.LinkedHashMap e;
    public static final int f;

    static FloatingPanelManager()
    {
        com.yunke.helper.floating.FloatingPanelManager.a = new com.yunke.helper.floating.FloatingPanelManager();
        com.yunke.helper.floating.FloatingPanelManager.e = new java.util.LinkedHashMap();
        com.yunke.helper.floating.FloatingPanelManager.f = 8;
        return;
    }

    private FloatingPanelManager()
    {
        return;
    }

    public static final synthetic java.util.LinkedHashMap a()
    {
        return com.yunke.helper.floating.FloatingPanelManager.e;
    }

    public static final void c(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "tag");
        com.yunke.helper.floating.FloatingPanelManager.a.j();
        com.petterp.floatingx.core.FxControl v1_3 = ((com.yunke.helper.floating.FloatingPanelManager$a) com.yunke.helper.floating.FloatingPanelManager.e.get(p1));
        if (v1_3 != null) {
            com.petterp.floatingx.core.FxControl v1_1 = v1_3.m();
            if (v1_1 != null) {
                v1_1.hide();
            }
        }
        return;
    }

    public static final void e(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "tag");
        com.yunke.helper.floating.FloatingPanelManager.a.j();
        com.petterp.floatingx.core.FxControl v1_3 = ((com.yunke.helper.floating.FloatingPanelManager$a) com.yunke.helper.floating.FloatingPanelManager.e.remove(p1));
        if (v1_3 != null) {
            com.petterp.floatingx.core.FxControl v1_1 = v1_3.m();
            if (v1_1 != null) {
                v1_1.cancel();
            }
        }
        return;
    }

    public static final void f(android.content.Context p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        if (com.yunke.helper.floating.FloatingPanelManager.d == null) {
            com.yunke.helper.floating.FloatingPanelManager.d = p1.getApplicationContext();
        }
        return;
    }

    private final void g(com.yunke.helper.floating.PanelDescriptor p24, android.content.Context p25)
    {
        int v5_4;
        com.yunke.helper.floating.PanelConfig v7 = p24.d();
        com.petterp.floatingx.core.internal.FxControlImpl v8_4 = p25.getResources().getDisplayMetrics().density;
        com.yunke.helper.floating.FloatingPanelOwner v9_1 = new com.yunke.helper.floating.FloatingPanelOwner();
        java.util.LinkedHashMap v1_1 = new androidx.compose.ui.platform.ComposeView(p25, 0, 0, 6, 0);
        boolean v3_7 = p24.c(v9_1);
        v9_1.c();
        com.yunke.helper.floating.PanelWindowHandle v4_2 = new com.yunke.helper.floating.PanelWindowHandle();
        v1_1.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-197557990, 1, new com.yunke.helper.floating.FloatingPanelManager$b(v4_2, p24, v3_7)));
        boolean v3_10 = v7.p();
        if (!v3_10) {
            v5_4 = new com.yunke.helper.floating.FloatingPanelManager$e(v4_2);
        } else {
            v5_4 = new com.yunke.helper.floating.FloatingPanelManager$d(v4_2, (v3_10.floatValue() * v8_4));
        }
        int v5_10;
        com.yunke.helper.floating.FloatingPanelManager$e v14 = v5_4;
        boolean v3_15 = com.petterp.floatingx.core.config.FxConfig.m.a(com.petterp.floatingx.core.config.FxContent.a.c(v1_1)).c(v7.t());
        if (!v7.q()) {
            v5_10 = com.petterp.floatingx.core.layout.FxAdsorb$None.c;
        } else {
            v5_10 = com.petterp.floatingx.core.layout.FxAdsorb$Companion.h(com.petterp.floatingx.core.layout.FxAdsorb.a, 0, v7.v(), 1, 0);
        }
        com.yunke.helper.floating.FloatingPanelManager$c v11_4;
        boolean v3_16 = v3_15.b(v5_10);
        if (!v7.o()) {
            v11_4 = com.petterp.floatingx.core.gesture.FxDrag.c;
        } else {
            v11_4 = com.petterp.floatingx.core.gesture.FxDrag.a;
        }
        int v19;
        if (v7.p() != null) {
            v19 = 0;
        } else {
            v19 = new com.yunke.helper.floating.FloatingPanelManager$f(v4_2);
        }
        int v20;
        if (v7.p() == null) {
            v20 = 0;
        } else {
            v20 = new com.yunke.helper.floating.FloatingPanelManager$g(v4_2);
        }
        int v10_0;
        boolean v3_17 = v3_16.n(new com.petterp.floatingx.core.gesture.FxGesture(0, 0, v11_4, v14, 0, 0, 0, v19, v20, 115, 0));
        if (!v7.r()) {
            v10_0 = 0;
        } else {
            v10_0 = com.petterp.floatingx.core.animation.FxAnimations.c(0, 1, 0);
        }
        int v10_2;
        boolean v3_0 = v3_17.h(v10_0);
        if (!v7.w()) {
            v10_2 = 0;
        } else {
            v10_2 = new com.petterp.floatingx.core.storage.FxSpStorage(p25, "floating_panel_anchor");
        }
        int v10_11;
        com.petterp.floatingx.core.internal.FxControlImpl v8_3 = new com.petterp.floatingx.core.internal.FxControlImpl(p24.e(), v3_0.v(v10_2).t(v7.x()).u((v7.u() ^ 1)).i(), com.petterp.floatingx.system.SystemHost.j.a(p25).c(new com.yunke.helper.floating.FloatingPanelManager$h(v7, v8_4)).d(new com.yunke.helper.floating.FloatingPanelManager$i(v7, v4_2)).a(), com.yunke.helper.floating.FloatingPanelManager$c.a);
        com.yunke.helper.floating.FloatingPanelManager$a v2_5 = v8_3.y().getView();
        androidx.lifecycle.ViewTreeLifecycleOwner.set(v2_5, v9_1);
        androidx.lifecycle.ViewTreeViewModelStoreOwner.set(v2_5, v9_1);
        androidx.savedstate.ViewTreeSavedStateRegistryOwner.set(v2_5, v9_1);
        com.yunke.helper.floating.FloatingPanelManager$a v2_8 = v8_3.y().getView();
        if (!(v2_8 instanceof com.petterp.floatingx.system.container.FxWindowContainer)) {
            v10_11 = 0;
        } else {
            v10_11 = ((com.petterp.floatingx.system.container.FxWindowContainer) v2_8);
        }
        if (v10_11 != 0) {
            v4_2.e(v10_11, v1_1, v8_3);
        }
        if (v7.u()) {
            v4_2.A(1);
        }
        com.yunke.helper.floating.FloatingPanelManager$a v2_11 = new com.yunke.helper.floating.FloatingPanelManager$a(v9_1, v1_1, v8_3, v4_2);
        v8_3.v(v2_11);
        com.yunke.helper.floating.FloatingPanelManager.e.put(p24.e(), v2_11);
        v8_3.show();
        return;
    }

    private final void j()
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
            throw new IllegalStateException("FloatingPanelManager 的 API 必须在主线程调用");
        } else {
            return;
        }
    }

    public static final void l(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "tag");
        com.yunke.helper.floating.FloatingPanelManager.a.j();
        com.petterp.floatingx.core.FxControl v1_3 = ((com.yunke.helper.floating.FloatingPanelManager$a) com.yunke.helper.floating.FloatingPanelManager.e.get(p1));
        if (v1_3 != null) {
            com.petterp.floatingx.core.FxControl v1_1 = v1_3.m();
            if (v1_1 != null) {
                v1_1.show();
            }
        }
        return;
    }

    public final void b(com.yunke.helper.floating.PanelDescriptor p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "descriptor");
        com.yunke.helper.floating.FloatingPanelManager.c(p2.e());
        return;
    }

    public final void d(com.yunke.helper.floating.PanelDescriptor p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "descriptor");
        com.yunke.helper.floating.FloatingPanelManager.e(p2.e());
        return;
    }

    public final java.util.List h()
    {
        java.util.List v0_1 = com.yunke.helper.floating.FloatingPanelManager.e.keySet();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "panels.keys");
        return kotlin.collections.CollectionsKt.toList(v0_1);
    }

    public final boolean i(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "tag");
        boolean v3_3 = ((com.yunke.helper.floating.FloatingPanelManager$a) com.yunke.helper.floating.FloatingPanelManager.e.get(p3));
        if (v3_3) {
            boolean v3_4 = v3_3.m();
            if ((v3_4) && (v3_4.isShowing() == 1)) {
                return 1;
            }
        }
        return 0;
    }

    public final void k(com.yunke.helper.floating.PanelDescriptor p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "descriptor");
        com.yunke.helper.floating.FloatingPanelManager.l(p2.e());
        return;
    }

    public final boolean m(com.yunke.helper.floating.PanelDescriptor p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "descriptor");
        this.j();
        kotlin.Result$Companion v0_1 = com.yunke.helper.floating.FloatingPanelManager.d;
        if (v0_1 == null) {
            throw new IllegalStateException("FloatingPanelManager 未 init(context)——请在 App 入口调用");
        } else {
            if (android.provider.Settings.canDrawOverlays(v0_1)) {
                kotlin.Result$Companion v1_3 = ((com.yunke.helper.floating.FloatingPanelManager$a) com.yunke.helper.floating.FloatingPanelManager.e.get(p5.e()));
                if (v1_3 == null) {
                    this.g(p5, v0_1);
                    return 1;
                } else {
                    if (p5.d().u()) {
                        v1_3.o().A(1);
                    }
                    v1_3.m().show();
                    return 1;
                }
            } else {
                p5.e();
                kotlin.Result$Companion v1_4 = v0_1.getPackageName();
                int v2_3 = new StringBuilder();
                v2_3.append("package:");
                v2_3.append(v1_4);
                com.petterp.floatingx.core.FxControl v5_8 = new android.content.Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", android.net.Uri.parse(v2_3.toString())).addFlags(268435456);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_8, "Intent(\n                …t.FLAG_ACTIVITY_NEW_TASK)");
                try {
                    v0_1.startActivity(v5_8);
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } catch (com.petterp.floatingx.core.FxControl v5_10) {
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v5_10));
                }
                return 0;
            }
        }
    }
}
