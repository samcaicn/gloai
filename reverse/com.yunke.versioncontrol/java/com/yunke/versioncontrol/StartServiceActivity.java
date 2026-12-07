package com.yunke.versioncontrol;
public class StartServiceActivity extends android.app.Activity {
    private static final String TAG = "StartServiceActivity";

    public StartServiceActivity()
    {
        return;
    }

    public void onCreate(android.os.Bundle p5)
    {
        super.onCreate(p5);
        com.elvishew.xlog.XLog$Log.v("StartServiceActivity", "StartServiceActivity onCreate");
        try {
            this.startForegroundService(new android.content.Intent(this.getApplicationContext(), com.yunke.versioncontrol.InitService));
            this.finish();
            return;
        } catch (Throwable v5_1) {
            try {
                StringBuilder v2_1 = new StringBuilder("StartServiceActivity start service error: ");
                v2_1.append(v5_1);
                com.elvishew.xlog.XLog$Log.e("StartServiceActivity", v2_1.toString(), v5_1);
                this.finish();
                return;
            } catch (Throwable v5_3) {
                this.finish();
                throw v5_3;
            }
        }
    }
}
