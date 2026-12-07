package com.yunke.helper.ui;
public class WebviewView extends android.widget.FrameLayout {
    private com.just.agentweb.AgentWebView a;
    String b;

    public WebviewView(android.content.Context p2)
    {
        super(p2);
        super.b = "";
        super.a(p2);
        return;
    }

    public WebviewView(android.content.Context p1, android.util.AttributeSet p2)
    {
        super(p1, p2);
        super.b = "";
        super.a(p1);
        return;
    }

    private void a(android.content.Context p4)
    {
        android.view.LayoutInflater.from(p4).inflate(2131560491, this);
        android.webkit.WebSettings v4_5 = ((com.just.agentweb.AgentWebView) this.findViewById(2131366376));
        this.a = v4_5;
        android.webkit.WebSettings v4_2 = v4_5.getSettings();
        v4_2.setJavaScriptEnabled(1);
        this.a.setWebViewClient(new com.yunke.helper.ui.WebviewView$1(this));
        v4_2.setAllowContentAccess(1);
        v4_2.setDatabaseEnabled(1);
        v4_2.setDomStorageEnabled(1);
        v4_2.setSavePassword(0);
        v4_2.setSaveFormData(0);
        v4_2.setUseWideViewPort(1);
        v4_2.setLoadWithOverviewMode(1);
        v4_2.setCacheMode(2);
        return;
    }

    public void b(String p8)
    {
        if (!android.text.TextUtils.isEmpty(p8)) {
            com.yunke.util.j.a("load===", p8);
            if (!p8.startsWith("http")) {
                this.a.loadDataWithBaseURL(0, p8, "text/html", "utf-8", 0);
                return;
            } else {
                this.a.loadUrl(p8);
                return;
            }
        } else {
            return;
        }
    }

    public void setBg(int p2)
    {
        if (p2 != 4) {
            if ((p2 != 1) && (p2 != 3)) {
                return;
            } else {
                this.b = "F7FAFF";
                return;
            }
        } else {
            this.b = "FCDEE5";
            return;
        }
    }
}
