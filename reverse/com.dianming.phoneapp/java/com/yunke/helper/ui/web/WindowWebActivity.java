package com.yunke.helper.ui.web;
public final class WindowWebActivity extends com.yunke.view.YunkeBaseActivity {
    public static final com.yunke.helper.ui.web.WindowWebActivity$Companion l = None;
    public static final int m = 0;
    private static final long n = 8000;
    private com.just.agentweb.AgentWeb a;
    private com.yunke.helper.ui.databinding.ActivityWebViewBinding b;
    private com.lxj.xpopup.core.BasePopupView c;
    private String d;
    private String e;
    private int f;
    private final kotlinx.coroutines.CoroutineScope g;
    private kotlinx.coroutines.Job h;
    private boolean i;
    private final com.yunke.helper.ui.web.WindowWebActivity$mWebViewClient$1 j;
    private final com.yunke.helper.ui.web.WindowWebActivity$mWebChromeClient$1 k;

    static WindowWebActivity()
    {
        com.yunke.helper.ui.web.WindowWebActivity.l = new com.yunke.helper.ui.web.WindowWebActivity$Companion(0);
        com.yunke.helper.ui.web.WindowWebActivity.m = 8;
        return;
    }

    public WindowWebActivity()
    {
        this.g = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0).plus(kotlinx.coroutines.Dispatchers.getMain()));
        this.i = 1;
        this.j = new com.yunke.helper.ui.web.WindowWebActivity$mWebViewClient$1(this);
        this.k = new com.yunke.helper.ui.web.WindowWebActivity$mWebChromeClient$1();
        return;
    }

    public static final synthetic void J(com.yunke.helper.ui.web.WindowWebActivity p0)
    {
        p0.S();
        return;
    }

    public static final synthetic com.lxj.xpopup.core.BasePopupView K(com.yunke.helper.ui.web.WindowWebActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.just.agentweb.AgentWeb L(com.yunke.helper.ui.web.WindowWebActivity p0)
    {
        return p0.a;
    }

    public static final synthetic int M(com.yunke.helper.ui.web.WindowWebActivity p0)
    {
        return p0.f;
    }

    public static final synthetic boolean N(com.yunke.helper.ui.web.WindowWebActivity p0)
    {
        return p0.i;
    }

    public static final synthetic void O(com.yunke.helper.ui.web.WindowWebActivity p0, boolean p1)
    {
        p0.i = p1;
        return;
    }

    public static final synthetic void P(com.yunke.helper.ui.web.WindowWebActivity p0, android.webkit.WebView p1)
    {
        p0.a0(p1);
        return;
    }

    private final String Q(com.yunke.common.net.entity.WindowWebVariables p13, String p14)
    {
        StringBuilder v14_17 = kotlin.text.StringsKt.split$default(p14, new String[] {","}), 0, 0, 6, 0);
        String v0_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v14_17, 10));
        StringBuilder v14_3 = v14_17.iterator();
        while (v14_3.hasNext()) {
            v0_3.add(kotlin.text.StringsKt.trim(((String) v14_3.next())).toString());
        }
        java.util.ArrayList v2_2 = new java.util.ArrayList();
        StringBuilder v14_5 = this.Z(p13.getUserAlias(), p13.getPlatform());
        String v1_16 = this.Z(p13.getFriendWxAlias(), p13.getPlatform());
        int v5_3 = kotlin.TuplesKt.to("1", new kotlin.Pair("userId", p13.getUserId()));
        kotlin.TuplesKt.to("2", new kotlin.Pair("userPhone", p13.getUserPhone()));
        kotlin.TuplesKt.to("3", new kotlin.Pair("userAlias", v14_5));
        kotlin.TuplesKt.to("4", new kotlin.Pair("friendWxAlias", v1_16));
        kotlin.TuplesKt.to("5", new kotlin.Pair("friendPhone", p13.getFriendPhone()));
        kotlin.TuplesKt.to("6", new kotlin.Pair("friendWxid", p13.getFriendWxid()));
        StringBuilder v14_16 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v5_3, kotlin.TuplesKt.to("7", new kotlin.Pair("friendRemark", p13.getFriendRemark()))}));
        String v0_4 = v0_3.iterator();
        while (v0_4.hasNext()) {
            String v1_4 = ((kotlin.Pair) v14_16.get(((String) v0_4.next())));
            if (v1_4 != null) {
                String v3_2 = ((String) v1_4.component1());
                String v1_7 = ((String) v1_4.component2());
                int v4_2 = new StringBuilder();
                v4_2.append(v3_2);
                v4_2.append("=");
                v4_2.append(v1_7);
                v2_2.add(v4_2.toString());
            }
        }
        if (p13.getPlatform().length() > 0) {
            String v13_1 = p13.getPlatform();
            StringBuilder v14_2 = new StringBuilder();
            v14_2.append("platform=");
            v14_2.append(v13_1);
            v2_2.add(v14_2.toString());
        }
        return kotlin.collections.CollectionsKt.joinToString$default(v2_2, "&", 0, 0, 0, 0, 0, 62, 0);
    }

    private final String R(String p4, com.yunke.common.net.entity.WindowWebVariables p5, String p6)
    {
        if ((p5 != null) && ((p6 != null) && (p6.length() != 0))) {
            String v5_1 = this.Q(p5, p6);
            if (v5_1.length() != 0) {
                String v1 = "?";
                if (kotlin.text.StringsKt.contains$default(p4, "?", 0, 2, 0)) {
                    v1 = "";
                }
                StringBuilder v6_4 = new StringBuilder();
                v6_4.append(p4);
                v6_4.append(v1);
                v6_4.append(v5_1);
                p4 = v6_4.toString();
            } else {
                return p4;
            }
        }
        return p4;
    }

    private final void S()
    {
        kotlinx.coroutines.Job v0 = this.h;
        if (v0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0, 0, 1, 0);
        }
        this.h = 0;
        return;
    }

    private final com.just.agentweb.IAgentWebSettings T()
    {
        return new com.yunke.helper.ui.web.WindowWebActivity$getSettings$1();
    }

    private final void U(android.content.Intent p6)
    {
        if (p6 != null) {
            StringBuilder v0_1 = p6.getStringExtra("url");
            if (v0_1 != null) {
                String v1_0;
                String v1_3 = p6.getSerializableExtra("WindowWebVariables");
                if (!(v1_3 instanceof com.yunke.common.net.entity.WindowWebVariables)) {
                    v1_0 = 0;
                } else {
                    v1_0 = ((com.yunke.common.net.entity.WindowWebVariables) v1_3);
                }
                String v6_1 = p6.getStringExtra("variables");
                int v2_2 = com.yunke.util.GsonUtils.a.d(v1_0);
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append("---WindowWebActivity---webUrl--");
                v3_1.append(v0_1);
                v3_1.append("---variables--");
                v3_1.append(v6_1);
                v3_1.append("---windowWebVariables---");
                v3_1.append(v2_2);
                com.yunke.util.j.d(v3_1.toString());
                this.i = 1;
                this.W();
                String v6_2 = this.R(v0_1, v1_0, v6_1);
                this.e = v6_2;
                StringBuilder v0_3 = new StringBuilder();
                v0_3.append("---WindowWebActivity---最终url---");
                v0_3.append(v6_2);
                com.yunke.util.j.d(v0_3.toString());
                this.X();
                this.Y();
                this.V();
            }
        }
        return;
    }

    private final void V()
    {
        com.just.agentweb.JsInterfaceHolder v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
            v0_0 = 0;
        }
        v0_0.getJsInterfaceHolder().addJavaObject("workPhone", new com.yunke.helper.ui.web.WindowWebActivity$AndroidInterface(this));
        return;
    }

    private final void X()
    {
        com.yunke.view.TitlebarUI v0_0 = this.b;
        com.yunke.helper.ui.web.WindowWebActivity$initTitleBar$1 v1_0 = 0;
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
        v0_1.titlebar.a(this, this.d);
        com.yunke.view.TitlebarUI v0_3 = this.b;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titlebar.setTitleClickListener(new com.yunke.helper.ui.web.WindowWebActivity$initTitleBar$1(this));
        return;
    }

    private final void Y()
    {
        com.just.agentweb.AgentWeb v0_0 = com.just.agentweb.AgentWeb.with(this);
        String v1_2 = this.b;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        com.just.agentweb.AgentWeb v0_11 = v0_0.setAgentWebParent(v1_2.clContainer, -1, new android.widget.LinearLayout$LayoutParams(-1, -1)).closeIndicator().setAgentWebWebSettings(this.T()).setWebViewClient(this.j).setWebChromeClient(this.k).setSecurityType(com.just.agentweb.AgentWeb$SecurityType.STRICT_CHECK).setMainFrameErrorView(2131558727, -1).setOpenOtherPageWays(com.just.agentweb.DefaultWebClient$OpenOtherPageWays.ASK).interceptUnkownUrl().createAgentWeb().ready();
        String v1_8 = this.e;
        if (v1_8 == null) {
            v1_8 = "";
        }
        com.just.agentweb.AgentWeb v0_12 = v0_11.go(v1_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "with(this) //\n          …  .ready().go(mUrl ?: \"\")");
        this.a = v0_12;
        return;
    }

    private final String Z(String p2, String p3)
    {
        if ((kotlin.jvm.internal.Intrinsics.areEqual(p3, "douyin")) || (kotlin.jvm.internal.Intrinsics.areEqual(p3, "xhs"))) {
            if (p2.length() != 0) {
                return kotlin.text.StringsKt.substringAfter(p2, 64, p2);
            } else {
                return p2;
            }
        } else {
            return p2;
        }
    }

    private final void a0(android.webkit.WebView p7)
    {
        this.S();
        this.h = kotlinx.coroutines.BuildersKt.launch$default(this.g, 0, 0, new com.yunke.helper.ui.web.WindowWebActivity$startTimeout$1(p7, this, 0), 3, 0);
        return;
    }

    public final void W()
    {
        Boolean v2 = Boolean.FALSE;
        this.c = new com.lxj.xpopup.XPopup$Builder(this).V(1).N(v2).Z(1).S(v2).r(new com.yunke.helper.dialog.loading.WebViewLoadingDialog(this));
        return;
    }

    protected void initView()
    {
        this.d = "";
        this.U(this.getIntent());
        return;
    }

    protected void onDestroy()
    {
        this.S();
        String v2 = 0;
        kotlinx.coroutines.CoroutineScopeKt.cancel$default(this.g, 0, 1, 0);
        com.just.agentweb.WebLifeCycle v0_2 = this.a;
        if (v0_2 != null) {
            if (v0_2 != null) {
                v2 = v0_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
            }
            com.just.agentweb.WebLifeCycle v0_1 = v2.getWebLifeCycle();
            if (v0_1 != null) {
                v0_1.onDestroy();
            }
        }
        super.onDestroy();
        return;
    }

    public boolean onKeyDown(int p2, android.view.KeyEvent p3)
    {
        boolean v0_0 = this.a;
        if (v0_0) {
            if (!v0_0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
                v0_0 = 0;
            }
            if (v0_0.handleKeyEvent(p2, p3)) {
                return 1;
            }
        }
        return super.onKeyDown(p2, p3);
    }

    protected void onNewIntent(android.content.Intent p2)
    {
        super.onNewIntent(p2);
        com.yunke.util.j.d("---WindowWebActivity---");
        this.setIntent(p2);
        this.U(p2);
        return;
    }

    protected void onPause()
    {
        com.just.agentweb.WebLifeCycle v0_0 = this.a;
        if (v0_0 != null) {
            if (v0_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
                v0_0 = 0;
            }
            com.just.agentweb.WebLifeCycle v0_2 = v0_0.getWebLifeCycle();
            if (v0_2 != null) {
                v0_2.onPause();
            }
        }
        super.onPause();
        return;
    }

    protected void onResume()
    {
        com.just.agentweb.WebLifeCycle v0_0 = this.a;
        if (v0_0 != null) {
            if (v0_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
                v0_0 = 0;
            }
            com.just.agentweb.WebLifeCycle v0_2 = v0_0.getWebLifeCycle();
            if (v0_2 != null) {
                v0_2.onResume();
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
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…(this@WindowWebActivity))");
        this.b = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
