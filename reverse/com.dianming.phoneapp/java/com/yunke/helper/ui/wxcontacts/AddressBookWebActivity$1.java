package com.yunke.helper.ui.wxcontacts;
 class AddressBookWebActivity$1 extends com.just.agentweb.WebViewClient {
    final synthetic com.yunke.helper.ui.wxcontacts.AddressBookWebActivity a;

    AddressBookWebActivity$1(com.yunke.helper.ui.wxcontacts.AddressBookWebActivity p1)
    {
        this.a = p1;
        return;
    }

    public boolean shouldOverrideUrlLoading(android.webkit.WebView p3, android.webkit.WebResourceRequest p4)
    {
        if (!"jump://pay.vip".equals(p4.getUrl().toString())) {
            return super.shouldOverrideUrlLoading(p3, p4);
        } else {
            com.yunke.common.i.c().s(this.a);
            return 1;
        }
    }
}
