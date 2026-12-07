package com.yunke.helper.ui.wxcontacts;
 class AddressBookWebActivity$2 extends com.just.agentweb.WebChromeClient {
    final synthetic com.yunke.helper.ui.wxcontacts.AddressBookWebActivity a;

    AddressBookWebActivity$2(com.yunke.helper.ui.wxcontacts.AddressBookWebActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onProgressChanged(android.webkit.WebView p1, int p2)
    {
        super.onProgressChanged(p1, p2);
        return;
    }

    public void onReceivedTitle(android.webkit.WebView p1, String p2)
    {
        super.onReceivedTitle(p1, p2);
        if (android.text.TextUtils.isEmpty(com.yunke.helper.ui.wxcontacts.AddressBookWebActivity.J(this.a))) {
            com.yunke.helper.ui.wxcontacts.AddressBookWebActivity.K(this.a).setTitle(p2);
            return;
        } else {
            com.yunke.helper.ui.wxcontacts.AddressBookWebActivity.K(this.a).setTitle(com.yunke.helper.ui.wxcontacts.AddressBookWebActivity.J(this.a));
            return;
        }
    }
}
