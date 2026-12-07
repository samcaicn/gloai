package com.yunke.helper.ui.wxWindows;
public final class ShenLanWebViewActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int d = 8;
    private com.yunke.helper.ui.databinding.ActivityShenLanWebViewBinding a;
    private com.just.agentweb.AgentWeb b;
    private final com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity$mWebViewClient$1 c;

    static ShenLanWebViewActivity()
    {
        return;
    }

    public ShenLanWebViewActivity()
    {
        this.c = new com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity$mWebViewClient$1();
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity p0, String p1, String p2)
    {
        com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity.O(p0, p1, p2);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity p0, String p1, String p2, String p3, String p4, long p5)
    {
        com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity.R(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityShenLanWebViewBinding L(com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.just.agentweb.AgentWeb M(com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity p0)
    {
        return p0.b;
    }

    private final void N(String p4, String p5)
    {
        com.yunke.helper.ui.wxWindows.j v0_1 = new java.util.HashMap();
        v0_1.put("data", "");
        v0_1.put("msg", p4);
        v0_1.put("code", Integer.valueOf(0));
        this.runOnUiThread(new com.yunke.helper.ui.wxWindows.j(this, p5, com.yunke.util.GsonUtils.a.d(v0_1)));
        return;
    }

    private static final void O(com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$callbackFn");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$result");
        android.webkit.WebView v3_1 = p3.b;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
            v3_1 = 0;
        }
        android.webkit.WebView v3_3 = v3_1.getWebCreator().getWebView();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("javascript:");
        v1_1.append(p4);
        v1_1.append("(\'");
        v1_1.append(p5);
        v1_1.append("\')");
        v3_3.evaluateJavascript(v1_1.toString(), 0);
        return;
    }

    private final void P()
    {
        com.just.agentweb.JsInterfaceHolder v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
            v0_0 = 0;
        }
        v0_0.getJsInterfaceHolder().addJavaObject("workPhone", new com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity$AndroidInterface(this));
        return;
    }

    private final void Q(String p6)
    {
        com.just.agentweb.AgentWeb$SecurityType v1_4 = new StringBuilder();
        v1_4.append("----最终url---");
        v1_4.append(p6);
        com.yunke.util.LogUtils.a.c(v1_4.toString());
        com.yunke.helper.ui.wxWindows.k v0_1 = com.just.agentweb.AgentWeb.with(this);
        com.just.agentweb.AgentWeb$SecurityType v1_1 = this.a;
        String v2_0 = 0;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        android.webkit.WebView v6_1 = v0_1.setAgentWebParent(v1_1.clContainer, new android.widget.LinearLayout$LayoutParams(-1, -1)).useDefaultIndicator().setWebViewClient(this.c).setWebChromeClient(new com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity$MyWebChromeClient(this)).setMainFrameErrorView(2131558728, -1).setSecurityType(com.just.agentweb.AgentWeb$SecurityType.STRICT_CHECK).interceptUnkownUrl().createAgentWeb().ready().go(p6);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "with(this)\n             …             .go(headUrl)");
        this.b = v6_1;
        if (v6_1 != null) {
            v2_0 = v6_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
        }
        v2_0.getWebCreator().getWebView().setDownloadListener(new com.yunke.helper.ui.wxWindows.k(this));
        return;
    }

    private static final void R(com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity p2, String p3, String p4, String p5, String p6, long p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("ShenLanWebViewActivity----开始下载文件: url=");
        v0_2.append(p3);
        v0_2.append(", mimeType=");
        v0_2.append(p6);
        v0_2.append(", contentLength=");
        v0_2.append(p7);
        com.yunke.util.j.d(v0_2.toString());
        android.app.DownloadManager$Request v7_3 = new android.app.DownloadManager$Request(android.net.Uri.parse(p3));
        v7_3.setMimeType(p6);
        v7_3.addRequestHeader("User-Agent", p4);
        v7_3.setDescription("正在下载文件...");
        v7_3.setTitle(android.webkit.URLUtil.guessFileName(p3, p5, p6));
        v7_3.setNotificationVisibility(1);
        v7_3.setDestinationInExternalPublicDir(android.os.Environment.DIRECTORY_DOWNLOADS, android.webkit.URLUtil.guessFileName(p3, p5, p6));
        v7_3.setAllowedOverMetered(1);
        v7_3.setAllowedOverRoaming(1);
        String v2_1 = p2.getSystemService("download");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1, "null cannot be cast to non-null type android.app.DownloadManager");
        String v2_3 = ((android.app.DownloadManager) v2_1).enqueue(v7_3);
        StringBuilder v4_5 = new StringBuilder();
        v4_5.append("ShenLanWebViewActivity----下载任务已加入队列，downloadId=");
        v4_5.append(v2_3);
        com.yunke.util.j.d(v4_5.toString());
        return;
    }

    public static synthetic void T(com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity p0, String p1, String p2, boolean p3, String p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        p0.S(p1, p2, p3, p4);
        return;
    }

    public final void S(String p2, String p3, boolean p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "callbackFn");
        if (p3.length() != 0) {
            com.yunke.helper.script.wechat.WechatShareScript$ShareType v2_2;
            switch (p2.hashCode()) {
                case 49:
                    if (p2.equals("1")) {
                        v2_2 = com.yunke.helper.script.wechat.WechatShareScript$ShareType.b;
                    } else {
                        v2_2 = 0;
                    }
                    break;
                case 50:
                    if (p2.equals("2")) {
                        v2_2 = com.yunke.helper.script.wechat.WechatShareScript$ShareType.c;
                    } else {
                    }
                    break;
                case 51:
                    if (p2.equals("3")) {
                        v2_2 = com.yunke.helper.script.wechat.WechatShareScript$ShareType.e;
                    } else {
                    }
                    break;
                case 52:
                    if (p2.equals("4")) {
                        v2_2 = com.yunke.helper.script.wechat.WechatShareScript$ShareType.f;
                    } else {
                    }
                    break;
                case 53:
                    if (p2.equals("5")) {
                        v2_2 = com.yunke.helper.script.wechat.WechatShareScript$ShareType.d;
                    } else {
                    }
                    break;
                default:
            }
            if (v2_2 != null) {
                com.yunke.helper.script.wechat.WechatShareScript v5_11;
                com.yunke.helper.script.wechat.WechatShareScript v5_8 = com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity$WhenMappings.a[v2_2.ordinal()];
                if (v5_8 == 1) {
                    v5_11 = kotlin.collections.CollectionsKt.listOf(new com.yunke.common.net.entity.DownloadModel(p3, "image"));
                } else {
                    if (v5_8 == 2) {
                        v5_11 = kotlin.collections.CollectionsKt.listOf(new com.yunke.common.net.entity.DownloadModel(p3, "video"));
                    } else {
                        if (v5_8 == 3) {
                            v5_11 = kotlin.collections.CollectionsKt.listOf(new com.yunke.common.net.entity.DownloadModel(p3, "file"));
                        } else {
                            v5_11 = kotlin.collections.CollectionsKt.emptyList();
                        }
                    }
                }
                if (v5_11.isEmpty()) {
                    com.yunke.helper.script.wechat.WechatShareScript.a.h(v2_2, p3, p4);
                    this.finish();
                } else {
                    com.yunke.service.DownloadResourcesService.e.e(this, new java.util.ArrayList(v5_11), new com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity$startShareMaterial$1$1(v2_2, p4, this));
                    return;
                }
            }
            return;
        } else {
            com.yunke.common.util.a.b(this, "素材内容为空！");
            return;
        }
    }

    protected void initView()
    {
        com.yunke.view.TitlebarUI v0_1;
        com.yunke.util.j.d("----ShenLanWebViewActivity---initView---");
        com.yunke.view.TitlebarUI v0_3 = this.getIntent();
        if (v0_3 == null) {
            v0_1 = "";
        } else {
            v0_1 = v0_3.getStringExtra("url");
            if (v0_1 == null) {
            }
        }
        com.yunke.view.TitlebarUI v2_0 = com.yunke.common.utils.m.r();
        com.yunke.helper.ui.databinding.ActivityShenLanWebViewBinding v6 = 0;
        if (!kotlin.text.StringsKt.contains$default(v0_1, "wpc=", 0, 2, 0)) {
            String v3_3 = new StringBuilder();
            v3_3.append(v0_1);
            v3_3.append("&wpc=");
            v3_3.append(v2_0);
            v0_1 = v3_3.toString();
        }
        com.yunke.view.TitlebarUI v2_1 = this.a;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        v2_1.titlebar.a(this, "");
        this.Q(v0_1);
        this.P();
        com.yunke.view.TitlebarUI v0_4 = this.a;
        if (v0_4 != null) {
            v6 = v0_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v6.titlebar.setTitleClickListener(new com.yunke.helper.ui.wxWindows.ShenLanWebViewActivity$initView$1(this));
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
        com.yunke.util.j.d("----ShenLanWebViewActivity不可见，自动关闭---");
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
        com.yunke.util.j.d("----ShenLanWebViewActivity---onResume---");
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityShenLanWebViewBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…@ShenLanWebViewActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
