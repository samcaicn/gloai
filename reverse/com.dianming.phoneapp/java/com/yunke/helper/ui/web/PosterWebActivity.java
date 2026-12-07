package com.yunke.helper.ui.web;
public final class PosterWebActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int g = 8;
    private com.just.agentweb.AgentWeb a;
    private com.yunke.helper.ui.databinding.ActivityWebViewBinding b;
    private String c;
    private String d;
    private final com.yunke.helper.ui.web.PosterWebActivity$mWebViewClient$1 e;
    private final com.yunke.helper.ui.web.PosterWebActivity$mWebChromeClient$1 f;

    static PosterWebActivity()
    {
        return;
    }

    public PosterWebActivity()
    {
        this.e = new com.yunke.helper.ui.web.PosterWebActivity$mWebViewClient$1(this);
        this.f = new com.yunke.helper.ui.web.PosterWebActivity$mWebChromeClient$1();
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityWebViewBinding J(com.yunke.helper.ui.web.PosterWebActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.just.agentweb.AgentWeb K(com.yunke.helper.ui.web.PosterWebActivity p0)
    {
        return p0.a;
    }

    private final com.just.agentweb.IAgentWebSettings L()
    {
        return new com.yunke.helper.ui.web.PosterWebActivity$getSettings$1();
    }

    private final void M()
    {
        com.just.agentweb.JsInterfaceHolder v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
            v0_0 = 0;
        }
        v0_0.getJsInterfaceHolder().addJavaObject("yunke", new com.yunke.helper.ui.web.PosterWebActivity$AndroidInterface(this));
        return;
    }

    private final void N()
    {
        com.yunke.view.TitlebarUI v0_0 = this.b;
        com.yunke.helper.ui.web.PosterWebActivity$initTitleBar$1 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titlebar.a(this, "全部场景");
        com.yunke.view.TitlebarUI v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.titlebar.setRightIvResId(2131232159);
        com.yunke.view.TitlebarUI v0_3 = this.b;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titlebar.setTitleClickListener(new com.yunke.helper.ui.web.PosterWebActivity$initTitleBar$1(this));
        return;
    }

    private final void O()
    {
        com.just.agentweb.AgentWeb v0_0 = com.just.agentweb.AgentWeb.with(this);
        String v1_1 = this.b;
        String v2 = 0;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        com.just.agentweb.AgentWeb v0_11 = v0_0.setAgentWebParent(v1_1.clContainer, -1, new android.widget.LinearLayout$LayoutParams(-1, -1)).closeIndicator().setAgentWebWebSettings(this.L()).setWebViewClient(this.e).setWebChromeClient(this.f).setSecurityType(com.just.agentweb.AgentWeb$SecurityType.STRICT_CHECK).setMainFrameErrorView(2131558727, -1).setOpenOtherPageWays(com.just.agentweb.DefaultWebClient$OpenOtherPageWays.ASK).interceptUnkownUrl().createAgentWeb().ready();
        String v1_7 = this.c;
        if (v1_7 != null) {
            v2 = v1_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("poster_rul");
        }
        com.just.agentweb.AgentWeb v0_12 = v0_11.go(v2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "with(this) //\n          …  .ready().go(poster_rul)");
        this.a = v0_12;
        return;
    }

    protected void initView()
    {
        String v2_3;
        this.d = this.getIntent().getStringExtra("kind");
        this.N();
        if (!android.text.TextUtils.isEmpty(this.d)) {
            String v2_2 = this.d;
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("&kind=");
            v3_1.append(v2_2);
            v2_3 = v3_1.toString();
        } else {
            v2_3 = "";
        }
        StringBuilder v3_3 = new StringBuilder();
        v3_3.append("https://wxz.weitanzhen.com/website/poster/0?userId=");
        v3_3.append(com.yunke.login.m1.a().userId);
        v3_3.append("&token=");
        v3_3.append(com.yunke.login.m1.a().token);
        v3_3.append(v2_3);
        String v0_2 = v3_3.toString();
        this.c = v0_2;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("poster_rul");
        }
        this.O();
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
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…(this@PosterWebActivity))");
        this.b = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
