package com.yunke.helper.ui.web;
public final class OperationVideoWebActivity extends com.yunke.view.YunkeBaseActivity {
    public static final com.yunke.helper.ui.web.OperationVideoWebActivity$Companion g;
    public static final int h;
    private com.just.agentweb.AgentWeb a;
    private com.yunke.helper.ui.databinding.ActivityWebViewBinding b;
    private String c;
    private String d;
    private final com.yunke.helper.ui.web.OperationVideoWebActivity$mWebViewClient$1 e;
    private final com.yunke.helper.ui.web.OperationVideoWebActivity$mWebChromeClient$1 f;

    static OperationVideoWebActivity()
    {
        com.yunke.helper.ui.web.OperationVideoWebActivity.g = new com.yunke.helper.ui.web.OperationVideoWebActivity$Companion(0);
        com.yunke.helper.ui.web.OperationVideoWebActivity.h = 8;
        return;
    }

    public OperationVideoWebActivity()
    {
        this.e = new com.yunke.helper.ui.web.OperationVideoWebActivity$mWebViewClient$1(this);
        this.f = new com.yunke.helper.ui.web.OperationVideoWebActivity$mWebChromeClient$1();
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityWebViewBinding J(com.yunke.helper.ui.web.OperationVideoWebActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.just.agentweb.AgentWeb K(com.yunke.helper.ui.web.OperationVideoWebActivity p0)
    {
        return p0.a;
    }

    public static final synthetic String L(com.yunke.helper.ui.web.OperationVideoWebActivity p0)
    {
        return p0.d;
    }

    public static final synthetic String M(com.yunke.helper.ui.web.OperationVideoWebActivity p0)
    {
        return p0.c;
    }

    private final com.just.agentweb.IAgentWebSettings N()
    {
        return new com.yunke.helper.ui.web.OperationVideoWebActivity$getSettings$1();
    }

    private final void O()
    {
        com.just.agentweb.JsInterfaceHolder v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
            v0_0 = 0;
        }
        v0_0.getJsInterfaceHolder().addJavaObject("yunke", new com.yunke.helper.ui.web.OperationVideoWebActivity$AndroidInterface());
        return;
    }

    private final void P()
    {
        com.yunke.view.TitlebarUI v0_0 = this.b;
        com.yunke.helper.ui.web.OperationVideoWebActivity$initTitleBar$1 v1_0 = 0;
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
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.titlebar.setRightIvResId(2131232159);
        com.yunke.view.TitlebarUI v0_5 = this.b;
        if (v0_5 != null) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titlebar.setTitleClickListener(new com.yunke.helper.ui.web.OperationVideoWebActivity$initTitleBar$1(this));
        return;
    }

    private final void Q()
    {
        com.just.agentweb.AgentWeb v0_0 = com.just.agentweb.AgentWeb.with(this);
        String v1_2 = this.b;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        com.just.agentweb.AgentWeb v0_11 = v0_0.setAgentWebParent(v1_2.clContainer, -1, new android.widget.LinearLayout$LayoutParams(-1, -1)).closeIndicator().setAgentWebWebSettings(this.N()).setWebViewClient(this.e).setWebChromeClient(this.f).setSecurityType(com.just.agentweb.AgentWeb$SecurityType.STRICT_CHECK).setMainFrameErrorView(2131558727, -1).setOpenOtherPageWays(com.just.agentweb.DefaultWebClient$OpenOtherPageWays.ASK).interceptUnkownUrl().createAgentWeb().ready();
        String v1_10 = new java.util.Date().getTime();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("http://wxz.et-b.cn/share/video.html?time=");
        v3_1.append(v1_10);
        com.just.agentweb.AgentWeb v0_12 = v0_11.go(v3_1.toString());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "with(this) //\n          …tml?time=${Date().time}\")");
        this.a = v0_12;
        return;
    }

    public static final void R(android.app.Activity p1, String p2, String p3)
    {
        com.yunke.helper.ui.web.OperationVideoWebActivity.g.a(p1, p2, p3);
        return;
    }

    protected void initView()
    {
        this.c = this.getIntent().getStringExtra("title");
        this.d = this.getIntent().getStringExtra("taskKey");
        this.P();
        this.Q();
        this.O();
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
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…erationVideoWebActivity))");
        this.b = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
