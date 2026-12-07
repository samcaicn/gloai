package com.yunke.helper.ui.home;
public final class MainActivity$bindLiveData$4$3 implements com.yunke.helper.dialog.MainImageDialog$OnDismissListener {
    final synthetic com.yunke.helper.ui.home.MainActivity a;

    MainActivity$bindLiveData$4$3(com.yunke.helper.ui.home.MainActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onDismiss()
    {
        com.yunke.util.LogUtils.a.c("----------点击了购买会员");
        this.a.startActivity(new android.content.Intent(this.a, com.yunke.helper.ui.web.PayVipWebView));
        return;
    }
}
