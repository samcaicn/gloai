package com.yunke.enterprisep.newitem.yingyong.salesvoice.activity;
public class U_VoiceSaveActivity extends com.yunke.enterprisep.module_phone.activity.BaseLaunchActivity {

    public U_VoiceSaveActivity()
    {
        return;
    }

    public void onCreate(android.os.Bundle p3)
    {
        super.onCreate(p3);
        this.forwardToActivityForResult(this.getIntent(), com.yunkelib.newitem.yingyong.salesvoice.activity.U_VoiceSaveActivity, 200);
        return;
    }
}
