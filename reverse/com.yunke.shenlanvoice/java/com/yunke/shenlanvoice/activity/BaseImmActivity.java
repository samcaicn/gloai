package com.yunke.shenlanvoice.activity;
public abstract class BaseImmActivity extends androidx.appcompat.app.AppCompatActivity {
    public com.lxj.xpopup.impl.LoadingPopupView loadingPopup;

    public BaseImmActivity()
    {
        return;
    }

    public void dismiss()
    {
        com.lxj.xpopup.impl.LoadingPopupView v0 = this.loadingPopup;
        if (v0 != null) {
            v0.dismiss();
        }
        return;
    }

    protected void initData()
    {
        return;
    }

    public void initImmersionBar()
    {
        if (this.isImmersionBarEnabled()) {
            com.gyf.immersionbar.ImmersionBar.with(this).fitsSystemWindows(1).statusBarColor(2131034278).navigationBarColor(2131034278).navigationBarDarkIcon(int v1).statusBarDarkFont(1).init();
            return;
        } else {
            return;
        }
    }

    protected void initView()
    {
        return;
    }

    public boolean isImmersionBarEnabled()
    {
        return 1;
    }

    public void loadDingShow(String p2)
    {
        this.loadDingShow(p2, 0);
        return;
    }

    public void loadDingShow(String p3, boolean p4)
    {
        com.lxj.xpopup.XPopup$Builder v0_0 = this.loadingPopup;
        if (v0_0 != null) {
            v0_0.setTitle(p3);
            this.loadingPopup.show();
        } else {
            this.loadingPopup = ((com.lxj.xpopup.impl.LoadingPopupView) new com.lxj.xpopup.XPopup$Builder(this).dismissOnBackPressed(Boolean.valueOf(0)).dismissOnTouchOutside(Boolean.valueOf(p4)).asLoading(p3).show());
        }
        return;
    }

    protected void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        this.setContentView(this.setContentView());
        this.initView();
        this.initData();
        this.setListener();
        this.initImmersionBar();
        return;
    }

    protected abstract int setContentView();

    protected void setListener()
    {
        return;
    }
}
