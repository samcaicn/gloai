package com.yunke.helper.ui.web;
public final class WebActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int f = 8;
    private String a;
    private Boolean b;
    private com.just.agentweb.AgentWeb c;
    private com.yunke.helper.ui.databinding.ActivityWebViewBinding d;
    private final com.yunke.helper.ui.web.WebActivity$mWebViewClient$1 e;

    static WebActivity()
    {
        return;
    }

    public WebActivity()
    {
        this.b = Boolean.FALSE;
        this.e = new com.yunke.helper.ui.web.WebActivity$mWebViewClient$1();
        return;
    }

    public static final synthetic com.just.agentweb.AgentWeb J(com.yunke.helper.ui.web.WebActivity p0)
    {
        return p0.c;
    }

    public static final synthetic Boolean K(com.yunke.helper.ui.web.WebActivity p0)
    {
        return p0.b;
    }

    private final com.just.agentweb.IAgentWebSettings L()
    {
        return new com.yunke.helper.ui.web.WebActivity$getSettings$1();
    }

    private final void M()
    {
        com.just.agentweb.JsInterfaceHolder v0_0 = this.c;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        v0_0.getJsInterfaceHolder().addJavaObject("yunke", new com.yunke.helper.ui.web.WebActivity$AndroidInterface(this));
        return;
    }

    private final void N()
    {
        com.yunke.view.TitlebarUI v0_0 = this.d;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titlebar.setTitleClickListener(new com.yunke.helper.ui.web.WebActivity$initTitleBar$1(this));
        return;
    }

    private final void O()
    {
        com.just.agentweb.AgentWeb v0_0 = com.just.agentweb.AgentWeb.with(this);
        String v1_2 = this.d;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        this.c = v0_0.setAgentWebParent(v1_2.clContainer, -1, new android.widget.LinearLayout$LayoutParams(-1, -1)).closeIndicator().setAgentWebWebSettings(this.L()).setWebViewClient(this.e).setWebChromeClient(new com.just.agentweb.WebChromeClient()).setSecurityType(com.just.agentweb.AgentWeb$SecurityType.STRICT_CHECK).setMainFrameErrorView(2131558727, -1).setOpenOtherPageWays(com.just.agentweb.DefaultWebClient$OpenOtherPageWays.ASK).interceptUnkownUrl().createAgentWeb().ready().go(this.a);
        return;
    }

    protected void initView()
    {
        this.a = this.getIntent().getStringExtra("url");
        this.b = Boolean.valueOf(this.getIntent().getBooleanExtra("finish", 0));
        com.yunke.view.TitlebarUI v0_4 = this.getIntent().getStringExtra("title");
        if (!android.text.TextUtils.isEmpty(v0_4)) {
            com.yunke.view.TitlebarUI v1_3 = this.d;
            com.yunke.helper.ui.databinding.ActivityWebViewBinding v3 = 0;
            if (v1_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_3 = 0;
            }
            v1_3.titlebar.a(this, v0_4);
            com.yunke.view.TitlebarUI v0_5 = this.d;
            if (v0_5 != null) {
                v3 = v0_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3.titlebar.setVisibility(0);
        }
        if (android.text.TextUtils.isEmpty(this.a)) {
            this.finish();
        }
        this.N();
        this.O();
        this.M();
        return;
    }

    protected void onDestroy()
    {
        com.just.agentweb.WebLifeCycle v0_0 = this.c;
        if (v0_0 != null) {
            com.just.agentweb.WebLifeCycle v0_1 = v0_0.getWebLifeCycle();
            if (v0_1 != null) {
                v0_1.onDestroy();
            }
        }
        super.onDestroy();
        return;
    }

    public boolean onKeyDown(int p2, android.view.KeyEvent p3)
    {
        boolean v0_0 = this.c;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        if (!v0_0.handleKeyEvent(p2, p3)) {
            return super.onKeyDown(p2, p3);
        } else {
            return 1;
        }
    }

    protected void onPause()
    {
        com.just.agentweb.WebLifeCycle v0_0 = this.c;
        if (v0_0 != null) {
            com.just.agentweb.WebLifeCycle v0_1 = v0_0.getWebLifeCycle();
            if (v0_1 != null) {
                v0_1.onPause();
            }
        }
        super.onPause();
        return;
    }

    protected void onResume()
    {
        com.just.agentweb.WebLifeCycle v0_0 = this.c;
        if (v0_0 != null) {
            com.just.agentweb.WebLifeCycle v0_1 = v0_0.getWebLifeCycle();
            if (v0_1 != null) {
                v0_1.onResume();
            }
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
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.from(this@WebActivity))");
        this.d = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
