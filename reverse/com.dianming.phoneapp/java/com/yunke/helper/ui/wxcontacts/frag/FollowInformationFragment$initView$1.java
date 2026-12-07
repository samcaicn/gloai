package com.yunke.helper.ui.wxcontacts.frag;
public final class FollowInformationFragment$initView$1 extends android.webkit.WebViewClient {
    final synthetic com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment a;

    FollowInformationFragment$initView$1(com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onPageFinished(android.webkit.WebView p2, String p3)
    {
        super.onPageFinished(p2, p3);
        this.a.u().post(new com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment$initView$1$onPageFinished$1(this.a));
        return;
    }

    public void onReceivedError(android.webkit.WebView p1, android.webkit.WebResourceRequest p2, android.webkit.WebResourceError p3)
    {
        super.onReceivedError(p1, p2, p3);
        com.yunke.util.LogUtils.a.c("-----onReceivedError");
        this.a.s().web.setVisibility(8);
        return;
    }
}
