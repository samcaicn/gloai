package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class ScriptLibraryMatchActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityScriptLibraryMatchBinding a;
    private final kotlin.Lazy b;
    private com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryAdapter c;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener d;

    static ScriptLibraryMatchActivity()
    {
        return;
    }

    public ScriptLibraryMatchActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryMatchViewModel), new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = new com.yunke.helper.ui.wxWindows.scriptLibrary.h(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.T(p0, p1, p2, p3);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity p0)
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.R(p0);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity p0, androidx.core.view.WindowInsetsControllerCompat p1, android.view.View p2)
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.S(p0, p1, p2);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityScriptLibraryMatchBinding M(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryAdapter N(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryMatchViewModel O(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity p0)
    {
        return p0.Q();
    }

    private final com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryMatchViewModel Q()
    {
        return ((com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryMatchViewModel) this.b.getValue());
    }

    private static final void R(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.Q().g(1);
        return;
    }

    private static final void S(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity p4, androidx.core.view.WindowInsetsControllerCompat p5, android.view.View p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        int v6_4 = p4.a;
        com.yunke.helper.ui.databinding.ActivityScriptLibraryMatchBinding v0 = 0;
        if (v6_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_4 = 0;
        }
        v6_4.parent.setPadding(0, 0, 0, 0);
        int v6_1 = p4.a;
        if (v6_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_1 = 0;
        }
        v6_1.titleBar.setFitsSystemWindows(1);
        int v6_3 = p4.a;
        if (v6_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_3 = 0;
        }
        v6_3.sl.setCornerRadius(0);
        if (p5 != 0) {
            p5.show(androidx.core.view.WindowInsetsCompat$Type.statusBars());
        }
        android.widget.ImageView v4_1 = p4.a;
        if (v4_1 != null) {
            v0 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0.ivExpand.setVisibility(8);
        return;
    }

    private static final void T(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity p3, com.chad.library.adapter.base.BaseQuickAdapter p4, android.view.View p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "view");
        if (com.yunke.helper.utils.ClickDebouncer.a.a()) {
            com.lxj.xpopup.XPopup$Builder v4_1 = p5.getId();
            String v0_1 = 0;
            if (v4_1 == 2131362348) {
                com.lxj.xpopup.XPopup$Builder v4_2 = p3.c;
                if (v4_2 != null) {
                    v0_1 = v4_2;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.ScriptLibraryEntity) v0_1.getData().get(p6)).getCompanyCode(), "personal")) {
                    new com.lxj.xpopup.XPopup$Builder(p3).N(Boolean.FALSE).r(new com.yunke.helper.dialog.DeleteDialog(p3, "提示", "是否删除当前话术", "删除").a0(new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity$onItemChildClickListener$1$1(p3, p6))).P();
                    return;
                }
            } else {
                if (v4_1 == 2131362606) {
                    com.yunke.helper.dialog.DeleteDialog v5_7 = p3.c;
                    if (v5_7 != null) {
                        v0_1 = v5_7;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    com.yunke.helper.dialog.DeleteDialog v5_10 = ((com.yunke.common.net.entity.ScriptLibraryEntity) v0_1.getData().get(p6));
                    int v6_4 = ((Integer) p3.Q().f().getValue());
                    if (v6_4 == 0) {
                        v6_4 = Integer.valueOf(0);
                    }
                    com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.a.k(p3, v5_10, "1", v6_4.intValue());
                    return;
                }
            }
            return;
        } else {
            com.yunke.util.LogUtils.a.c("----防抖---");
            return;
        }
    }

    private final void initLiveData()
    {
        this.Q().i().observeStatus(this, new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity$initLiveData$1(this));
        this.Q().i().observe(this, new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity$initLiveData$2(this)));
        this.Q().c().observe(this, new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity$initLiveData$3(this)));
        return;
    }

    private final void initRv()
    {
        this.c = new com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryAdapter();
        com.yunke.view.PTRefresh v0_5 = this.a;
        com.yunke.helper.ui.databinding.ActivityScriptLibraryMatchBinding v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        com.yunke.view.PTRefresh v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        com.yunke.view.PTRefresh v0_3 = v0_2.rv;
        com.chad.library.adapter.base.listener.OnItemChildClickListener v3_2 = this.c;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_2 = 0;
        }
        v0_3.setAdapter(v3_2);
        com.yunke.view.PTRefresh v0_4 = this.c;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_4 = 0;
        }
        v0_4.addChildClickViewIds(new int[] {2131362348, 2131362606}));
        com.yunke.view.PTRefresh v0_6 = this.c;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_6 = 0;
        }
        v0_6.setOnItemChildClickListener(this.d);
        com.yunke.view.PTRefresh v0_7 = this.a;
        if (v0_7 != null) {
            v2 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.srlRefresh.setOnRefreshListener(new com.yunke.helper.ui.wxWindows.scriptLibrary.g(this));
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener P()
    {
        return this.d;
    }

    protected void initView()
    {
        androidx.core.view.WindowInsetsControllerCompat v0_0 = this.a;
        android.widget.ImageView v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.parent.setPadding(0, 250, 0, 0);
        androidx.core.view.WindowCompat.setDecorFitsSystemWindows(this.getWindow(), 0);
        androidx.core.view.WindowInsetsControllerCompat v0_4 = androidx.core.view.ViewCompat.getWindowInsetsController(this.getWindow().getDecorView());
        if (v0_4 != null) {
            v0_4.hide(androidx.core.view.WindowInsetsCompat$Type.statusBars());
            v0_4.setSystemBarsBehavior(2);
        }
        this.getWindow().setStatusBarColor(this.getResources().getColor(17170445));
        com.yunke.helper.ui.databinding.ActivityScriptLibraryMatchBinding v3_3 = this.a;
        if (v3_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_3 = 0;
        }
        v3_3.titleBar.D(new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity$initView$2(this));
        this.initLiveData();
        this.Q().extras(this.getIntent().getExtras());
        this.initRv();
        this.initLiveData();
        com.yunke.helper.ui.databinding.ActivityScriptLibraryMatchBinding v3_6 = this.a;
        if (v3_6 != null) {
            v1_0 = v3_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.ivExpand.setOnClickListener(new com.yunke.helper.ui.wxWindows.scriptLibrary.i(this, v0_4));
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityScriptLibraryMatchBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…iptLibraryMatchActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.d = p2;
        return;
    }
}
