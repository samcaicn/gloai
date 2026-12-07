package com.yunke.helper.ui.web;
public final class AwtWebActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int h = 8;
    private com.just.agentweb.AgentWeb a;
    private com.yunke.helper.ui.databinding.ActivityWebViewBinding b;
    private String c;
    private String d;
    private int e;
    private final com.yunke.helper.ui.web.AwtWebActivity$mWebViewClient$1 f;
    private final com.yunke.helper.ui.web.AwtWebActivity$mWebChromeClient$1 g;

    static AwtWebActivity()
    {
        return;
    }

    public AwtWebActivity()
    {
        this.f = new com.yunke.helper.ui.web.AwtWebActivity$mWebViewClient$1();
        this.g = new com.yunke.helper.ui.web.AwtWebActivity$mWebChromeClient$1();
        return;
    }

    public static final synthetic int J(com.yunke.helper.ui.web.AwtWebActivity p0)
    {
        return p0.e;
    }

    private final com.just.agentweb.IAgentWebSettings K()
    {
        return new com.yunke.helper.ui.web.AwtWebActivity$getSettings$1();
    }

    private final void L()
    {
        com.yunke.view.TitlebarUI v0_0 = this.b;
        com.yunke.helper.ui.web.AwtWebActivity$initTitleBar$1 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titlebar.setVisibility(0);
        com.yunke.view.TitlebarUI v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.titlebar.a(this, this.c);
        com.yunke.view.TitlebarUI v0_3 = this.b;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titlebar.setTitleClickListener(new com.yunke.helper.ui.web.AwtWebActivity$initTitleBar$1(this));
        return;
    }

    private final void M()
    {
        com.just.agentweb.AgentWeb v0_0 = com.just.agentweb.AgentWeb.with(this);
        String v1_2 = this.b;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        com.just.agentweb.AgentWeb v0_11 = v0_0.setAgentWebParent(v1_2.clContainer, -1, new android.widget.LinearLayout$LayoutParams(-1, -1)).closeIndicator().setAgentWebWebSettings(this.K()).setWebViewClient(this.f).setWebChromeClient(this.g).setSecurityType(com.just.agentweb.AgentWeb$SecurityType.STRICT_CHECK).setMainFrameErrorView(2131558727, -1).setOpenOtherPageWays(com.just.agentweb.DefaultWebClient$OpenOtherPageWays.ASK).interceptUnkownUrl().createAgentWeb().ready();
        String v1_8 = this.d;
        if (v1_8 == null) {
            v1_8 = "";
        }
        com.just.agentweb.AgentWeb v0_12 = v0_11.go(v1_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "with(this) //\n          …    .ready().go(mUrl?:\"\")");
        this.a = v0_12;
        return;
    }

    protected void initView()
    {
        this.c = "";
        this.d = this.getIntent().getStringExtra("url");
        this.e = this.getIntent().getIntExtra("type", 0);
        this.L();
        this.M();
        return;
    }

    protected void onDestroy()
    {
        com.just.agentweb.WebLifeCycle v0_0 = this.a;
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
        boolean v0_0 = this.a;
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
        com.just.agentweb.WebLifeCycle v0_0 = this.a;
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
        com.just.agentweb.WebLifeCycle v0_0 = this.a;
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

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityWebViewBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.from(this@AwtWebActivity))");
        this.b = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
