package com.yunke.helper.appwidget.glance.gallery;
public final class WidgetGalleryActivity extends com.yunke.helper.ui.base.BaseActivity {
    public static final int $stable = 0;
    public static final com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$Companion Companion = None;
    private static final int STEP_HIGHLIGHT = 4279662591;
    private com.yunke.helper.ui.databinding.ActivityWidgetGalleryBinding binding;
    private final java.util.List modules;

    static WidgetGalleryActivity()
    {
        com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity.Companion = new com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$Companion(0);
        com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity.$stable = 8;
        return;
    }

    public WidgetGalleryActivity()
    {
        this.modules = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$Module[] {new com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$Module("今日概况", "桌面速览今天该干什么？"), new com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$Module("今日推荐", "一键转发今日营销素材"), new com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$Module("今日待办", "快速完成今日待办任务"), new com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$Module("快捷工作", "快捷工具一键操作"), new com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$Module("AI托管", "桌面小组件快捷操作")}));
        return;
    }

    public static synthetic void J(com.google.android.material.bottomsheet.BottomSheetDialog p0, com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity p1, android.view.View p2)
    {
        com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity.showTutorialDialog$lambda$6(p0, p1, p2);
        return;
    }

    public static synthetic void K(android.widget.TextView p0, String p1)
    {
        com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity.bindGradientTagline$lambda$2(p0, p1);
        return;
    }

    public static synthetic void L(com.google.android.material.bottomsheet.BottomSheetDialog p0, android.view.View p1)
    {
        com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity.showTutorialDialog$lambda$5(p0, p1);
        return;
    }

    public static synthetic void M(com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity p0, int p1, android.view.View p2)
    {
        com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity.onCreate$lambda$1$lambda$0(p0, p1, p2);
        return;
    }

    private final void bindGradientTagline(android.widget.TextView p2, String p3)
    {
        p2.setText(p3);
        p2.post(new com.yunke.helper.appwidget.glance.gallery.d(p2, p3));
        return;
    }

    private static final void bindGradientTagline$lambda$2(android.widget.TextView p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "$view");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "$text");
        p9.getPaint().setShader(new android.graphics.LinearGradient(0, 0, kotlin.ranges.RangesKt.coerceAtLeast(p9.getPaint().measureText(p10), 1065353216), 0, -15304705, -7056641, android.graphics.Shader$TileMode.CLAMP));
        p9.invalidate();
        return;
    }

    private static final void onCreate$lambda$1$lambda$0(com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity p0, int p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.showTutorialDialog(((com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$Module) p0.modules.get(p1)).getName());
        return;
    }

    private final void setupImmersiveStatusBar()
    {
        this.getWindow().clearFlags(67108864);
        this.getWindow().getDecorView().setSystemUiVisibility(9472);
        this.getWindow().addFlags(-2147483648);
        this.getWindow().setStatusBarColor(0);
        return;
    }

    private final void showTutorialDialog(String p11)
    {
        com.yunke.helper.appwidget.glance.gallery.b v0_3 = com.yunke.helper.ui.databinding.DialogWidgetTutorialBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(LayoutInflater.from(this))");
        com.google.android.material.bottomsheet.BottomSheetDialog v1_2 = new com.google.android.material.bottomsheet.BottomSheetDialog(this);
        v1_2.setContentView(v0_3.getRoot());
        v1_2.setCanceledOnTouchOutside(1);
        com.yunke.helper.appwidget.glance.gallery.a v2_3 = com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.appDisplayName(this);
        com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$showTutorialDialog$adapter$1 v3_0 = v0_3.tvTutorialDesc;
        com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$TutorialStep v4_1 = new StringBuilder();
        v4_1.append("添加【");
        v4_1.append(p11);
        v4_1.append("】到手机桌面，以下为 Android 手机通用步骤");
        v3_0.setText(v4_1.toString());
        com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$showTutorialDialog$adapter$1 v3_1 = Boolean.TRUE;
        int v5_1 = Boolean.FALSE;
        android.widget.LinearLayout v11_6 = new com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$TutorialStep(com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity.showTutorialDialog$spans(new kotlin.Pair[] {kotlin.TuplesKt.to("第1步 ", v3_1), kotlin.TuplesKt.to("长按手机桌面 ", v5_1), kotlin.TuplesKt.to("空白处", v3_1)})), "弹出桌面菜单", 2131231157);
        com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$TutorialStep v4_7 = new com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$TutorialStep(com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity.showTutorialDialog$spans(new kotlin.Pair[] {kotlin.TuplesKt.to("第2步 ", v3_1), kotlin.TuplesKt.to("在菜单里点", v5_1), kotlin.TuplesKt.to("【小组件】", v3_1)})), "部分手机叫窗口小工具 / 添加工具", 2131231158);
        kotlin.Pair v7_7 = kotlin.TuplesKt.to("第3步 ", v3_1);
        int v5_2 = kotlin.TuplesKt.to("滑动找到", v5_1);
        StringBuilder v8_5 = new StringBuilder();
        v8_5.append("【");
        v8_5.append(v2_3);
        v8_5.append("】");
        android.widget.LinearLayout v11_8 = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$TutorialStep[] {v11_6, v4_7, new com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$TutorialStep(com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity.showTutorialDialog$spans(new kotlin.Pair[] {v7_7, v5_2, kotlin.TuplesKt.to(v8_5.toString(), v3_1)})), "长按需要的组件，拖到桌面空白处", 2131231159)}));
        com.yunke.helper.appwidget.glance.gallery.a v2_10 = v0_3.vpTutorialSteps;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_10, "tutorialBinding.vpTutorialSteps");
        com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$showTutorialDialog$adapter$1 v3_5 = new com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$showTutorialDialog$adapter$1(v11_8, v2_10);
        v2_10.setAdapter(v3_5);
        v2_10.registerOnPageChangeCallback(new com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$showTutorialDialog$1(v3_5));
        v0_3.ivTutorialClose.setOnClickListener(new com.yunke.helper.appwidget.glance.gallery.a(v1_2));
        v0_3.btnTutorialAction.setOnClickListener(new com.yunke.helper.appwidget.glance.gallery.b(v1_2, this));
        v1_2.show();
        return;
    }

    private static final void showTutorialDialog$lambda$5(com.google.android.material.bottomsheet.BottomSheetDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$dialog");
        p0.dismiss();
        return;
    }

    private static final void showTutorialDialog$lambda$6(com.google.android.material.bottomsheet.BottomSheetDialog p0, com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$dialog");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p0.dismiss();
        p1.moveTaskToBack(1);
        return;
    }

    private static final varargs android.text.SpannableStringBuilder showTutorialDialog$spans(kotlin.Pair[] p7)
    {
        android.text.SpannableStringBuilder v0_1 = new android.text.SpannableStringBuilder();
        int v1 = p7.length;
        int v2 = 0;
        while (v2 < v1) {
            android.text.style.ForegroundColorSpan v3_5 = p7[v2];
            int v4_3 = ((String) v3_5.component1());
            android.text.style.ForegroundColorSpan v3_2 = ((Boolean) v3_5.component2()).booleanValue();
            int v5 = v0_1.length();
            v0_1.append(v4_3);
            if (v3_2 != null) {
                v0_1.setSpan(new android.text.style.ForegroundColorSpan(-15304705), v5, v0_1.length(), 33);
            }
            v2++;
        }
        return v0_1;
    }

    protected void onCreate(android.os.Bundle p12)
    {
        super.onCreate(p12);
        if (com.yunke.helper.appwidget.glance.WidgetGate.INSTANCE.isSalesChampionChannel()) {
            this.setupImmersiveStatusBar();
            com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler v12_8 = com.yunke.helper.ui.databinding.ActivityWidgetGalleryBinding.inflate(android.view.LayoutInflater.from(this));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_8, "inflate(LayoutInflater.from(this))");
            this.binding = v12_8;
            if (v12_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v12_8 = 0;
            }
            this.setContentView(v12_8.getRoot());
            com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler v12_10 = this.binding;
            if (v12_10 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v12_10 = 0;
            }
            v12_10.titleBar.D(new com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$onCreate$1(this));
            com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler v12_12 = this.binding;
            if (v12_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v12_12 = 0;
            }
            com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler v12_14 = v12_12.tvTaglineOverview;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_14, "binding.tvTaglineOverview");
            int v3 = 0;
            this.bindGradientTagline(v12_14, ((com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$Module) this.modules.get(0)).getTagline());
            com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler v12_15 = this.binding;
            if (v12_15 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v12_15 = 0;
            }
            com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler v12_16 = v12_15.tvTaglineMaterial;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_16, "binding.tvTaglineMaterial");
            this.bindGradientTagline(v12_16, ((com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$Module) this.modules.get(1)).getTagline());
            com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler v12_17 = this.binding;
            if (v12_17 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v12_17 = 0;
            }
            com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler v12_18 = v12_17.tvTaglineTodo;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_18, "binding.tvTaglineTodo");
            this.bindGradientTagline(v12_18, ((com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$Module) this.modules.get(2)).getTagline());
            com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler v12_20 = this.binding;
            if (v12_20 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v12_20 = 0;
            }
            com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler v12_21 = v12_20.tvTaglineTools;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_21, "binding.tvTaglineTools");
            this.bindGradientTagline(v12_21, ((com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$Module) this.modules.get(3)).getTagline());
            com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler v12_22 = this.binding;
            if (v12_22 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v12_22 = 0;
            }
            com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler v12_23 = v12_22.tvTaglineHosting;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_23, "binding.tvTaglineHosting");
            this.bindGradientTagline(v12_23, ((com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$Module) this.modules.get(4)).getTagline());
            com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler v12_2 = this.binding;
            if (v12_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v12_2 = 0;
            }
            com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler v12_3 = v12_2.btnAddOverview;
            int v2_2 = this.binding;
            if (v2_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_2 = 0;
            }
            int v2_3 = v2_2.btnAddMaterial;
            com.yunke.helper.appwidget.glance.gallery.c v4_0 = this.binding;
            if (v4_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_0 = 0;
            }
            com.yunke.helper.appwidget.glance.gallery.c v4_1 = v4_0.btnAddTodo;
            androidx.lifecycle.LifecycleCoroutineScope v5_0 = this.binding;
            if (v5_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_0 = 0;
            }
            androidx.lifecycle.LifecycleCoroutineScope v5_1 = v5_0.btnAddTools;
            int v6_0 = this.binding;
            if (v6_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_0 = 0;
            }
            com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler v12_6 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v12_3, v2_3, v4_1, v5_1, v6_0.btnAddHosting})).iterator();
            while (v12_6.hasNext()) {
                android.widget.TextView v0_4 = v12_6.next();
                int v2_4 = (v3 + 1);
                if (v3 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                ((android.widget.TextView) v0_4).setOnClickListener(new com.yunke.helper.appwidget.glance.gallery.c(this, v3));
                v3 = v2_4;
            }
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$onCreate$3(this, 0), 3, 0);
            com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler.INSTANCE.ensurePeriodicRefresh(this);
            return;
        } else {
            this.finish();
            return;
        }
    }
}
