package com.yunke.helper.ui;
 class WebviewView$1 extends android.webkit.WebViewClient {
    final synthetic com.yunke.helper.ui.WebviewView a;

    WebviewView$1(com.yunke.helper.ui.WebviewView p1)
    {
        this.a = p1;
        return;
    }

    public void onPageFinished(android.webkit.WebView p3, String p4)
    {
        if (!android.text.TextUtils.isEmpty(this.a.b)) {
            String v4_7 = new StringBuilder();
            v4_7.append("body, html, p, div { background-color: #");
            v4_7.append(this.a.b);
            v4_7.append("!important; }");
            String v4_2 = v4_7.toString();
            int v0_3 = new StringBuilder();
            v0_3.append("javascript:(function() {var style = document.createElement(\'style\');style.innerHTML = \'");
            v0_3.append(v4_2);
            v0_3.append("\';document.head.appendChild(style);})()");
            p3.evaluateJavascript(v0_3.toString(), 0);
        }
        return;
    }
}
