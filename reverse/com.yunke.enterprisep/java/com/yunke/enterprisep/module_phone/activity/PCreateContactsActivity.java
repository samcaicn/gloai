package com.yunke.enterprisep.module_phone.activity;
public class PCreateContactsActivity extends com.yunke.enterprisep.module_phone.activity.BaseLaunchActivity {

    public PCreateContactsActivity()
    {
        return;
    }

    public void onCreate(android.os.Bundle p3)
    {
        super.onCreate(p3);
        this.forwardToActivityForResult(this.getIntent(), com.yunkelib.modulephone.activity.PCreateContactsActivity, 100);
        return;
    }

    public void onNewIntent(android.content.Intent p3)
    {
        super.onNewIntent(p3);
        this.forwardToActivityForResult(p3, com.yunkelib.modulephone.activity.PCreateContactsActivity, 100);
        return;
    }
}
