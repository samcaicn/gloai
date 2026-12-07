package com.yunke.aioutbound.view.login.agreement;
public final class AgreementWebActivity extends com.yunke.module_base.view.activity.web.BaseWebActivity {
    public String title;
    public String url;

    public AgreementWebActivity()
    {
        this.url = "";
        this.title = "";
        return;
    }

    public android.webkit.WebView getWebView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityAgreementWebBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.webView;
        }
    }

    public void initData()
    {
        if (this.url.length() > 0) {
            int v0_1;
            this.setMUrl(this.url);
            int v0_9 = ((com.yunke.aioutbound.databinding.ActivityAgreementWebBinding) this.viewBinding());
            if (v0_9 == 0) {
                v0_1 = 0;
            } else {
                v0_1 = v0_9.webView;
            }
            jg4.K(v0_1, this.url);
        }
        super.initData();
        if (this.title.length() > 0) {
            int v0_5 = this.getToolBarView();
            if (v0_5 != 0) {
                v0_5.setTitleText(this.title);
            }
        }
        com.yunke.module_base.view.activity.view.AppToolBarView v2_1 = this.getToolBarView();
        if (v2_1 != null) {
            v2_1.setMenuLayoutVisibility(8);
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onCreate(android.os.Bundle p2)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        super.onCreate(p2);
        return;
    }

    public varargs void onJsInterface(String p1, String[] p2)
    {
        p1.getClass();
        p2.getClass();
        return;
    }
}
