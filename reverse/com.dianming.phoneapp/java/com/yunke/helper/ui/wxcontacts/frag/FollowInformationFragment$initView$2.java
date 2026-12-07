package com.yunke.helper.ui.wxcontacts.frag;
public final class FollowInformationFragment$initView$2 extends android.webkit.WebChromeClient {

    FollowInformationFragment$initView$2()
    {
        return;
    }

    public void onProgressChanged(android.webkit.WebView p5, int p6)
    {
        String v1_1;
        if (p5 == null) {
            v1_1 = 0;
        } else {
            v1_1 = p5.getUrl();
        }
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("--------------进度条----");
        v2_1.append(p6);
        v2_1.append(v1_1);
        com.yunke.util.LogUtils.a.c(v2_1.toString());
        super.onProgressChanged(p5, p6);
        return;
    }
}
