package com.yunke.enterprisep.newitem.yingyong.salesvoice.activity;
public class U_VoiceLiebiaoActivity extends com.yunke.enterprisep.module_phone.activity.BaseLaunchActivity {

    public U_VoiceLiebiaoActivity()
    {
        return;
    }

    public void onCreate(android.os.Bundle p3)
    {
        super.onCreate(p3);
        this.forwardToActivityForResult(this.getIntent(), com.yunkelib.newitem.yingyong.salesvoice.activity.U_VoiceLiebiaoActivity, 200);
        return;
    }
}
