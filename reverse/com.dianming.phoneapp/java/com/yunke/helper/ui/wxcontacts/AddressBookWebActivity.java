package com.yunke.helper.ui.wxcontacts;
public class AddressBookWebActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final String h = "url_key";
    public static final String i = "https://yunke-pcfile.oss-cn-beijing.aliyuncs.com/html/transmission.html?time=12212112";
    private com.just.agentweb.AgentWeb a;
    private androidx.appcompat.widget.Toolbar b;
    private String c;
    private String d;
    private int e;
    private com.just.agentweb.WebViewClient f;
    private com.just.agentweb.WebChromeClient g;

    public AddressBookWebActivity()
    {
        this.f = new com.yunke.helper.ui.wxcontacts.AddressBookWebActivity$1(this);
        this.g = new com.yunke.helper.ui.wxcontacts.AddressBookWebActivity$2(this);
        return;
    }

    static bridge synthetic String J(com.yunke.helper.ui.wxcontacts.AddressBookWebActivity p0)
    {
        return p0.c;
    }

    static bridge synthetic androidx.appcompat.widget.Toolbar K(com.yunke.helper.ui.wxcontacts.AddressBookWebActivity p0)
    {
        return p0.b;
    }

    private void L(String p3)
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

    public static void M(android.app.Activity p2, String p3)
    {
        android.content.Intent v0_1 = new android.content.Intent(p2, com.yunke.helper.ui.wxcontacts.AddressBookWebActivity);
        v0_1.putExtra("url_key", p3);
        p2.startActivity(v0_1);
        return;
    }

    public static void N(android.app.Activity p2, String p3, int p4, String p5)
    {
        android.content.Intent v0_1 = new android.content.Intent(p2, com.yunke.helper.ui.wxcontacts.AddressBookWebActivity);
        v0_1.putExtra("title", p3);
        v0_1.putExtra("type", p4);
        v0_1.putExtra("labelName", p5);
        p2.startActivity(v0_1);
        return;
    }

    private void O()
    {
        android.widget.Toast v0_0 = this.a;
        if (v0_0 != null) {
            v0_0.clearWebCache();
            android.widget.Toast.makeText(this, "已清理缓存", 0).show();
        }
        return;
    }

    private void P(android.content.Context p2, String p3)
    {
        ((android.content.ClipboardManager) p2.getSystemService("clipboard")).setPrimaryClip(android.content.ClipData.newPlainText(0, p3));
        return;
    }

    protected void initView()
    {
        if (this.getIntent() != null) {
            this.c = this.getIntent().getStringExtra("title");
            this.e = this.getIntent().getIntExtra("type", 0);
            this.d = this.getIntent().getStringExtra("labelName");
        }
        android.view.View v0_7 = ((androidx.appcompat.widget.Toolbar) this.findViewById(2131364897));
        this.b = v0_7;
        this.setSupportActionBar(v0_7);
        this.a = com.just.agentweb.AgentWeb.with(this).setAgentWebParent(((android.view.ViewGroup) this.findViewById(2131363998)), new android.widget.LinearLayout$LayoutParams(-1, -1)).useDefaultIndicator().setWebChromeClient(this.g).setWebViewClient(this.f).setMainFrameErrorView(2131558727, -1).setSecurityType(com.just.agentweb.AgentWeb$SecurityType.STRICT_CHECK).setOpenOtherPageWays(com.just.agentweb.DefaultWebClient$OpenOtherPageWays.ASK).interceptUnkownUrl().createAgentWeb().ready().get();
        if (android.text.TextUtils.isEmpty("https://yunke-pcfile.oss-cn-beijing.aliyuncs.com/html/transmission.html?time=12212112")) {
            this.a.getUrlLoader().loadUrl("");
        } else {
            this.a.getUrlLoader().loadUrl("https://yunke-pcfile.oss-cn-beijing.aliyuncs.com/html/transmission.html?time=12212112");
        }
        this.findViewById(2131361952).setOnClickListener(this);
        return;
    }

    public void onBackPressed()
    {
        com.yunke.common.utils.b0.p("key_chatting_group_remind", 1);
        if (this.e >= 1) {
            android.content.Intent v0_3 = new android.content.Intent(this, com.yunke.helper.ui.ChattingGroupSendFriendActivity);
            v0_3.putExtra("type", this.e);
            v0_3.putExtra("labelName", this.d);
            this.startActivity(v0_3);
        }
        super.onBackPressed();
        return;
    }

    public void onClick(android.view.View p3)
    {
        if (p3.getId() == 2131361952) {
            com.yunke.common.utils.b0.p("key_chatting_group_remind", 1);
            if (this.e >= 1) {
                android.content.Intent v3_2 = new android.content.Intent(this, com.yunke.helper.ui.ChattingGroupSendFriendActivity);
                v3_2.putExtra("type", this.e);
                v3_2.putExtra("labelName", this.d);
                this.startActivity(v3_2);
            }
            this.finish();
        }
        return;
    }

    public boolean onCreateOptionsMenu(android.view.Menu p3)
    {
        this.getMenuInflater().inflate(2131689473, p3);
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
        if (v0 != 2131364326) {
            if (v0 != 2131362844) {
                if (v0 != 2131362890) {
                    if (v0 != 2131362891) {
                        return super.onOptionsItemSelected(p4);
                    } else {
                        this.O();
                        return 1;
                    }
                } else {
                    boolean v4_2 = this.a;
                    if (v4_2) {
                        this.L(v4_2.getWebCreator().getWebView().getUrl());
                    }
                    return 1;
                }
            } else {
                boolean v4_6 = this.a;
                if (v4_6) {
                    this.P(this, v4_6.getWebCreator().getWebView().getUrl());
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
        return 2131558725;
    }
}
