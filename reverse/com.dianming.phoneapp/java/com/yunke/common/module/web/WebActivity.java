package com.yunke.common.module.web;
public class WebActivity extends com.yunke.view.YunkeBaseActivity {
    public static final String g = "url_key";
    private com.just.agentweb.AgentWeb a;
    private String b;
    private androidx.appcompat.widget.Toolbar c;
    private String d;
    private com.just.agentweb.WebViewClient e;
    private com.just.agentweb.WebChromeClient f;

    public WebActivity()
    {
        this.e = new com.yunke.common.module.web.WebActivity$a(this);
        this.f = new com.yunke.common.module.web.WebActivity$b(this);
        return;
    }

    public static synthetic void J(com.yunke.common.module.web.WebActivity p0, android.view.View p1)
    {
        p0.finish();
        return;
    }

    static bridge synthetic String K(com.yunke.common.module.web.WebActivity p0)
    {
        return p0.d;
    }

    static bridge synthetic androidx.appcompat.widget.Toolbar L(com.yunke.common.module.web.WebActivity p0)
    {
        return p0.c;
    }

    private void M(String p3)
    {
        if ((!android.text.TextUtils.isEmpty(p3)) && (!p3.startsWith("file://"))) {
            android.content.Intent v0_7 = new android.content.Intent();
            v0_7.setAction("android.intent.action.VIEW");
            v0_7.setData(android.net.Uri.parse(p3));
            this.startActivity(v0_7);
            return;
        } else {
            android.content.Intent v0_2 = new StringBuilder();
            v0_2.append(p3);
            v0_2.append(" 该链接无法使用浏览器打开。");
            android.widget.Toast.makeText(this, v0_2.toString(), 0).show();
            return;
        }
    }

    public static void N(android.app.Activity p2, String p3)
    {
        android.content.Intent v0_1 = new android.content.Intent(p2, com.yunke.common.module.web.WebActivity);
        v0_1.putExtra("url_key", p3);
        p2.startActivity(v0_1);
        return;
    }

    public static void O(android.app.Activity p2, String p3, String p4)
    {
        android.content.Intent v0_1 = new android.content.Intent(p2, com.yunke.common.module.web.WebActivity);
        v0_1.putExtra("url_key", p3);
        v0_1.putExtra("title", p4);
        p2.startActivity(v0_1);
        return;
    }

    public static void P(android.content.Context p2, String p3, String p4)
    {
        try {
            android.content.Intent v0_1 = new android.content.Intent(p2, com.yunke.common.module.web.WebActivity);
            v0_1.putExtra("url_key", p3);
            v0_1.putExtra("title", p4);
            p2.startActivity(v0_1);
        } catch (Exception) {
        }
        return;
    }

    private void Q()
    {
        android.widget.Toast v0_0 = this.a;
        if (v0_0 != null) {
            v0_0.clearWebCache();
            android.widget.Toast.makeText(this, "已清理缓存", 0).show();
        }
        return;
    }

    private void R(android.content.Context p2, String p3)
    {
        ((android.content.ClipboardManager) p2.getSystemService("clipboard")).setPrimaryClip(android.content.ClipData.newPlainText(0, p3));
        return;
    }

    protected void initView()
    {
        if (this.getIntent() != null) {
            this.b = this.getIntent().getStringExtra("url_key");
            this.d = this.getIntent().getStringExtra("title");
        }
        com.just.agentweb.AgentWeb v0_5 = ((androidx.appcompat.widget.Toolbar) this.findViewById(com.yunke.enterprise.R$id.toolbar));
        this.c = v0_5;
        this.setSupportActionBar(v0_5);
        this.c.setNavigationOnClickListener(new com.yunke.common.module.web.a(this));
        this.a = com.just.agentweb.AgentWeb.with(this).setAgentWebParent(((android.view.ViewGroup) this.findViewById(com.yunke.enterprise.R$id.ll_parent)), new android.widget.LinearLayout$LayoutParams(-1, -1)).useDefaultIndicator().setWebChromeClient(this.f).setWebViewClient(this.e).setMainFrameErrorView(com.yunke.enterprise.R$layout.agentweb_error_page, -1).setSecurityType(com.just.agentweb.AgentWeb$SecurityType.STRICT_CHECK).setOpenOtherPageWays(com.just.agentweb.DefaultWebClient$OpenOtherPageWays.ASK).interceptUnkownUrl().createAgentWeb().ready().get();
        com.just.agentweb.AgentWeb v0_21 = new StringBuilder();
        v0_21.append("-----WebActivity url=");
        v0_21.append(this.b);
        com.yunke.util.j.c("WebActivity", v0_21.toString());
        if (android.text.TextUtils.isEmpty(this.b)) {
            this.a.getUrlLoader().loadUrl("");
            return;
        } else {
            if (!this.b.startsWith("http")) {
                this.a.getUrlLoader().loadDataWithBaseURL(0, this.b, "text/html", "utf-8", 0);
                return;
            } else {
                this.a.getUrlLoader().loadUrl(this.b);
                return;
            }
        }
    }

    public boolean onCreateOptionsMenu(android.view.Menu p3)
    {
        this.getMenuInflater().inflate(com.yunke.enterprise.R$menu.toolbar_menu, p3);
        this.a.getWebCreator().getWebView().addJavascriptInterface(this, "");
        return 1;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        this.a.getWebLifeCycle().onDestroy();
        return;
    }

    public boolean onKeyDown(int p2, android.view.KeyEvent p3)
    {
        if (!this.a.handleKeyEvent(p2, p3)) {
            return super.onKeyDown(p2, p3);
        } else {
            return 1;
        }
    }

    public boolean onOptionsItemSelected(android.view.MenuItem p4)
    {
        int v0 = p4.getItemId();
        if (v0 != com.yunke.enterprise.R$id.refresh) {
            if (v0 != com.yunke.enterprise.R$id.copy) {
                if (v0 != com.yunke.enterprise.R$id.default_browser) {
                    if (v0 != com.yunke.enterprise.R$id.default_clean) {
                        return super.onOptionsItemSelected(p4);
                    } else {
                        this.Q();
                        return 1;
                    }
                } else {
                    boolean v4_2 = this.a;
                    if (v4_2) {
                        this.M(v4_2.getWebCreator().getWebView().getUrl());
                    }
                    return 1;
                }
            } else {
                boolean v4_6 = this.a;
                if (v4_6) {
                    this.R(this, v4_6.getWebCreator().getWebView().getUrl());
                }
                return 1;
            }
        } else {
            boolean v4_10 = this.a;
            if (v4_10) {
                v4_10.getUrlLoader().reload();
            }
            return 1;
        }
    }

    protected void onPause()
    {
        super.onPause();
        this.a.getWebLifeCycle().onPause();
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.a.getWebLifeCycle().onResume();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return com.yunke.enterprise.R$layout.activity_web;
    }
}
