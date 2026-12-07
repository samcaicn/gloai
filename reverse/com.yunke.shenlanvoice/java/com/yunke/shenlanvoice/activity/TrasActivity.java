package com.yunke.shenlanvoice.activity;
public class TrasActivity extends androidx.appcompat.app.AppCompatActivity {

    public TrasActivity()
    {
        return;
    }

    protected void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        com.yunke.shenlanvoice.http.YunKeLog.e(new String[] {"启动起来 防止为初始化问题"}));
        this.finish();
        return;
    }
}
