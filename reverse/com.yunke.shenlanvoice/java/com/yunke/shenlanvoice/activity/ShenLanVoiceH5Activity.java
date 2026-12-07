package com.yunke.shenlanvoice.activity;
public class ShenLanVoiceH5Activity extends com.yunke.shenlanvoice.activity.BaseH5Activity {
    private String httpurl;
    private android.widget.ImageView ivBack1;
    private com.ryan.github.view.FastWebView mWbView;
    private String paramsParam;
    private String title;
    private android.widget.TextView tvTitle;
    private String type;
    private android.widget.LinearLayout wbContent;

    public ShenLanVoiceH5Activity()
    {
        return;
    }

    static synthetic String access$100(com.yunke.shenlanvoice.activity.ShenLanVoiceH5Activity p0)
    {
        return p0.title;
    }

    static synthetic String access$102(com.yunke.shenlanvoice.activity.ShenLanVoiceH5Activity p0, String p1)
    {
        p0.title = p1;
        return p1;
    }

    static synthetic android.widget.TextView access$200(com.yunke.shenlanvoice.activity.ShenLanVoiceH5Activity p0)
    {
        return p0.tvTitle;
    }

    public static void sendDetailAction(String p1, String p2, String p3)
    {
        android.content.Intent v0_1 = new android.content.Intent();
        v0_1.setAction(p1);
        v0_1.setPackage("com.yunke.enterprisep");
        v0_1.putExtra("type", p2);
        v0_1.putExtra("value", p3);
        com.yunke.shenlanvoice.VoiceApp.mContext.sendBroadcast(v0_1);
        return;
    }

    public void bindVoiceId(String p3, String p4, String p5, String p6, String p7, String p8)
    {
        this = super.bindVoiceId(p3, p4, p5, p6, p7, p8);
        String[] v0_1 = new String[1];
        v0_1[0] = new StringBuilder().append(p3).append("-").append(p4).append("-").append(p5).append("-").append(p7).append("-").append(p6).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v0_1);
        if (!android.text.TextUtils.isEmpty(this.type)) {
            int v3_12 = new com.yunke.shenlanvoice.model.CustomerModel();
            v3_12.setId(p7);
            v3_12.setCustomerName(p4);
            v3_12.setCellPhone(p5);
            v3_12.setRemark(p6);
            v3_12.setClueId(p7);
            com.yunke.shenlanvoice.activity.ShenLanVoiceH5Activity.sendDetailAction("voice_shenlan", "voice_shenlan", com.yunke.shenlanvoice.http.GsonUtils.toJson(v3_12));
        }
        this.callBack("现场录音关联客户数据", 0, p8);
        return;
    }

    protected void initView()
    {
        super.initView();
        this.wbContent = ((android.widget.LinearLayout) this.findViewById(2131231175));
        this.ivBack1 = ((android.widget.ImageView) this.findViewById(2131230926));
        this.tvTitle = ((android.widget.TextView) this.findViewById(2131231160));
        com.yunke.shenlanvoice.Utils.GlobalLayoutUtil v0_10 = new com.ryan.github.view.FastWebView(this);
        this.mWbView = v0_10;
        this.initWebViewSettingWithCache(v0_10);
        this.mAgentWeb = com.just.agentweb.AgentWeb.with(this).setAgentWebParent(this.wbContent, new android.widget.LinearLayout$LayoutParams(-1, -1)).useDefaultIndicator().setWebView(this.mWbView).setWebChromeClient(new com.yunke.shenlanvoice.activity.ShenLanVoiceH5Activity$MyWebChromeClient(this, 0)).setMainFrameErrorView(2131427374, -1).setSecurityType(com.just.agentweb.AgentWeb$SecurityType.DEFAULT_CHECK).interceptUnkownUrl().createAgentWeb().get();
        this.mAgentWeb.getJsInterfaceHolder().addJavaObject("workPhone", new com.yunke.shenlanvoice.activity.BaseH5Activity$JsJavaBridge(this));
        this.httpurl = this.getIntent().getStringExtra("url");
        this.type = this.getIntent().getStringExtra("type");
        this.paramsParam = this.getIntent().getStringExtra("params");
        if (android.text.TextUtils.isEmpty(this.httpurl)) {
            this.httpurl = "file:///android_asset/sample.html";
        }
        String v1_19 = new String[1];
        v1_19[0] = new StringBuilder().append("深蓝H5 ===  前").append(this.httpurl).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v1_19);
        com.yunke.shenlanvoice.http.PhoneUtil.getInstance();
        String v1_20 = com.yunke.shenlanvoice.http.PhoneUtil.getAuthCode();
        if (!this.httpurl.contains("wpc=")) {
            this.httpurl = new StringBuilder().append(this.httpurl).append("&wpc=").append(v1_20).toString();
        }
        com.yunke.shenlanvoice.Utils.GlobalLayoutUtil v0_2 = new String[1];
        v0_2[0] = new StringBuilder().append("深蓝H5 ===").append(this.httpurl).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v0_2);
        com.ryan.github.view.FastWebView.preload(this, this.httpurl);
        this.mAgentWeb.getUrlLoader().loadUrl(this.httpurl);
        new com.yunke.shenlanvoice.Utils.GlobalLayoutUtil(this);
        return;
    }

    public synthetic void lambda$setListener$0$ShenLanVoiceH5Activity(android.view.View p1)
    {
        if (!this.mAgentWeb.back()) {
            this.finish();
        }
        return;
    }

    protected int setContentView()
    {
        return 2131427417;
    }

    protected void setListener()
    {
        super.setListener();
        this.ivBack1.setOnClickListener(new com.yunke.shenlanvoice.activity.ShenLanVoiceH5Activity$$ExternalSyntheticLambda0(this));
        return;
    }
}
