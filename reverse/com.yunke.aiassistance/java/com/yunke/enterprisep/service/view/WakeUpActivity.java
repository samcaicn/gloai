package com.yunke.enterprisep.service.view;
public class WakeUpActivity extends android.app.Activity {

    public WakeUpActivity()
    {
        return;
    }

    protected void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        com.yunke.enterprisep.service.CustomLog.i("WakeUpActivity", "onCreate");
        this.finish();
        return;
    }
}
