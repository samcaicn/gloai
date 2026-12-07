package com.yunke.shenlanvoice.activity;
 class ShenLanVoiceH5Activity$MyWebChromeClient extends com.just.agentweb.WebChromeClient {
    final synthetic com.yunke.shenlanvoice.activity.ShenLanVoiceH5Activity this$0;

    private ShenLanVoiceH5Activity$MyWebChromeClient(com.yunke.shenlanvoice.activity.ShenLanVoiceH5Activity p1)
    {
        this.this$0 = p1;
        return;
    }

    synthetic ShenLanVoiceH5Activity$MyWebChromeClient(com.yunke.shenlanvoice.activity.ShenLanVoiceH5Activity p1, com.yunke.shenlanvoice.activity.ShenLanVoiceH5Activity$1 p2)
    {
        this(p1);
        return;
    }

    public void onReceivedTitle(android.webkit.WebView p3, String p4)
    {
        super.onReceivedTitle(p3, com.yunke.shenlanvoice.activity.ShenLanVoiceH5Activity.access$100(this.this$0));
        com.yunke.shenlanvoice.activity.ShenLanVoiceH5Activity.access$102(this.this$0, p4);
        android.widget.TextView v3_14 = new String[1];
        v3_14[0] = new StringBuilder().append("dddd").append(p4).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v3_14);
        if ((!android.text.TextUtils.isEmpty(p4)) && ((!p4.contains("登录")) && ((!p4.contains("深蓝")) && ((!p4.contains("加载中")) && (!p4.toLowerCase().contains("deepa")))))) {
            com.yunke.shenlanvoice.activity.ShenLanVoiceH5Activity.access$200(this.this$0).setText(p4);
        }
        return;
    }
}
