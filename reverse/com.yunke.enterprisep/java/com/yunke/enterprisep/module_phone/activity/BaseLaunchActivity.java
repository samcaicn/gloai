package com.yunke.enterprisep.module_phone.activity;
public class BaseLaunchActivity extends androidx.appcompat.app.AppCompatActivity {

    public BaseLaunchActivity()
    {
        return;
    }

    public void forwardToActivityForResult(android.content.Intent p1, Class p2, int p3)
    {
        com.yunkelib.newitem.tools.UIAppManager.forwardToActivityForResult(this, p1, p2, p3);
        return;
    }

    public void onCreate(android.os.Bundle p4)
    {
        String v0_1 = new Object[2];
        v0_1[0] = this.getClass().getSimpleName();
        v0_1[1] = this.getClass().getName();
        com.yunkelib.common.utils.YunKeLog.e("yunkeEnterprisep", String.format("%s.onCreate()--%s", v0_1));
        super.onCreate(p4);
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        String v0_2 = new Object[1];
        v0_2[0] = this.getClass().getSimpleName();
        com.yunkelib.common.utils.YunKeLog.e("yunkeEnterprisep", String.format("%s.onDestroy()", v0_2));
        return;
    }

    public void onNewIntent(android.content.Intent p1)
    {
        super.onNewIntent(p1);
        return;
    }
}
