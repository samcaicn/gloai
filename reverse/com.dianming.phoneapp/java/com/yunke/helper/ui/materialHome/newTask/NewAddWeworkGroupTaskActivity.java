package com.yunke.helper.ui.materialHome.newTask;
public final class NewAddWeworkGroupTaskActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityNewAddWeworkGroupBinding a;
    private final kotlin.Lazy b;
    private java.util.ArrayList c;
    private String d;

    static NewAddWeworkGroupTaskActivity()
    {
        return;
    }

    public NewAddWeworkGroupTaskActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupViewModel), new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = com.yunke.login.l0.C().userType;
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity p0, boolean p1, String p2, kotlin.jvm.functions.Function0 p3, kotlin.jvm.functions.Function1 p4, java.util.Date p5, android.view.View p6)
    {
        com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.k0(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    private static final int L(androidx.compose.runtime.MutableState p0)
    {
        return ((Number) p0.getValue()).intValue();
    }

    private static final void M(androidx.compose.runtime.MutableState p0, int p1)
    {
        p0.setValue(Integer.valueOf(p1));
        return;
    }

    private static final int N(androidx.compose.runtime.MutableState p0)
    {
        return ((Number) p0.getValue()).intValue();
    }

    private static final void O(androidx.compose.runtime.MutableState p0, int p1)
    {
        p0.setValue(Integer.valueOf(p1));
        return;
    }

    private static final String P(androidx.compose.runtime.MutableState p0)
    {
        return ((String) p0.getValue());
    }

    private static final void Q(androidx.compose.runtime.MutableState p0, String p1)
    {
        p0.setValue(p1);
        return;
    }

    public static final synthetic int R(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.L(p0);
    }

    public static final synthetic void S(androidx.compose.runtime.MutableState p0, int p1)
    {
        com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.M(p0, p1);
        return;
    }

    public static final synthetic int T(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.N(p0);
    }

    public static final synthetic void U(androidx.compose.runtime.MutableState p0, int p1)
    {
        com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.O(p0, p1);
        return;
    }

    public static final synthetic String V(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.P(p0);
    }

    public static final synthetic void W(androidx.compose.runtime.MutableState p0, String p1)
    {
        com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.Q(p0, p1);
        return;
    }

    public static final synthetic java.util.ArrayList X(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity p0, java.util.ArrayList p1)
    {
        return p0.f0(p1);
    }

    public static final synthetic java.util.ArrayList Y(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity p0)
    {
        return p0.c;
    }

    public static final synthetic String Z(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupViewModel a0(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity p0)
    {
        return p0.g0();
    }

    public static final synthetic void b0(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity p0, java.util.ArrayList p1)
    {
        p0.c = p1;
        return;
    }

    public static final synthetic void c0(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity p0, kotlin.jvm.functions.Function1 p1)
    {
        p0.h0(p1);
        return;
    }

    public static final synthetic void d0(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity p0, boolean p1, String p2, String p3, String p4, kotlin.jvm.functions.Function1 p5, kotlin.jvm.functions.Function0 p6, kotlin.jvm.functions.Function0 p7)
    {
        p0.i0(p1, p2, p3, p4, p5, p6, p7);
        return;
    }

    private final String e0(java.util.Date p4)
    {
        String v4_1 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(p4);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "format.format(date)");
        return v4_1;
    }

    private final java.util.ArrayList f0(java.util.ArrayList p5)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            boolean v1_0 = ((com.yunke.common.net.entity.WxzTreeEntity) v5_1.next());
            com.yunke.common.net.request.DoMansElementBody v2_1 = new com.yunke.common.net.request.DoMansElementBody();
            v2_1.setId(v1_0.getId());
            v2_1.setPid(v1_0.getPid());
            v2_1.setName(v1_0.getName());
            v2_1.setDept(v1_0.isDept());
            v0_1.add(v2_1);
        }
        return v0_1;
    }

    private final com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupViewModel g0()
    {
        return ((com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupViewModel) this.b.getValue());
    }

    private final void h0(kotlin.jvm.functions.Function1 p4)
    {
        android.content.Intent v0_1 = new android.content.Intent(this, com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity);
        v0_1.putExtra("showUser", 1);
        String v1_5 = this.c;
        if ((v1_5 != null) && (!v1_5.isEmpty())) {
            v0_1.putExtra("data", com.yunke.util.GsonUtils.a.d(this.c));
        }
        String v1_3 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
        if (v1_3 != null) {
            v1_3.c(v0_1, 0, new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$showTaskPeople$$inlined$forActivityResult$default$1(this, p4));
            return;
        } else {
            return;
        }
    }

    private final void i0(boolean p9, String p10, String p11, String p12, kotlin.jvm.functions.Function1 p13, kotlin.jvm.functions.Function0 p14, kotlin.jvm.functions.Function0 p15)
    {
        p12 = java.util.Calendar.getInstance();
        p14 = java.util.Calendar.getInstance();
        java.util.Calendar v0 = java.util.Calendar.getInstance();
        p14.set(2030, 0, 1);
        try {
            if (p9 == null) {
                if (android.text.TextUtils.isEmpty(p10)) {
                    if (!android.text.TextUtils.isEmpty(p11)) {
                        java.util.Date v10_4 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).parse(p11);
                        if (v10_4 != null) {
                            v0.setTime(v10_4);
                            p12.setTime(v10_4);
                        }
                    }
                } else {
                    java.util.Date v10_5 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).parse(p10);
                    if (v10_5 != null) {
                        v0.setTime(v10_5);
                    }
                }
            } else {
                if (!android.text.TextUtils.isEmpty(p10)) {
                    java.util.Date v10_6 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).parse(p10);
                    if (v10_6 != null) {
                        v0.setTime(v10_6);
                    }
                }
            }
        } catch (Exception) {
        }
        if (p9 != null) {
            p12.set(p12.get(1), p12.get(2), p12.get(5));
        }
        com.bigkoo.pickerview.view.b v9_1;
        java.util.Date v10_9 = new boolean[6];
        v10_9 = {0, 0, 1, 1, 1, 1};
        m.b v1_5 = new m.b(this, new com.yunke.helper.ui.materialHome.newTask.d(this, p9, p11, p15, p13));
        if (p9 == null) {
            v9_1 = "任务结束时间";
        } else {
            v9_1 = "任务开始时间";
        }
        v1_5.G(v9_1).E(-16777216).x(this.getResources().getColor(2131099999)).h(this.getResources().getColor(2131100620)).H(v10_9).k(v0).v(p12, p14).b().x();
        return;
    }

    static synthetic void j0(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity p9, boolean p10, String p11, String p12, String p13, kotlin.jvm.functions.Function1 p14, kotlin.jvm.functions.Function0 p15, kotlin.jvm.functions.Function0 p16, int p17, Object p18)
    {
        kotlin.jvm.functions.Function0 v8;
        if ((p17 & 64) == 0) {
            v8 = p16;
        } else {
            v8 = 0;
        }
        p9.i0(p10, p11, p12, p13, p14, p15, v8);
        return;
    }

    private static final void k0(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity p0, boolean p1, String p2, kotlin.jvm.functions.Function0 p3, kotlin.jvm.functions.Function1 p4, java.util.Date p5, android.view.View p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$startTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$onTimeSelected");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p5, "date");
        String v0_2 = p0.e0(p5);
        if (!android.text.TextUtils.isEmpty(v0_2)) {
            if ((p1 != 0) || ((android.text.TextUtils.isEmpty(p2)) || (v0_2.compareTo(p2) > 0))) {
                p4.invoke(v0_2);
            } else {
                com.yunke.helper.util.f.a("结束时间必须晚于开始时间");
                if (p3 != null) {
                    p3.invoke();
                    return;
                }
            }
        }
        return;
    }

    public final void K(androidx.compose.runtime.Composer p19, int p20)
    {
        androidx.compose.runtime.Composer v12 = p19.startRestartGroup(770564297);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(770564297, p20, -1, "com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.ComposeInputSection (NewAddWeworkGroupTaskActivity.kt:105)");
        }
        com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$ComposeInputSection$3 v4_1 = androidx.compose.foundation.lazy.LazyListStateKt.rememberLazyListState(0, 0, v12, 0, 3);
        v12.startReplaceableGroup(-492369756);
        androidx.compose.foundation.layout.PaddingValues v5_1 = v12.rememberedValue();
        int v6_5 = androidx.compose.runtime.Composer.Companion;
        if (v5_1 == v6_5.getEmpty()) {
            v5_1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Integer.valueOf(0), 0, 2, 0);
            v12.updateRememberedValue(v5_1);
        }
        v12.endReplaceableGroup();
        androidx.compose.foundation.layout.PaddingValues v5_3 = ((androidx.compose.runtime.MutableState) v5_1);
        v12.startReplaceableGroup(-492369756);
        int v7_2 = v12.rememberedValue();
        if (v7_2 == v6_5.getEmpty()) {
            v7_2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Integer.valueOf(0), 0, 2, 0);
            v12.updateRememberedValue(v7_2);
        }
        v12.endReplaceableGroup();
        int v7_4 = ((androidx.compose.runtime.MutableState) v7_2);
        v12.startReplaceableGroup(-492369756);
        androidx.compose.runtime.ScopeUpdateScope v2_7 = v12.rememberedValue();
        if (v2_7 == v6_5.getEmpty()) {
            v2_7 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("", 0, 2, 0);
            v12.updateRememberedValue(v2_7);
        }
        v12.endReplaceableGroup();
        androidx.compose.runtime.ScopeUpdateScope v2_9 = ((androidx.compose.runtime.MutableState) v2_7);
        int v6_7 = androidx.compose.ui.Modifier.Companion;
        int v10_2 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v6_7, 0, 1, 0);
        v12.startReplaceableGroup(733328855);
        com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$ComposeInputSection$1$1 v11_5 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v12, 0);
        v12.startReplaceableGroup(-1323940314);
        int v13_4 = ((androidx.compose.ui.unit.Density) v12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        int v14_3 = ((androidx.compose.ui.unit.LayoutDirection) v12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$ComposeInputSection$4 v3_16 = ((androidx.compose.ui.platform.ViewConfiguration) v12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.runtime.MutableState v16_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
        androidx.compose.runtime.MutableState v8_8 = v16_1.getConstructor();
        int v10_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v10_2);
        if (v12.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v12.startReusableNode();
        if (!v12.getInserting()) {
            v12.useNode();
        } else {
            v12.createNode(v8_8);
        }
        v12.disableReusing();
        androidx.compose.runtime.MutableState v8_0 = androidx.compose.runtime.Updater.constructor-impl(v12);
        androidx.compose.runtime.Updater.set-impl(v8_0, v11_5, v16_1.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v8_0, v13_4, v16_1.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v8_0, v14_3, v16_1.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v8_0, v3_16, v16_1.getSetViewConfiguration());
        v12.enableReusing();
        v10_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12)), v12, Integer.valueOf(0));
        v12.startReplaceableGroup(2058660585);
        androidx.compose.runtime.ScopeUpdateScope v2_1 = v5_3;
        androidx.compose.runtime.MutableState v16_0 = v7_4;
        androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v6_7, 0, 1, 0), v4_1, androidx.compose.foundation.layout.PaddingKt.PaddingValues-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 15))), 0, 0, 0, 0, 0, new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$ComposeInputSection$1$1(this, v2_9, v5_3, v7_4), v12, 390, 248);
        v12.endReplaceableGroup();
        v12.endNode();
        v12.endReplaceableGroup();
        v12.endReplaceableGroup();
        androidx.compose.runtime.EffectsKt.LaunchedEffect(Integer.valueOf(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.L(v2_1)), new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$ComposeInputSection$2(this, v2_1, 0), v12, 64);
        androidx.compose.runtime.EffectsKt.LaunchedEffect(Integer.valueOf(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.N(v16_0)), new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$ComposeInputSection$3(this, v16_0, 0), v12, 64);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v2_5 = v12.endRestartGroup();
        if (v2_5 != null) {
            v2_5.updateScope(new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$ComposeInputSection$4(this, p20));
            return;
        } else {
            return;
        }
    }

    protected void initView()
    {
        this.c = new java.util.ArrayList();
        com.yunke.helper.utils.MutableLiveDataStatus v0_6 = this.a;
        com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$initView$3 v1_0 = 0;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.titleBar.D(new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$initView$1(this));
        com.yunke.helper.utils.MutableLiveDataStatus v0_2 = this.a;
        if (v0_2 != null) {
            v1_0 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.composeInputView.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(1277367561, 1, new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$initView$2(this)));
        this.g0().getAddGrowType().observe(this, new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivityKt$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$initView$3(this)));
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_5 = this.getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "window.decorView");
        v0_5.setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        int v0_2 = com.yunke.helper.ui.databinding.ActivityNewAddWeworkGroupBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…WeworkGroupTaskActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
