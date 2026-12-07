package com.yunke.enterprisep.module_phone.activity;
public class AWeitaDetailActivity extends com.yunke.enterprisep.module_phone.activity.BaseLaunchActivity {

    public AWeitaDetailActivity()
    {
        return;
    }

    public void onCreate(android.os.Bundle p3)
    {
        super.onCreate(p3);
        this.forwardToActivityForResult(this.getIntent(), com.yunkelib.aweita.AWeitaDetailActivity, 100);
        return;
    }

    public void onNewIntent(android.content.Intent p3)
    {
        super.onNewIntent(p3);
        this.forwardToActivityForResult(p3, com.yunkelib.aweita.AWeitaDetailActivity, 100);
        return;
    }
}
