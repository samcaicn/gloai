package com.yunke.enterprisep.module_phone.activity;
public class CommonH5Activtiy extends com.yunke.enterprisep.module_phone.activity.BaseLaunchActivity {

    public CommonH5Activtiy()
    {
        return;
    }

    public void onCreate(android.os.Bundle p3)
    {
        super.onCreate(p3);
        this.forwardToActivityForResult(this.getIntent(), com.yunkelib.modulephone.xinghuo.CommonH5Activtiy, 100);
        return;
    }

    public void onNewIntent(android.content.Intent p3)
    {
        super.onNewIntent(p3);
        this.forwardToActivityForResult(p3, com.yunkelib.modulephone.xinghuo.CommonH5Activtiy, 100);
        return;
    }
}
