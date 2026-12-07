package com.yunke.helper.ui.newMain;
public final class NewMainActivity$bindLiveData$1$3 implements com.yunke.helper.dialog.MainImageDialog$OnDismissListener {
    final synthetic com.yunke.helper.ui.newMain.NewMainActivity a;

    NewMainActivity$bindLiveData$1$3(com.yunke.helper.ui.newMain.NewMainActivity p1)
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
