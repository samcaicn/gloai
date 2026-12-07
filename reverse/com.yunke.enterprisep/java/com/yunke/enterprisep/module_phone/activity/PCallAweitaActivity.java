package com.yunke.enterprisep.module_phone.activity;
public class PCallAweitaActivity extends com.yunke.enterprisep.module_phone.activity.BaseLaunchActivity {

    public PCallAweitaActivity()
    {
        return;
    }

    public void onCreate(android.os.Bundle p3)
    {
        super.onCreate(p3);
        this.forwardToActivityForResult(this.getIntent(), com.yunkelib.newitem.yingyong.tongji.TongJiH5Activity, 200);
        return;
    }

    public void onNewIntent(android.content.Intent p3)
    {
        super.onNewIntent(p3);
        this.forwardToActivityForResult(p3, com.yunkelib.newitem.yingyong.tongji.TongJiH5Activity, 200);
        return;
    }
}
