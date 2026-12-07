package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class ScriptLibraryHomeActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int g = 8;
    private com.yunke.helper.ui.databinding.ActivityScriptLibraryHomeBinding a;
    private final kotlin.Lazy b;
    private net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator c;
    private com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryAdapter d;
    private com.yunke.helper.dialog.ScriptLibraryGroupDialog e;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener f;

    static ScriptLibraryHomeActivity()
    {
        return;
    }

    public ScriptLibraryHomeActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel), new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity$special$$inlined$viewModels$default$3(0, this));
        this.f = new com.yunke.helper.ui.wxWindows.scriptLibrary.d(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.X(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityScriptLibraryHomeBinding K(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.dialog.ScriptLibraryGroupDialog L(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryAdapter M(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel N(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity p0)
    {
        return p0.R();
    }

    public static final synthetic void O(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity p0, java.util.List p1)
    {
        p0.T(p1);
        return;
    }

    public static final synthetic void P(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity p0, java.util.List p1)
    {
        p0.V(p1);
        return;
    }

    private final com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel R()
    {
        return ((com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel) this.b.getValue());
    }

    private final void S()
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity$initDialog$1 v1_5 = ((String) this.R().x().getValue());
        if (v1_5 == null) {
            v1_5 = "0";
        }
        com.yunke.helper.dialog.ScriptLibraryGroupDialog v0_1 = new com.yunke.helper.dialog.ScriptLibraryGroupDialog(this, v1_5);
        this.e = v0_1;
        v0_1.p0(new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity$initDialog$1(this));
        return;
    }

    private final void T(java.util.List p6)
    {
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_0 = this.a;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.magicIndicator.setBackgroundColor(android.graphics.Color.parseColor("#00000000"));
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_2 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator(this);
        this.c = v0_2;
        v0_2.setScrollPivotX(1051931443);
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_3 = this.c;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_3 = 0;
        }
        v0_3.setAdapter(new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity$initIndicator$1(p6, this));
        net.lucode.hackware.magicindicator.MagicIndicator v6_1 = this.c;
        if (v6_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v6_1 = 0;
        }
        v6_1.o();
        net.lucode.hackware.magicindicator.MagicIndicator v6_2 = this.a;
        if (v6_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_2 = 0;
        }
        net.lucode.hackware.magicindicator.MagicIndicator v6_3 = v6_2.magicIndicator;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_4 = this.c;
        if (v0_4 != null) {
            v2 = v0_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
        }
        v6_3.setNavigator(v2);
        return;
    }

    private final void V(java.util.List p5)
    {
        androidx.viewpager2.widget.ViewPager2 v0_0 = this.a;
        com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity$initViewPager$2 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.vp.setAdapter(new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity$initViewPager$1(this, p5));
        if (!p5.isEmpty()) {
            this.R().D(String.valueOf(((com.yunke.common.net.entity.ScriptGroupEntity) p5.get(0)).getId()));
        }
        androidx.viewpager2.widget.ViewPager2 v0_3 = this.a;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.vp.registerOnPageChangeCallback(new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity$initViewPager$2(this, p5));
        return;
    }

    private static final void X(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity p3, com.chad.library.adapter.base.BaseQuickAdapter p4, android.view.View p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "view");
        String v4_1 = p3.d;
        if (v4_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v4_1 = 0;
        }
        String v4_4 = ((com.yunke.common.net.entity.ScriptLibraryEntity) v4_1.getData().get(p6));
        switch (p5.getId()) {
            case 2131362329:
                com.yunke.util.GsonUtils v5_13 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.a;
                if (v5_13.i(v4_4)) {
                    v5_13.c(p3, v4_4);
                    return;
                } else {
                }
            case 2131362348:
                if (kotlin.jvm.internal.Intrinsics.areEqual(v4_4.getCompanyCode(), "personal")) {
                    new com.lxj.xpopup.XPopup$Builder(p3).N(Boolean.FALSE).r(new com.yunke.helper.dialog.DeleteDialog(p3, "提示", "是否删除当前话术", "删除").a0(new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity$onItemChildClickListener$1$1(v4_4, p3))).P();
                    return;
                } else {
                }
            case 2131362356:
                com.yunke.util.GsonUtils v5_7 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.a;
                if (v5_7.j(v4_4)) {
                    v5_7.e(p3, v4_4);
                    return;
                } else {
                }
            case 2131362365:
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v4_4.getCompanyCode(), "personal")) && (!v4_4.isWindow())) {
                    p3.Y(com.yunke.util.GsonUtils.a.d(v4_4));
                    return;
                } else {
                }
            case 2131362606:
                String v6_5 = ((String) p3.R().q().getValue());
                if (v6_5 == null) {
                    v6_5 = "0";
                }
                int v0_5 = ((Integer) p3.R().p().getValue());
                if (v0_5 == 0) {
                    v0_5 = Integer.valueOf(0);
                }
                com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.a.k(p3, v4_4, v6_5, v0_5.intValue());
                return;
            default:
        }
        return;
    }

    private final void initLiveData()
    {
        this.R().j();
        this.R().r().observe(this, new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity$initLiveData$1(this)));
        this.R().u().observe(this, new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity$initLiveData$2(this)));
        this.R().m().observe(this, new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity$initLiveData$3(this)));
        return;
    }

    private final void initRv()
    {
        this.d = new com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryAdapter();
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_5 = this.a;
        com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryAdapter v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_3 = v0_2.rv;
        int[] v1_0 = this.d;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_0 = 0;
        }
        v0_3.setAdapter(v1_0);
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_4 = this.d;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_4 = 0;
        }
        v0_4.addChildClickViewIds(new int[] {2131362348, 2131362365, 2131362606, 2131362329, 2131362356}));
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_6 = this.d;
        if (v0_6 != null) {
            v2 = v0_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v2.setOnItemChildClickListener(this.f);
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener Q()
    {
        return this.f;
    }

    public final void U()
    {
        com.yunke.helper.widget.EmptyTaskView v0_0 = this.a;
        String v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.vp.setVisibility(8);
        com.yunke.helper.widget.EmptyTaskView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.rv.setVisibility(0);
        com.yunke.helper.widget.EmptyTaskView v0_3 = this.d;
        if (v0_3 != null) {
            v2 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v2.setEmptyView(new com.yunke.helper.widget.EmptyTaskView(this, 2131231555, "正在搜索中...", 350));
        return;
    }

    public final void W()
    {
        androidx.lifecycle.MutableLiveData v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.vp.setVisibility(0);
        androidx.lifecycle.MutableLiveData v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.rv.setVisibility(8);
        androidx.lifecycle.MutableLiveData v0_3 = this.d;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.setNewInstance(0);
        this.R().C("");
        this.R().v().setValue(Boolean.FALSE);
        this.R().o().setValue(0);
        return;
    }

    public final void Y(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "entity");
        android.content.Intent v1_1 = new android.content.Intent(this, com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity);
        if (!android.text.TextUtils.isEmpty(p4)) {
            v1_1.putExtra("entity", p4);
        }
        this.startActivity(v1_1);
        return;
    }

    protected void initView()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityScriptLibraryHomeBinding v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.Y("话术库");
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        int v3_3;
        v0_1.titleBar.D(new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity$initView$1(this));
        this.initRv();
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = this.R();
        int v3_2 = this.getIntent();
        if (v3_2 == 0) {
            v3_3 = 0;
        } else {
            v3_3 = v3_2.getExtras();
        }
        v0_3.extras(v3_3);
        this.initLiveData();
        androidx.constraintlayout.widget.ConstraintLayout v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.clMore.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_6 = this.a;
        if (v0_6 != null) {
            v2 = v0_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.clSearch.setOnClickListener(this);
        return;
    }

    public void onClick(android.view.View p6)
    {
        com.lxj.xpopup.core.BasePopupView v6_10;
        com.yunke.helper.dialog.ScriptLibraryGroupDialog v0_0 = 0;
        if (p6 == null) {
            v6_10 = 0;
        } else {
            v6_10 = Integer.valueOf(p6.getId());
        }
        com.yunke.repository.db.dao.ScriptLibraryDao v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        com.yunke.repository.db.dao.ScriptLibraryDao v1_2 = v1_0.clSearch.getId();
        if ((v6_10 == null) || (v6_10.intValue() != v1_2)) {
            com.yunke.repository.db.dao.ScriptLibraryDao v1_9 = this.a;
            if (v1_9 != null) {
                v0_0 = v1_9;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            com.yunke.helper.dialog.ScriptLibraryGroupDialog v0_13 = v0_0.clMore.getId();
            if ((v6_10 != null) && (v6_10.intValue() == v0_13)) {
                com.lxj.xpopup.core.BasePopupView v6_2 = this.e;
                if (v6_2 != null) {
                    v6_2.o0();
                }
                com.yunke.helper.dialog.ScriptLibraryGroupDialog v0_1 = Boolean.FALSE;
                new com.lxj.xpopup.XPopup$Builder(this).M(v0_1).j0(v0_1).H(0).d0(0).r(this.e).P();
            }
            return;
        } else {
            com.lxj.xpopup.core.BasePopupView v6_11 = this.a;
            if (v6_11 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_11 = 0;
            }
            if (android.text.TextUtils.isEmpty(v6_11.editSearch.getText())) {
                this.R().C("");
                this.R().v().setValue(Boolean.FALSE);
                this.W();
                return;
            } else {
                this.U();
                com.lxj.xpopup.core.BasePopupView v6_19 = this.a;
                if (v6_19 != null) {
                    v0_0 = v6_19;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                com.lxj.xpopup.core.BasePopupView v6_22 = v0_0.editSearch.getText().toString();
                this.R().C(v6_22);
                com.yunke.helper.dialog.ScriptLibraryGroupDialog v0_8 = this.R().w().getValue();
                com.yunke.repository.db.dao.ScriptLibraryDao v1_4 = new StringBuilder();
                v1_4.append("--- viewModel.userId.value--");
                v1_4.append(v0_8);
                v1_4.append("--keyword--");
                v1_4.append(v6_22);
                com.yunke.util.j.c("ScriptLibrary", v1_4.toString());
                com.yunke.helper.dialog.ScriptLibraryGroupDialog v0_11 = this.R();
                com.yunke.repository.db.dao.ScriptLibraryDao v1_8 = com.yunke.repository.db.AppDB.Companion.get(this).getScriptLibraryDao();
                String v2_4 = this.R().w().getValue();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_4);
                v0_11.B(v1_8.getGroupDetailsByContentOrKey(((String) v2_4), v6_22, 2147483647, 0));
                return;
            }
        }
    }

    protected void onResume()
    {
        super.onResume();
        if (this.e == null) {
            this.S();
        }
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityScriptLibraryHomeBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…riptLibraryHomeActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.f = p2;
        return;
    }
}
