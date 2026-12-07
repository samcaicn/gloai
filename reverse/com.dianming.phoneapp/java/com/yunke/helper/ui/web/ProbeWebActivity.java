package com.yunke.helper.ui.web;
public final class ProbeWebActivity extends com.yunke.helper.ui.base.BaseActivity {
    public static final int f = 8;
    private final kotlin.Lazy a;
    private com.just.agentweb.AgentWeb b;
    private com.yunke.helper.ui.databinding.ActivityWebViewBinding c;
    private final com.yunke.helper.ui.web.ProbeWebActivity$mWebViewClient$1 d;
    private final com.yunke.helper.ui.web.ProbeWebActivity$mWebChromeClient$1 e;

    static ProbeWebActivity()
    {
        return;
    }

    public ProbeWebActivity()
    {
        this.a = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.web.viewmodel.ProbeViewModel), new com.yunke.helper.ui.web.ProbeWebActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.web.ProbeWebActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.web.ProbeWebActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = new com.yunke.helper.ui.web.ProbeWebActivity$mWebViewClient$1(this);
        this.e = new com.yunke.helper.ui.web.ProbeWebActivity$mWebChromeClient$1();
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityWebViewBinding J(com.yunke.helper.ui.web.ProbeWebActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.just.agentweb.AgentWeb K(com.yunke.helper.ui.web.ProbeWebActivity p0)
    {
        return p0.b;
    }

    private final void L()
    {
        com.yunke.util.LogUtils.a.c("------文章详情-onc1");
        this.O().a().observe(this, new com.yunke.helper.ui.web.ProbeWebActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.web.ProbeWebActivity$bindLiveData$1(this)));
        return;
    }

    private final com.just.agentweb.IAgentWebSettings N()
    {
        return new com.yunke.helper.ui.web.ProbeWebActivity$getSettings$1();
    }

    private final void P()
    {
        com.just.agentweb.JsInterfaceHolder v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
            v0_0 = 0;
        }
        v0_0.getJsInterfaceHolder().addJavaObject("yunke", new com.yunke.helper.ui.web.ProbeWebActivity$AndroidInterface(this));
        return;
    }

    private final void Q()
    {
        com.yunke.view.TitlebarUI v0_0 = this.c;
        com.yunke.helper.ui.web.ProbeWebActivity$initTitleBar$1 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titlebar.setRightIvResId(2131232357);
        com.yunke.view.TitlebarUI v0_3 = this.c;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titlebar.setTitleClickListener(new com.yunke.helper.ui.web.ProbeWebActivity$initTitleBar$1(this));
        return;
    }

    private final void R()
    {
        com.just.agentweb.AgentWeb v0_0 = com.just.agentweb.AgentWeb.with(this);
        String v1_2 = this.c;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        com.just.agentweb.AgentWeb v0_12 = v0_0.setAgentWebParent(v1_2.clContainer, -1, new android.widget.LinearLayout$LayoutParams(-1, -1)).closeIndicator().setAgentWebWebSettings(this.N()).setWebViewClient(this.d).setWebChromeClient(this.e).setSecurityType(com.just.agentweb.AgentWeb$SecurityType.STRICT_CHECK).setMainFrameErrorView(2131558727, -1).setOpenOtherPageWays(com.just.agentweb.DefaultWebClient$OpenOtherPageWays.ASK).interceptUnkownUrl().createAgentWeb().ready().get();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "with(this) //\n          …           .ready().get()");
        this.b = v0_12;
        return;
    }

    public final void M()
    {
        return;
    }

    public final com.yunke.helper.ui.web.viewmodel.ProbeViewModel O()
    {
        return ((com.yunke.helper.ui.web.viewmodel.ProbeViewModel) this.a.getValue());
    }

    public final void initView()
    {
        this.Q();
        this.R();
        this.P();
        return;
    }

    protected void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        com.yunke.helper.ui.web.viewmodel.ProbeViewModel v2_1 = com.yunke.helper.ui.databinding.ActivityWebViewBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "inflate(LayoutInflater.f…m(this@ProbeWebActivity))");
        this.c = v2_1;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        this.setContentView(v2_1.getRoot());
        this.O().extras(this.getIntent().getExtras());
        this.initView();
        this.L();
        return;
    }

    protected void onDestroy()
    {
        com.just.agentweb.WebLifeCycle v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
            v0_0 = 0;
        }
        com.just.agentweb.WebLifeCycle v0_2 = v0_0.getWebLifeCycle();
        if (v0_2 != null) {
            v0_2.onDestroy();
        }
        super.onDestroy();
        return;
    }

    public boolean onKeyDown(int p2, android.view.KeyEvent p3)
    {
        boolean v0_0 = this.b;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
            v0_0 = 0;
        }
        if (!v0_0.handleKeyEvent(p2, p3)) {
            return super.onKeyDown(p2, p3);
        } else {
            return 1;
        }
    }

    protected void onPause()
    {
        com.just.agentweb.WebLifeCycle v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
            v0_0 = 0;
        }
        com.just.agentweb.WebLifeCycle v0_2 = v0_0.getWebLifeCycle();
        if (v0_2 != null) {
            v0_2.onPause();
        }
        super.onPause();
        return;
    }

    protected void onResume()
    {
        com.just.agentweb.WebLifeCycle v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
            v0_0 = 0;
        }
        com.just.agentweb.WebLifeCycle v0_2 = v0_0.getWebLifeCycle();
        if (v0_2 != null) {
            v0_2.onResume();
        }
        super.onResume();
        return;
    }
}
