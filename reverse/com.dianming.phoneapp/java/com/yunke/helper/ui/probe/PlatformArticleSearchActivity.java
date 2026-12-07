package com.yunke.helper.ui.probe;
public final class PlatformArticleSearchActivity extends com.yunke.helper.ui.base.BaseActivity {
    public static final int g = 8;
    private com.yunke.helper.ui.probe.adapter.PlatformArticleSearchAdapter a;
    private final kotlin.Lazy b;
    private com.yunke.helper.ui.databinding.ActivityPlatformArticleSearchBinding c;
    private String d;
    private android.text.TextWatcher e;
    private com.chad.library.adapter.base.listener.OnItemClickListener f;

    static PlatformArticleSearchActivity()
    {
        return;
    }

    public PlatformArticleSearchActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.probe.viewmodel.PlatformArticleSearchViewModel), new com.yunke.helper.ui.probe.PlatformArticleSearchActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.probe.PlatformArticleSearchActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.probe.PlatformArticleSearchActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = "";
        this.e = new com.yunke.helper.ui.probe.PlatformArticleSearchActivity$textWatcher$1(this);
        this.f = new com.yunke.helper.ui.probe.b(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.probe.PlatformArticleSearchActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.probe.PlatformArticleSearchActivity.R(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.probe.PlatformArticleSearchActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.probe.PlatformArticleSearchActivity.T(p0, p1, p2, p3);
        return;
    }

    public static final synthetic String L(com.yunke.helper.ui.probe.PlatformArticleSearchActivity p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.helper.ui.probe.adapter.PlatformArticleSearchAdapter M(com.yunke.helper.ui.probe.PlatformArticleSearchActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.probe.viewmodel.PlatformArticleSearchViewModel N(com.yunke.helper.ui.probe.PlatformArticleSearchActivity p0)
    {
        return p0.S();
    }

    public static final synthetic void O(com.yunke.helper.ui.probe.PlatformArticleSearchActivity p0, String p1)
    {
        p0.d = p1;
        return;
    }

    private static final void R(com.yunke.helper.ui.probe.PlatformArticleSearchActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.finish();
        return;
    }

    private final com.yunke.helper.ui.probe.viewmodel.PlatformArticleSearchViewModel S()
    {
        return ((com.yunke.helper.ui.probe.viewmodel.PlatformArticleSearchViewModel) this.b.getValue());
    }

    private static final void T(com.yunke.helper.ui.probe.PlatformArticleSearchActivity p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "<anonymous parameter 1>");
        if (com.yunke.helper.j.c().h()) {
            android.content.Intent v2_2 = new android.content.Intent(p1, com.yunke.helper.ui.web.ProbeWebActivity);
            String v3_2 = p1.a;
            if (v3_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_2 = 0;
            }
            v2_2.putExtra("id", ((com.yunke.common.net.entity.ArticleInfoEntity) v3_2.getData().get(p4)).getId());
            v2_2.putExtra("type", 1);
            p1.startActivity(v2_2);
        }
        return;
    }

    public final void P()
    {
        this.S().a().observeStatus(this, com.yunke.helper.ui.probe.PlatformArticleSearchActivity$bindLiveData$1.a);
        this.S().a().observe(this, new com.yunke.helper.ui.probe.PlatformArticleSearchActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.probe.PlatformArticleSearchActivity$bindLiveData$2(this)));
        return;
    }

    public final void Q()
    {
        android.widget.EditText v0_0 = this.c;
        android.text.TextWatcher v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvCancel.setOnClickListener(new com.yunke.helper.ui.probe.a(this));
        android.widget.EditText v0_1 = this.c;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.etSearch.addTextChangedListener(this.e);
        return;
    }

    public void finish()
    {
        super.finish();
        this.overridePendingTransition(0, 2130771983);
        return;
    }

    public final void initView()
    {
        com.yunke.helper.widget.EmptyOperationView v0_1 = new com.yunke.helper.ui.probe.adapter.PlatformArticleSearchAdapter();
        this.a = v0_1;
        v0_1.setAnimationEnable(1);
        com.yunke.helper.widget.EmptyOperationView v0_2 = this.a;
        com.yunke.helper.ui.probe.adapter.PlatformArticleSearchAdapter v3 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.setOnItemClickListener(this.f);
        com.yunke.helper.widget.EmptyOperationView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        com.yunke.helper.widget.EmptyOperationView v0_4 = this.c;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rvArticleSearch.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        com.yunke.helper.widget.EmptyOperationView v0_7 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        String v1_2 = androidx.core.content.ContextCompat.getDrawable(this, 2131232647);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
        v0_7.setDrawable(v1_2);
        String v1_3 = this.c;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        v1_3.rvArticleSearch.addItemDecoration(v0_7);
        com.yunke.helper.widget.EmptyOperationView v0_8 = this.c;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        com.yunke.helper.widget.EmptyOperationView v0_9 = v0_8.rvArticleSearch;
        String v1_5 = this.a;
        if (v1_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_5 = 0;
        }
        v0_9.setAdapter(v1_5);
        com.yunke.helper.widget.EmptyOperationView v0_10 = this.a;
        if (v0_10 != null) {
            v3 = v0_10;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v3.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this, "未搜索到相关文章"));
        return;
    }

    protected void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.overridePendingTransition(2130771982, 2130771983);
        return;
    }

    protected void onPostCreate(android.os.Bundle p2)
    {
        super.onPostCreate(p2);
        androidx.constraintlayout.widget.ConstraintLayout v2_1 = com.yunke.helper.ui.databinding.ActivityPlatformArticleSearchBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "inflate(LayoutInflater.f…rmArticleSearchActivity))");
        this.c = v2_1;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        this.setContentView(v2_1.getRoot());
        this.initView();
        this.P();
        this.Q();
        return;
    }
}
