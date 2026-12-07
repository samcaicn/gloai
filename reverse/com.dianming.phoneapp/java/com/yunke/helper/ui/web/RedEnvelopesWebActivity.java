package com.yunke.helper.ui.web;
public final class RedEnvelopesWebActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int f = 8;
    private com.just.agentweb.AgentWeb a;
    private com.yunke.helper.ui.databinding.ActivityWebRedEnvelopesBinding b;
    private String c;
    private final com.yunke.helper.ui.web.RedEnvelopesWebActivity$mWebViewClient$1 d;
    private final com.yunke.helper.ui.web.RedEnvelopesWebActivity$mWebChromeClient$1 e;

    static RedEnvelopesWebActivity()
    {
        return;
    }

    public RedEnvelopesWebActivity()
    {
        this.c = "";
        this.d = new com.yunke.helper.ui.web.RedEnvelopesWebActivity$mWebViewClient$1();
        this.e = new com.yunke.helper.ui.web.RedEnvelopesWebActivity$mWebChromeClient$1();
        return;
    }

    public static final synthetic com.just.agentweb.AgentWeb J(com.yunke.helper.ui.web.RedEnvelopesWebActivity p0)
    {
        return p0.a;
    }

    private final com.just.agentweb.IAgentWebSettings K()
    {
        return new com.yunke.helper.ui.web.RedEnvelopesWebActivity$getSettings$1();
    }

    private final void L()
    {
        com.just.agentweb.JsInterfaceHolder v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
            v0_0 = 0;
        }
        v0_0.getJsInterfaceHolder().addJavaObject("yunke", new com.yunke.helper.ui.web.RedEnvelopesWebActivity$AndroidInterface(this));
        return;
    }

    private final void M()
    {
        com.yunke.view.TitlebarUI v0_0 = this.b;
        com.yunke.helper.ui.web.RedEnvelopesWebActivity$initTitleBar$1 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titlebar.d();
        com.yunke.view.TitlebarUI v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.titlebar.setLeftIvResId(2131232111);
        com.yunke.view.TitlebarUI v0_3 = this.b;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titlebar.setTitleClickListener(new com.yunke.helper.ui.web.RedEnvelopesWebActivity$initTitleBar$1(this));
        return;
    }

    private final void N()
    {
        com.just.agentweb.AgentWeb v0_0 = com.just.agentweb.AgentWeb.with(this);
        String v1_2 = this.b;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        com.just.agentweb.AgentWeb v0_10 = v0_0.setAgentWebParent(v1_2.clContainer, -1, new android.widget.LinearLayout$LayoutParams(-1, -1)).closeIndicator().setAgentWebWebSettings(this.K()).setWebViewClient(this.d).setWebChromeClient(this.e).setSecurityType(com.just.agentweb.AgentWeb$SecurityType.STRICT_CHECK).setMainFrameErrorView(2131558727, -1).interceptUnkownUrl().createAgentWeb().ready();
        String v1_6 = this.c;
        StringBuilder v2_2 = new StringBuilder();
        v2_2.append("https://letssell.yunkecn.com/qxx/#/pages/red-envelope/record-detail/index?redEnvelopeId=");
        v2_2.append(v1_6);
        com.just.agentweb.AgentWeb v0_11 = v0_10.go(v2_2.toString());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "with(this) //\n          …ED_ENVELOPES_DEATILS$id\")");
        this.a = v0_11;
        return;
    }

    protected void initView()
    {
        this.c = String.valueOf(this.getIntent().getStringExtra("id"));
        this.M();
        this.N();
        this.L();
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
        int v0_1 = com.yunke.helper.ui.databinding.ActivityWebRedEnvelopesBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…RedEnvelopesWebActivity))");
        this.b = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }

    protected void setSelfTheme()
    {
        super.setSelfTheme();
        android.view.Window v0 = this.getWindow();
        v0.clearFlags(67108864);
        v0.getDecorView().setSystemUiVisibility(9472);
        v0.addFlags(-2147483648);
        v0.setStatusBarColor(0);
        return;
    }
}
