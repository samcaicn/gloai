package com.yunke.helper.ui.web;
public final class LanTuWebActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int e = 8;
    private String a;
    private com.just.agentweb.AgentWeb b;
    private com.yunke.helper.ui.databinding.ActivityWebViewBinding c;
    private final com.yunke.helper.ui.web.LanTuWebActivity$mWebViewClient$1 d;

    static LanTuWebActivity()
    {
        return;
    }

    public LanTuWebActivity()
    {
        this.d = new com.yunke.helper.ui.web.LanTuWebActivity$mWebViewClient$1(this);
        return;
    }

    public static final synthetic com.just.agentweb.AgentWeb J(com.yunke.helper.ui.web.LanTuWebActivity p0)
    {
        return p0.b;
    }

    public static final synthetic boolean K(com.yunke.helper.ui.web.LanTuWebActivity p0, String p1)
    {
        return p0.Q(p1);
    }

    private final com.just.agentweb.IAgentWebSettings L()
    {
        return new com.yunke.helper.ui.web.LanTuWebActivity$getSettings$1();
    }

    private final void M()
    {
        StringBuilder v1_0;
        String v0_0 = "";
        this.a = "";
        StringBuilder v1_4 = this.getIntent().getSerializableExtra("lantu_info");
        if (!(v1_4 instanceof com.yunke.common.net.entity.LanTuInfoEntity)) {
            v1_0 = 0;
        } else {
            v1_0 = ((com.yunke.common.net.entity.LanTuInfoEntity) v1_4);
        }
        String v2_2 = com.yunke.util.GsonUtils.a.d(v1_0);
        String v4_0 = this.a;
        String v5_1 = new StringBuilder();
        v5_1.append("initData lanTuInfo:--");
        v5_1.append(v2_2);
        v5_1.append("---url--");
        v5_1.append(v4_0);
        com.yunke.util.j.d(v5_1.toString());
        if (v1_0 != null) {
            String v2_5 = v1_0.getUrl();
            if ((v2_5 != null) && (v2_5.length() != 0)) {
                String v2_7 = v1_0.getSalesConsultantId();
                if ((v2_7 != null) && (v2_7.length() != 0)) {
                    String v2_10 = v1_0.getFriendWxId();
                    if ((v2_10 == null) || (v2_10.length() == 0)) {
                        String v2_12 = v1_0.getFriendWxAlias();
                        if ((v2_12 == null) || (v2_12.length() == 0)) {
                            com.yunke.common.util.a.b(this, "获取客户信息异常");
                            this.finish();
                            return;
                        }
                    }
                    String v2_14 = v1_0.getUrl();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_14, "finalUrl");
                    if (!kotlin.text.StringsKt.endsWith$default(v2_14, "?", 0, 2, 0)) {
                        String v3_2 = new StringBuilder();
                        v3_2.append(v2_14);
                        v3_2.append("?");
                        v2_14 = v3_2.toString();
                    }
                    String v3_3 = v1_0.getSalesConsultantId();
                    if (v3_3 == null) {
                        v3_3 = "";
                    }
                    String v4_3 = v1_0.getDealerCode();
                    if (v4_3 == null) {
                        v4_3 = "";
                    }
                    String v5_3 = v1_0.getFriendWxAlias();
                    if (v5_3 == null) {
                        v5_3 = "";
                    }
                    StringBuilder v1_5 = v1_0.getFriendWxId();
                    if (v1_5 != null) {
                        v0_0 = v1_5;
                    }
                    StringBuilder v1_7 = new StringBuilder();
                    v1_7.append(v2_14);
                    v1_7.append("leadsId=&salesConsultantId=");
                    v1_7.append(v3_3);
                    v1_7.append("&mobile=&dealerCode=");
                    v1_7.append(v4_3);
                    v1_7.append("&weChatNo=&friendWxAlias=");
                    v1_7.append(v5_3);
                    v1_7.append("&friendWxld=");
                    v1_7.append(v0_0);
                    String v0_1 = v1_7.toString();
                    this.a = v0_1;
                    StringBuilder v1_2 = new StringBuilder();
                    v1_2.append("最终url:");
                    v1_2.append(v0_1);
                    com.yunke.util.j.d(v1_2.toString());
                    return;
                }
                com.yunke.common.util.a.b(this, "获取客户信息异常");
                this.finish();
                return;
            }
        }
        com.yunke.util.j.d("--数据异常直接关闭--");
        this.finish();
        return;
    }

    private final void N()
    {
        com.just.agentweb.JsInterfaceHolder v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
            v0_0 = 0;
        }
        v0_0.getJsInterfaceHolder().addJavaObject("workPhone", new com.yunke.helper.ui.web.LanTuWebActivity$AndroidInterface(this));
        return;
    }

    private final void O()
    {
        com.yunke.view.TitlebarUI v0_0 = this.c;
        com.yunke.helper.ui.web.LanTuWebActivity$initTitleBar$1 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titlebar.setVisibility(0);
        com.yunke.view.TitlebarUI v0_1 = this.c;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.titlebar.a(this, "");
        com.yunke.view.TitlebarUI v0_3 = this.c;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titlebar.setTitleClickListener(new com.yunke.helper.ui.web.LanTuWebActivity$initTitleBar$1(this));
        return;
    }

    private final void P()
    {
        com.just.agentweb.AgentWeb v0_0 = com.just.agentweb.AgentWeb.with(this);
        String v1_2 = this.c;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        com.just.agentweb.AgentWeb v0_12 = v0_0.setAgentWebParent(v1_2.clContainer, -1, new android.widget.LinearLayout$LayoutParams(-1, -1)).closeIndicator().setAgentWebWebSettings(this.L()).setWebViewClient(this.d).setWebChromeClient(new com.just.agentweb.WebChromeClient()).setSecurityType(com.just.agentweb.AgentWeb$SecurityType.STRICT_CHECK).setMainFrameErrorView(2131558727, -1).setOpenOtherPageWays(com.just.agentweb.DefaultWebClient$OpenOtherPageWays.ASK).interceptUnkownUrl().createAgentWeb().ready().go(this.a);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "with(this) //\n          …         .ready().go(url)");
        this.b = v0_12;
        return;
    }

    private final boolean Q(String p5)
    {
        if ((!kotlin.text.StringsKt.startsWith$default(p5, "saleassistant://voyah.com", 0, 2, 0)) || (!kotlin.text.StringsKt.contains$default(p5, "saleassistantData=", 0, 2, 0))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void R(android.content.Context p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "url");
        try {
            String v0_4 = new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse(p4));
            v0_4.addFlags(805306368);
            p3.startActivity(v0_4);
            return;
        } catch (String v3_1) {
            String v3_2 = v3_1.getMessage();
            String v4_2 = new StringBuilder();
            v4_2.append("无法打开URL: ");
            v4_2.append(v3_2);
            com.yunke.util.j.c("Intent", v4_2.toString());
            return;
        }
    }

    protected void initView()
    {
        com.yunke.util.j.d("----LanTuWebActivity---initView---");
        this.M();
        this.P();
        this.N();
        this.O();
        return;
    }

    public void onBackPressed()
    {
        boolean v0_0 = this.b;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
            v0_0 = 0;
        }
        if (!v0_0.back()) {
            this.finish();
        }
        return;
    }

    protected void onDestroy()
    {
        String v0_0 = this.b;
        String v1 = 0;
        if (v0_0 != null) {
            if (v0_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
                v0_0 = 0;
            }
            String v0_3 = v0_0.getWebCreator().getWebView();
            v0_3.clearHistory();
            v0_3.clearCache(1);
            v0_3.clearFormData();
            v0_3.clearMatches();
            v0_3.clearSslPreferences();
            com.yunke.util.j.d("----WebView缓存已清除---");
        }
        String v0_5 = this.b;
        if (v0_5 != null) {
            v1 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
        }
        String v0_6 = v1.getWebLifeCycle();
        if (v0_6 != null) {
            v0_6.onDestroy();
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
        String v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
            v0_0 = 0;
        }
        String v0_3 = v0_0.getWebLifeCycle();
        if (v0_3 != null) {
            v0_3.onPause();
        }
        super.onPause();
        com.yunke.util.j.d("----LanTuWebActivity不可见，自动关闭---");
        this.finish();
        return;
    }

    protected void onResume()
    {
        String v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
            v0_0 = 0;
        }
        String v0_3 = v0_0.getWebLifeCycle();
        if (v0_3 != null) {
            v0_3.onResume();
        }
        super.onResume();
        com.yunke.util.j.d("----LanTuWebActivity---onResume---");
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityWebViewBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…m(this@LanTuWebActivity))");
        this.c = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
