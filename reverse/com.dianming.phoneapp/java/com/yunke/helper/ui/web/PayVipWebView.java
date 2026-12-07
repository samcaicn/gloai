package com.yunke.helper.ui.web;
public final class PayVipWebView extends com.yunke.view.YunkeBaseActivity {
    public static final int f = 8;
    private com.yunke.helper.ui.databinding.ActivityWebViewBinding a;
    private com.just.agentweb.AgentWeb b;
    private String c;
    private final com.yunke.helper.ui.web.PayVipWebView$mWebViewClient$1 d;
    private final com.yunke.helper.ui.web.PayVipWebView$mWebChromeClient$1 e;

    static PayVipWebView()
    {
        return;
    }

    public PayVipWebView()
    {
        this.c = "1";
        this.d = new com.yunke.helper.ui.web.PayVipWebView$mWebViewClient$1();
        this.e = new com.yunke.helper.ui.web.PayVipWebView$mWebChromeClient$1();
        return;
    }

    public static final synthetic com.just.agentweb.AgentWeb J(com.yunke.helper.ui.web.PayVipWebView p0)
    {
        return p0.b;
    }

    private final com.just.agentweb.IAgentWebSettings L()
    {
        return new com.yunke.helper.ui.web.PayVipWebView$getSettings$1();
    }

    private final void M()
    {
        com.just.agentweb.JsInterfaceHolder v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
            v0_0 = 0;
        }
        v0_0.getJsInterfaceHolder().addJavaObject("yunke", new com.yunke.helper.ui.web.PayVipWebView$AndroidInterface(this));
        return;
    }

    private final void N()
    {
        com.yunke.view.TitlebarUI v0_0 = this.a;
        com.yunke.helper.ui.web.PayVipWebView$initTitleBar$1 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titlebar.setVisibility(0);
        com.yunke.view.TitlebarUI v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.titlebar.a(this, "会员中心");
        com.yunke.view.TitlebarUI v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.titlebar.setRightIvResId(2131232159);
        com.yunke.view.TitlebarUI v0_5 = this.a;
        if (v0_5 != null) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titlebar.setTitleClickListener(new com.yunke.helper.ui.web.PayVipWebView$initTitleBar$1(this));
        return;
    }

    private final void O(String p9)
    {
        String v0_0 = com.just.agentweb.AgentWeb.with(this);
        String v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        String v0_11 = v0_0.setAgentWebParent(v1_2.clContainer, -1, new android.widget.LinearLayout$LayoutParams(-1, -1)).closeIndicator().setAgentWebWebSettings(this.L()).setWebViewClient(this.d).setWebChromeClient(this.e).setSecurityType(com.just.agentweb.AgentWeb$SecurityType.STRICT_CHECK).setMainFrameErrorView(2131558727, -1).setOpenOtherPageWays(com.just.agentweb.DefaultWebClient$OpenOtherPageWays.ASK).interceptUnkownUrl().createAgentWeb().ready();
        String v1_8 = com.yunke.common.net.d.l();
        String v2_2 = com.yunke.login.m1.a().getToken();
        String v3_1 = com.yunke.login.m1.a().getUserId();
        String v4 = this.c;
        long v5 = System.currentTimeMillis();
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append(v1_8);
        v7_1.append(v2_2);
        v7_1.append("&userId=");
        v7_1.append(v3_1);
        v7_1.append("&appId=wxbd48fb67ef313a1f&type=");
        v7_1.append(v4);
        v7_1.append("&headUrl=");
        v7_1.append(p9);
        v7_1.append("&");
        v7_1.append(v5);
        com.just.agentweb.AgentWeb v9_3 = v0_11.go(v7_1.toString());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "with(this) //\n          …is()}\",\n                )");
        this.b = v9_3;
        return;
    }

    public final String K()
    {
        String v0_1 = com.yunke.common.utils.b0.h("key_wechat_head_url", "");
        if (android.text.TextUtils.isEmpty(v0_1)) {
            return "";
        } else {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "string");
            return v0_1;
        }
    }

    public final void P()
    {
        com.just.agentweb.JsAccessEntrace v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
            v0_0 = 0;
        }
        v0_0.getJsAccessEntrace().quickCallJs("showModal");
        return;
    }

    protected void initView()
    {
        String v0_3;
        String v0_0 = this.getIntent();
        if (v0_0 == null) {
            v0_3 = 0;
        } else {
            v0_3 = v0_0.getStringExtra("type");
        }
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            this.c = String.valueOf(v0_3);
        }
        this.N();
        this.O(this.K());
        this.M();
        return;
    }

    public void onBackPressed()
    {
        com.yunke.util.LogUtils.a.c("----onBackPressed----");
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

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityWebViewBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.from(this@PayVipWebView))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
